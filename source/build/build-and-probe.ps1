<#
.SYNOPSIS
Builds the pinned BepInEx/Il2CppInterop sources and runs a host-only synthetic plugin probe.

.DESCRIPTION
Revision 3, implementation steps 4.4 and 4.5. This script deliberately separates three claims:

  1. the official pinned sources build without a local source patch;
  2. the pinned BepInEx chainloader discovers, instantiates and calls one synthetic plugin on the
     development host;
  3. Android, Unity lifecycle and real-game support remain unconfirmed until the genuine target and
     a physical ARM64 device are available.

Every restore is locked, inherited NuGet feeds are cleared, new packages live on P:, and build
outputs live under a fresh run directory outside the repository. A run directory is never erased or
reused by this tool.
#>
[CmdletBinding()]
param(
    [string]$RepoRoot,
    [string]$BepInExSource = 'P:\CrewCore-V3-Cache\downloads\src\bepinex',
    [string]$Il2CppInteropSource = 'P:\CrewCore-V3-Cache\downloads\src\il2cppinterop',
    [string]$PackageRoot = 'P:\CrewCore-V3-Cache\nuget',
    [string]$RunRoot,
    [string]$EvidencePath,
    [switch]$Offline
)

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest

if (-not $RepoRoot) {
    $RepoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
}
$RepoRoot = [IO.Path]::GetFullPath($RepoRoot)
if (-not (Test-Path -LiteralPath (Join-Path $RepoRoot 'CREWCORE-V3-IMPLEMENTACAO-INDEPENDENTE.md'))) {
    throw "RepoRoot is not the CrewCore V3 repository: $RepoRoot"
}

$cacheRoot = 'P:\CrewCore-V3-Cache\framework-source-build'
if (-not $RunRoot) {
    $runName = 'run-' + (Get-Date).ToUniversalTime().ToString('yyyyMMddTHHmmssZ') + '-' + [Guid]::NewGuid().ToString('N').Substring(0, 8)
    $RunRoot = Join-Path (Join-Path $cacheRoot 'runs') $runName
}
$RunRoot = [IO.Path]::GetFullPath($RunRoot)
$cachePrefix = [IO.Path]::GetFullPath($cacheRoot).TrimEnd('\') + '\'
if (-not $RunRoot.StartsWith($cachePrefix, [StringComparison]::OrdinalIgnoreCase)) {
    throw "RunRoot must stay below $cacheRoot"
}
if (Test-Path -LiteralPath $RunRoot) {
    throw "RunRoot already exists; refusing to overwrite prior evidence: $RunRoot"
}

if (-not $EvidencePath) {
    $EvidencePath = Join-Path $RepoRoot 'evidence\revision3\framework-source-build.json'
}
$EvidencePath = [IO.Path]::GetFullPath($EvidencePath)
$repoPrefix = $RepoRoot.TrimEnd('\') + '\'
if (-not $EvidencePath.StartsWith($repoPrefix, [StringComparison]::OrdinalIgnoreCase)) {
    throw 'EvidencePath must be inside the repository.'
}

$BepInExSource = [IO.Path]::GetFullPath($BepInExSource)
$Il2CppInteropSource = [IO.Path]::GetFullPath($Il2CppInteropSource)
$PackageRoot = [IO.Path]::GetFullPath($PackageRoot)
foreach ($externalPath in @($BepInExSource, $Il2CppInteropSource, $PackageRoot, $RunRoot)) {
    if ($externalPath -notmatch '^[Pp]:\\') {
        throw "Framework source, package and output paths must be on P: ($externalPath)"
    }
}

$dotnetCommand = Get-Command dotnet -ErrorAction Stop
$dotnet = $dotnetCommand.Source
$nugetConfig = Join-Path $PSScriptRoot 'NuGet.Config'
$offlineNugetConfig = Join-Path $PSScriptRoot 'NuGet.Offline.Config'
$activeNugetConfig = if ($Offline) { $offlineNugetConfig } else { $nugetConfig }
$probeRoot = Join-Path $PSScriptRoot 'probe'
$expectedBepInExCommit = '53625800b86f6c68751445248260edf0b27a71c2'
$expectedInteropCommit = '56bf1dadede34de71f5a8f5812e7063ff553c90b'
$expectedInteropVersion = '1.4.6-ci.426'
$commands = New-Object System.Collections.ArrayList

function Invoke-GitText {
    param(
        [Parameter(Mandatory)][string]$Source,
        [Parameter(Mandatory)][string[]]$Arguments
    )
    $safe = $Source.Replace('\', '/')
    $all = @('-c', "safe.directory=$safe", '-C', $Source) + $Arguments
    $output = @(& git @all 2>&1)
    if ($LASTEXITCODE -ne 0) {
        throw "git $($Arguments -join ' ') failed in $Source`: $($output -join [Environment]::NewLine)"
    }
    return @($output | ForEach-Object { $_.ToString() })
}

function New-PinnedSourceSnapshot {
    param(
        [Parameter(Mandatory)][string]$Source,
        [Parameter(Mandatory)][string]$ExpectedCommit,
        [Parameter(Mandatory)][ValidateSet('bepinex', 'il2cppinterop')][string]$Component
    )
    $snapshotParent = Join-Path $RunRoot 'sources'
    $snapshotRoot = Join-Path $snapshotParent $Component
    $archivePath = Join-Path $snapshotParent "$Component-$ExpectedCommit.zip"
    New-Item -ItemType Directory -Force -Path $snapshotParent | Out-Null
    if (Test-Path -LiteralPath $snapshotRoot) { throw "Source snapshot already exists: $snapshotRoot" }
    if (Test-Path -LiteralPath $archivePath) { throw "Source archive already exists: $archivePath" }

    [void](Invoke-GitText -Source $Source -Arguments @(
        'archive', '--format=zip', "--output=$archivePath", $ExpectedCommit
    ))
    if (-not (Test-Path -LiteralPath $archivePath -PathType Leaf)) {
        throw "git archive emitted no pinned source archive for $Component"
    }
    Expand-Archive -LiteralPath $archivePath -DestinationPath $snapshotRoot
    if (-not (Test-Path -LiteralPath $snapshotRoot -PathType Container)) {
        throw "Pinned source snapshot extraction failed for $Component"
    }
    return [ordered]@{
        component = $Component
        commit = $ExpectedCommit
        root = $snapshotRoot
        archive = Get-FileRecord -Path $archivePath -RelativeTo $RunRoot
        construction = 'git archive of the exact verified upstream commit; fresh extraction per run'
    }
}

function Assert-OfficialCheckout {
    param(
        [Parameter(Mandatory)][string]$Source,
        [Parameter(Mandatory)][string]$ExpectedCommit,
        [Parameter(Mandatory)][string]$ExpectedOrigin
    )
    if (-not (Test-Path -LiteralPath (Join-Path $Source '.git'))) {
        throw "Pinned source checkout is missing: $Source"
    }
    $headLines = @(Invoke-GitText -Source $Source -Arguments @('rev-parse', 'HEAD'))
    $originLines = @(Invoke-GitText -Source $Source -Arguments @('remote', 'get-url', 'origin'))
    if ($headLines.Count -ne 1 -or $originLines.Count -ne 1) {
        throw "Git identity query returned an unexpected line count for $Source"
    }
    $head = $headLines[0].Trim()
    $origin = $originLines[0].Trim()
    $dirty = @(Invoke-GitText -Source $Source -Arguments @('status', '--porcelain', '--untracked-files=all'))
    if ($head -ne $ExpectedCommit) {
        throw "Checkout $Source is at $head, expected $ExpectedCommit"
    }
    if ($origin.TrimEnd('/') -ne $ExpectedOrigin.TrimEnd('/')) {
        throw "Checkout $Source has origin '$origin', expected '$ExpectedOrigin'"
    }
    if ($dirty.Count -gt 0) {
        throw "Official checkout is not pristine: $Source ($($dirty.Count) change(s))"
    }
    return [ordered]@{
        path = $Source
        origin = $origin
        commit = $head
        pristine = $true
    }
}

function Invoke-DotNet {
    param(
        [Parameter(Mandatory)][string]$Label,
        [Parameter(Mandatory)][string[]]$Arguments
    )
    Write-Host "[$Label] dotnet $($Arguments -join ' ')" -ForegroundColor Cyan
    [void]$commands.Add([ordered]@{ label = $Label; arguments = @($Arguments) })
    Push-Location $RepoRoot
    try {
        & $dotnet @Arguments
        $exitCode = $LASTEXITCODE
    } finally {
        Pop-Location
    }
    if ($exitCode -ne 0) {
        throw "dotnet command '$Label' failed with exit code $exitCode"
    }
}

function Get-FileRecord {
    param(
        [Parameter(Mandatory)][string]$Path,
        [string]$RelativeTo
    )
    $item = Get-Item -LiteralPath $Path
    $name = $item.FullName
    if ($RelativeTo) {
        $prefix = [IO.Path]::GetFullPath($RelativeTo).TrimEnd('\') + '\'
        if ($name.StartsWith($prefix, [StringComparison]::OrdinalIgnoreCase)) {
            $name = $name.Substring($prefix.Length).Replace('\', '/')
        }
    }
    return [ordered]@{
        path = $name
        bytes = [int64]$item.Length
        sha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath $item.FullName).Hash
    }
}

function Get-ManagedRecord {
    param([Parameter(Mandatory)][string]$Path)
    $file = Get-FileRecord -Path $Path
    $version = [Diagnostics.FileVersionInfo]::GetVersionInfo($Path)
    $assemblyName = [Reflection.AssemblyName]::GetAssemblyName($Path)
    $file.assemblyVersion = $assemblyName.Version.ToString()
    $file.fileVersion = $version.FileVersion
    $file.productVersion = $version.ProductVersion
    return $file
}

function Get-LockMap {
    param([Parameter(Mandatory)][ValidateSet('bepinex', 'il2cppinterop')]$Component)
    if ($Component -eq 'bepinex') {
        $source = $BepInExBuildSource
        $lockDir = Join-Path $RepoRoot 'third_party\bepinex\locks'
        return @(
            [pscustomobject]@{ name='BepInEx.Core'; project=(Join-Path $source 'BepInEx.Core\BepInEx.Core.csproj'); lock=(Join-Path $lockDir 'BepInEx.Core.packages.lock.json') },
            [pscustomobject]@{ name='BepInEx.Preloader.Core'; project=(Join-Path $source 'BepInEx.Preloader.Core\BepInEx.Preloader.Core.csproj'); lock=(Join-Path $lockDir 'BepInEx.Preloader.Core.packages.lock.json') },
            [pscustomobject]@{ name='BepInEx.Unity.Common'; project=(Join-Path $source 'Runtimes\Unity\BepInEx.Unity.Common\BepInEx.Unity.Common.csproj'); lock=(Join-Path $lockDir 'BepInEx.Unity.Common.packages.lock.json') },
            [pscustomobject]@{ name='BepInEx.Unity.IL2CPP'; project=(Join-Path $source 'Runtimes\Unity\BepInEx.Unity.IL2CPP\BepInEx.Unity.IL2CPP.csproj'); lock=(Join-Path $lockDir 'BepInEx.Unity.IL2CPP.packages.lock.json') }
        )
    }
    $source = $Il2CppInteropBuildSource
    $lockDir = Join-Path $RepoRoot 'third_party\il2cppinterop\locks'
    return @(
        [pscustomobject]@{ name='Il2CppInterop.Common'; project=(Join-Path $source 'Il2CppInterop.Common\Il2CppInterop.Common.csproj'); lock=(Join-Path $lockDir 'Il2CppInterop.Common.packages.lock.json') },
        [pscustomobject]@{ name='Il2CppInterop.Runtime'; project=(Join-Path $source 'Il2CppInterop.Runtime\Il2CppInterop.Runtime.csproj'); lock=(Join-Path $lockDir 'Il2CppInterop.Runtime.packages.lock.json') },
        [pscustomobject]@{ name='Il2CppInterop.Generator'; project=(Join-Path $source 'Il2CppInterop.Generator\Il2CppInterop.Generator.csproj'); lock=(Join-Path $lockDir 'Il2CppInterop.Generator.packages.lock.json') },
        [pscustomobject]@{ name='Il2CppInterop.HarmonySupport'; project=(Join-Path $source 'Il2CppInterop.HarmonySupport\Il2CppInterop.HarmonySupport.csproj'); lock=(Join-Path $lockDir 'Il2CppInterop.HarmonySupport.packages.lock.json') }
    )
}

function Restore-LockedProjects {
    param([Parameter(Mandatory)][object[]]$Projects)
    foreach ($entry in $Projects) {
        Invoke-DotNet -Label "restore-$($entry.name)" -Arguments @(
            'restore', $entry.project,
            '--no-dependencies', '--locked-mode',
            '--configfile', $activeNugetConfig,
            '--packages', $PackageRoot,
            "-p:NuGetLockFilePath=$($entry.lock)",
            '--nologo', '--verbosity', 'minimal'
        )
    }
}

New-Item -ItemType Directory -Force -Path $RunRoot, $PackageRoot, (Split-Path -Parent $EvidencePath) | Out-Null
foreach ($required in @($nugetConfig, $offlineNugetConfig, (Join-Path $probeRoot 'SyntheticPlugin\SyntheticPlugin.csproj'), (Join-Path $probeRoot 'Runner\Runner.csproj'))) {
    if (-not (Test-Path -LiteralPath $required)) { throw "Required framework input is missing: $required" }
}

$bepSourceEvidence = Assert-OfficialCheckout -Source $BepInExSource -ExpectedCommit $expectedBepInExCommit -ExpectedOrigin 'https://github.com/BepInEx/BepInEx.git'
$interopSourceEvidence = Assert-OfficialCheckout -Source $Il2CppInteropSource -ExpectedCommit $expectedInteropCommit -ExpectedOrigin 'https://github.com/BepInEx/Il2CppInterop.git'
$bepSourceSnapshot = New-PinnedSourceSnapshot -Source $BepInExSource -ExpectedCommit $expectedBepInExCommit -Component bepinex
$interopSourceSnapshot = New-PinnedSourceSnapshot -Source $Il2CppInteropSource -ExpectedCommit $expectedInteropCommit -Component il2cppinterop
$BepInExBuildSource = [string]$bepSourceSnapshot.root
$Il2CppInteropBuildSource = [string]$interopSourceSnapshot.root
$bepProjects = @(Get-LockMap -Component bepinex)
$interopProjects = @(Get-LockMap -Component il2cppinterop)
$lockEvidence = New-Object System.Collections.ArrayList
foreach ($entry in @($bepProjects + $interopProjects)) {
    if (-not (Test-Path -LiteralPath $entry.project)) { throw "Pinned upstream project missing: $($entry.project)" }
    if (-not (Test-Path -LiteralPath $entry.lock)) { throw "Committed lockfile missing: $($entry.lock)" }
    $lockJson = Get-Content -LiteralPath $entry.lock -Raw -Encoding UTF8 | ConvertFrom-Json
    if ($lockJson.version -ne 1 -or -not $lockJson.dependencies) {
        throw "Invalid or empty lockfile: $($entry.lock)"
    }
    [void]$lockEvidence.Add((Get-FileRecord -Path $entry.lock -RelativeTo $RepoRoot))
}

Restore-LockedProjects -Projects $interopProjects
Restore-LockedProjects -Projects $bepProjects

foreach ($entry in $interopProjects) {
    Invoke-DotNet -Label "build-$($entry.name)" -Arguments @(
        'build', $entry.project,
        '-c', 'Release', '--no-restore', '--nologo', '--verbosity', 'minimal',
        '-p:BuildProjectReferences=false',
        '-p:GeneratePackageOnBuild=false',
        '-p:ContinuousIntegrationBuild=true',
        '-p:Deterministic=true',
        '-p:DebugType=None',
        '-p:DebugSymbols=false',
        "-p:PathMap=$Il2CppInteropBuildSource=/_/il2cppinterop",
        "-p:VersionSuffix=ci.426",
        '-p:RestoreLockedMode=true',
        "-p:NuGetLockFilePath=$($entry.lock)"
    )
}

$bepBuildRoot = Join-Path $RunRoot 'bepinex'
$bepProject = ($bepProjects | Where-Object { $_.name -eq 'BepInEx.Unity.IL2CPP' })[0]
Invoke-DotNet -Label 'build-BepInEx.Unity.IL2CPP' -Arguments @(
    'build', $bepProject.project,
    '-c', 'Release', '--no-restore', '--nologo', '--verbosity', 'minimal',
    '-p:GeneratePackageOnBuild=false',
    '-p:ContinuousIntegrationBuild=true',
    '-p:Deterministic=true',
    '-p:DebugType=None',
    '-p:DebugSymbols=false',
    "-p:PathMap=$BepInExBuildSource=/_/bepinex",
    '-p:RestoreLockedMode=true',
    "-p:NuGetLockFilePath=$($bepProject.lock)",
    "-p:BuildDir=$bepBuildRoot"
)

$frameworkDir = Join-Path $bepBuildRoot 'Unity.IL2CPP'
$requiredFrameworkFiles = @(
    'BepInEx.Core.dll',
    'BepInEx.Preloader.Core.dll',
    'BepInEx.Unity.Common.dll',
    'BepInEx.Unity.IL2CPP.dll',
    'Il2CppInterop.Common.dll',
    'Il2CppInterop.Generator.dll',
    'Il2CppInterop.HarmonySupport.dll',
    'Il2CppInterop.Runtime.dll',
    'Mono.Cecil.dll',
    'MonoMod.RuntimeDetour.dll'
)
foreach ($name in $requiredFrameworkFiles) {
    if (-not (Test-Path -LiteralPath (Join-Path $frameworkDir $name))) {
        throw "BepInEx source build did not emit required file: $name"
    }
}

$publishedInterop = Join-Path $PackageRoot 'il2cppinterop.runtime\1.4.6-ci.426\lib\net6.0\Il2CppInterop.Runtime.dll'
$rebuiltInterop = Join-Path $Il2CppInteropBuildSource 'bin\Il2CppInterop.Runtime\net6.0\Il2CppInterop.Runtime.dll'
foreach ($path in @($publishedInterop, $rebuiltInterop)) {
    if (-not (Test-Path -LiteralPath $path)) { throw "Il2CppInterop comparison input missing: $path" }
}
$publishedInteropRecord = Get-ManagedRecord -Path $publishedInterop
$rebuiltInteropRecord = Get-ManagedRecord -Path $rebuiltInterop
if (-not $publishedInteropRecord.productVersion.StartsWith($expectedInteropVersion, [StringComparison]::Ordinal)) {
    throw "Published runtime product version is '$($publishedInteropRecord.productVersion)', expected $expectedInteropVersion"
}
if (-not $rebuiltInteropRecord.productVersion.StartsWith($expectedInteropVersion, [StringComparison]::Ordinal)) {
    throw "Rebuilt runtime product version is '$($rebuiltInteropRecord.productVersion)', expected $expectedInteropVersion"
}

$pluginProject = Join-Path $probeRoot 'SyntheticPlugin\SyntheticPlugin.csproj'
$runnerProject = Join-Path $probeRoot 'Runner\Runner.csproj'
$pluginObj = (Join-Path $RunRoot 'probe\obj\plugin').TrimEnd('\') + '\'
$runnerObj = (Join-Path $RunRoot 'probe\obj\runner').TrimEnd('\') + '\'
$pluginOut = Join-Path $RunRoot 'probe\plugin'
$runnerOut = Join-Path $RunRoot 'probe\runner'

Invoke-DotNet -Label 'restore-framework-probe-plugin' -Arguments @(
    'restore', $pluginProject, '--locked-mode', '--configfile', $activeNugetConfig,
    '--packages', $PackageRoot, "-p:FrameworkDir=$frameworkDir", "-p:BaseIntermediateOutputPath=$pluginObj",
    '--nologo', '--verbosity', 'minimal'
)
Invoke-DotNet -Label 'restore-framework-probe-runner' -Arguments @(
    'restore', $runnerProject, '--locked-mode', '--configfile', $activeNugetConfig,
    '--packages', $PackageRoot, "-p:FrameworkDir=$frameworkDir", "-p:BaseIntermediateOutputPath=$runnerObj",
    '--nologo', '--verbosity', 'minimal'
)

Invoke-DotNet -Label 'build-framework-probe-plugin' -Arguments @(
    'build', $pluginProject, '-c', 'Release', '--no-restore', '-o', $pluginOut,
    "-p:FrameworkDir=$frameworkDir", "-p:BaseIntermediateOutputPath=$pluginObj",
    '--nologo', '--verbosity', 'minimal'
)
Invoke-DotNet -Label 'build-framework-probe-runner' -Arguments @(
    'build', $runnerProject, '-c', 'Release', '--no-restore', '-o', $runnerOut,
    "-p:FrameworkDir=$frameworkDir", "-p:BaseIntermediateOutputPath=$runnerObj",
    '--nologo', '--verbosity', 'minimal'
)

$runnerDll = Join-Path $runnerOut 'CrewCore.FrameworkProbe.Runner.dll'
$pluginDll = Join-Path $pluginOut 'CrewCore.FrameworkProbe.Plugin.dll'
$probeWork = Join-Path $RunRoot 'probe\work'
$probeResultPath = Join-Path $RunRoot 'probe\result.json'
foreach ($path in @($runnerDll, $pluginDll)) {
    if (-not (Test-Path -LiteralPath $path)) { throw "Framework probe build output missing: $path" }
}
New-Item -ItemType Directory -Force -Path $probeWork | Out-Null
Write-Host '[run-framework-probe] loading synthetic plugin through pinned BepInEx metadata and load paths' -ForegroundColor Cyan
[void]$commands.Add([ordered]@{ label='run-framework-probe'; arguments=@($runnerDll, $frameworkDir, $pluginOut, $probeWork, $probeResultPath) })
& $dotnet $runnerDll $frameworkDir $pluginOut $probeWork $probeResultPath
if ($LASTEXITCODE -ne 0) { throw "framework probe failed with exit code $LASTEXITCODE" }
if (-not (Test-Path -LiteralPath $probeResultPath)) { throw 'framework probe emitted no result JSON' }
$probeResult = Get-Content -LiteralPath $probeResultPath -Raw -Encoding UTF8 | ConvertFrom-Json
if ($probeResult.discovered -ne 1 -or $probeResult.loaded -ne 1 -or -not $probeResult.markerConfirmed) {
    throw 'framework probe did not prove exactly one discovered and loaded synthetic plugin'
}
if ($probeResult.androidConfirmed -or $probeResult.realGameUsed -or $probeResult.unityLifecycleConfirmed) {
    throw 'host-only probe mislabeled itself as Android, game or Unity lifecycle evidence'
}
# The code-generation backend, asserted here as well as inside the runner so the pipeline fails on a
# regression rather than recording one. `assembly` is the Cecil generator; `dynamicmethod` is the
# Reflection.Emit one, which reflects for a DynamicMethod field this runtime renamed and throws
# (pin amendment 13.4, R-82). A probe that silently accepted it would go green on a payload that
# cannot load a single plugin - which is exactly what three device rounds were spent discovering.
if ($probeResult.nativeProxyGenerator -ne 'assembly') {
    throw "framework probe generated its native proxy with '$($probeResult.nativeProxyGenerator)'; the Cecil backend ('assembly') is the one this payload selects and the only one that works on this runtime"
}

$bepAfter = Assert-OfficialCheckout -Source $BepInExSource -ExpectedCommit $expectedBepInExCommit -ExpectedOrigin 'https://github.com/BepInEx/BepInEx.git'
$interopAfter = Assert-OfficialCheckout -Source $Il2CppInteropSource -ExpectedCommit $expectedInteropCommit -ExpectedOrigin 'https://github.com/BepInEx/Il2CppInterop.git'
$frameworkFiles = @(Get-ChildItem -LiteralPath $frameworkDir -File | Sort-Object Name | ForEach-Object {
    Get-FileRecord -Path $_.FullName -RelativeTo $frameworkDir
})
if ($frameworkFiles.Count -lt $requiredFrameworkFiles.Count) {
    throw "Framework output enumeration was unexpectedly small: $($frameworkFiles.Count) files"
}

$repoHeadLines = @(Invoke-GitText -Source $RepoRoot -Arguments @('rev-parse', 'HEAD'))
if ($repoHeadLines.Count -ne 1) { throw 'Repository HEAD query returned an unexpected line count.' }
$repoHead = $repoHeadLines[0].Trim()
$evidence = [ordered]@{
    schemaVersion = 1
    generatedAtUtc = (Get-Date).ToUniversalTime().ToString('yyyy-MM-ddTHH:mm:ss.fffZ')
    specSha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath (Join-Path $RepoRoot 'CREWCORE-V3-IMPLEMENTACAO-INDEPENDENTE.md')).Hash
    repositoryHeadAtRun = $repoHead
    classification = 'partial-step6-host-source-build-and-synthetic-probe'
    runRoot = $RunRoot
    restorePerformed = $true
    offlineRestore = [bool]$Offline
    toolchain = [ordered]@{
        dotnetPath = $dotnet
        dotnetSdk = (& $dotnet --version).Trim()
        packageRoot = $PackageRoot
        nugetConfig = (Get-FileRecord -Path $nugetConfig -RelativeTo $RepoRoot)
        activeNugetConfig = (Get-FileRecord -Path $activeNugetConfig -RelativeTo $RepoRoot)
    }
    sources = [ordered]@{
        bepinex = $bepSourceEvidence
        il2cppinterop = $interopSourceEvidence
        pristineAfterBuild = [ordered]@{ bepinex=$bepAfter.pristine; il2cppinterop=$interopAfter.pristine }
    }
    buildSnapshots = [ordered]@{
        bepinex = $bepSourceSnapshot
        il2cppinterop = $interopSourceSnapshot
        reusedIntermediateOutputs = $false
    }
    il2cppinteropSourceCorrelation = [ordered]@{
        packageVersion = $expectedInteropVersion
        packagePublishedAtUtc = '2024-05-16T19:31:37.6033206Z'
        sourceCommit = $expectedInteropCommit
        sourceCommittedAtUtc = '2024-05-16T19:30:02Z'
        deltaSeconds = 95.6033206
        officialWorkflowRule = 'ci.${GITHUB_RUN_NUMBER}; package push restricted to master or version tags'
        packageCarriesRepositoryCommit = $false
        classification = 'official-time-and-workflow correlation, reinforced by clean source build; not an embedded package attestation'
    }
    lockfiles = @($lockEvidence)
    commands = @($commands)
    build = [ordered]@{
        bepinexFrameworkFiles = $frameworkFiles
        il2cppinteropPublishedRuntime = $publishedInteropRecord
        il2cppinteropRebuiltRuntime = $rebuiltInteropRecord
        il2cppinteropRuntimeByteIdentical = [bool]($publishedInteropRecord.sha256 -eq $rebuiltInteropRecord.sha256)
        sourcePatchesApplied = 0
        determinism = [ordered]@{
            continuousIntegrationBuild = $true
            deterministicCompiler = $true
            debugType = 'None'
            sourcePathMapped = $true
            canonicalBepInExRoot = '/_/bepinex'
            canonicalIl2CppInteropRoot = '/_/il2cppinterop'
        }
    }
    syntheticPluginProbe = $probeResult
    boundaries = @(
        'This is a Windows-host source build and synthetic metadata/load probe, not Android evidence.',
        'No genuine game artefact, Unity reference assembly, il2cpp_init observation or physical ARM64 device was used.',
        'Product integration, AndroidFix, ModMenuCrew and real load order remain blocked until the genuine target is available.'
    )
}

$json = $evidence | ConvertTo-Json -Depth 30
[IO.File]::WriteAllText($EvidencePath, $json + [Environment]::NewLine, (New-Object Text.UTF8Encoding($false)))
Write-Host "framework source build and synthetic plugin probe: PASS" -ForegroundColor Green
Write-Host "evidence: $EvidencePath" -ForegroundColor Green
Write-Host "run root: $RunRoot" -ForegroundColor Green

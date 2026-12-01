CrewCore V3 - source offer for the copyleft components shipped in the loader APK
===============================================================================

This archive is the written offer required by GPL-3.0 section 6(b) and LGPL-2.1
section 6(b), valid for at least three years, to provide the Corresponding Source
of the components below.

What the APK ships (as separate, dynamically loaded modules):

  1. BepInEx v6.0.0-pre.2 - LGPL-2.1-only
     pinned commit: 53625800b86f6c68751445248260edf0b27a71c2
     source: sources/bepinex-53625800b86f6c68751445248260edf0b27a71c2.zip
     MODIFIED by CrewCore: the private AsmToCecilConverter of
     BepInEx.Unity.IL2CPP was adapted into a standalone, source-preserved file
     (modified/AsmToCecilConverter.cs); everything else is unmodified.
  2. Il2CppInterop 1.4.6-ci.426 - LGPL-3.0-only
     The pinned checkout carries the FSF's canonical LGPLv3 layout: the GPLv3
     text in LICENSE and the LGPLv3 additional permissions in COPYING.LESSER,
     with <PackageLicenseExpression>LGPL-3.0-only</> declared in
     Directory.Build.props in the source tree. Both texts are in licenses/
     (Il2CppInterop-GPL-3.0.txt and Il2CppInterop-LGPL-3.0.txt); the LGPLv3
     grants its permissions on top of the GPLv3, so both are required.
     pinned commit: 56bf1dadede34de71f5a8f5812e7063ff553c90b
     source: sources/il2cppinterop-56bf1dadede34de71f5a8f5812e7063ff553c90b.zip
     unmodified. CrewCore changes no Il2CppInterop source file. Where its
     behaviour needed to differ on Android/AArch64, the change is made from
     CrewCore's own host at runtime - reflection and Harmony/MonoMod patches
     over the shipped assembly - and is recorded in
     docs/REVISION3-PIN-AMENDMENTS.md (amendments 13, 18, 24, 28 and 29).
  3. Dobby - Apache-2.0 (no source-offer obligation; source included for
     convenience) - pinned commit: 0932d69c320e786672361ab53825ba8f4245e9d3, unmodified.
  4. MonoMod 22.5.1.1, HarmonyX 2.10.2, Mono.Cecil 0.11.3, SemanticVersioning,
     Microsoft .NET runtime 10.0.11 - MIT (license text in licenses/).
  5. Kotlin standard library - Apache-2.0 (license text in licenses/).

Corresponding Source build recipe:
  build/build-and-probe.ps1 (rebuilds BepInEx + Il2CppInterop from the pinned
  commits with the committed lock files),
  build/build-payload.ps1 (assembles the shipped payload).
  The CrewCore plugins in the payload are CrewCore's own, separate works; they are not
  part of any copyleft component and their build is not part of this offer.

The license texts are in licenses/. The offer statement is in OFFER.md.
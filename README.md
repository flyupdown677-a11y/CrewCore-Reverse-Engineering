# CrewCore Reverse Engineering & Analysis

Comprehensive static reverse engineering analysis of **CrewCore** (Android Mod Loader for *Among Us*), package name `dev.crewcore.modloader.v3`.

## Overview
CrewCore is an Android application designed to wrap *Among Us*, inject the BepInEx modding framework via IL2CPP, and provide mods such as custom user interfaces, the MimiCore pet, Vivid Colors, Uga Uga mode, and Google/Discord authentication bridges.

## Key Package Details
- **Package Name:** `dev.crewcore.modloader.v3`
- **Version Name:** `3.15-google-game-auth`
- **Version Code:** `141`
- **Min SDK:** 26 | **Target SDK:** 36
- **Signatures:** v1, v2, v3 signed.

## Technical Architecture

### 1. Native Hooking & Core Engine
- `libcrewcore_fengine_v3.so`: Built with **Dobby** hooking library for inline native function hooking on the target game.
- `libcrewcore_authbridge_google.so`: Native library supporting Google authentication bridging within the modded game context.

### 2. Mod Framework & Plugins
Powered by **BepInEx** and IL2CPP interop assemblies, loading plugins into *Among Us*:
- `CrewCore.Host.dll` (Core orchestration)
- `CrewCore.V3.AccountBridge.dll`
- `CrewCore.V3.AndroidAdapter.dll`
- `CrewCore.V3.MimiCorePet.dll` (MimiCore follower pet)
- `CrewCore.V3.UgaUga.dll`
- `CrewCore.V3.VividColors.dll`
- `CrewCore.V3.InteropGen.dll`

### 3. Android Components & Services
- **Activities:**
  - `dev.crewcore.v3.LauncherActivity` (Main entry point / launcher UI)
  - `dev.crewcore.v3.GameHostActivity` (Hosts the running game instance)
  - `dev.crewcore.v3.RestartActivity` (Process restart helper)
- **Services:**
  - `dev.crewcore.v3.GameSessionService` (Foreground service keeping game connection alive across task switches)
  - `dev.crewcore.v3.DiscordLinkService` (Discord authentication link)
- **Providers:**
  - `dev.crewcore.v3.DiagnosticFileProvider` (Diagnostics export provider)

## Security & Authentication Flows
- **Discord Sign-in:** Unlocks the in-game mod menu via browser session vault (`DiscordSessionVault`).
- **Google Sign-in / Account Bridge:** Unlocks free chat and friends list via `AuthBridgeAbi` and OAuth redirection handling.

---
*Analyzed using REA (Reverse Engineer Anything) and Apktool.*

## Included Source Code & Modifications
This repository also includes the corresponding source code and modification patches recovered from the APK's assets:
- `source/`: CrewCore corresponding source code (build scripts, C# projects, and adapters).
- `source/modifications/`: APK modification patches and scripts.

## Decompiled Android & Managed Source Code
The repository now contains the fully decompiled Java/Kotlin source code (decompiled with JADX) and payload components:
- `android-app/sources/`: Full decompiled Java source code for CrewCore APK (`dev.crewcore.*`).
- `payload-extracted/`: Extracted BepInEx plugins, managed interop assemblies, and game mods (`CrewCore.Host.dll`, `MimiCorePet`, `AccountBridge`, etc.).

# Local Build, Installation & LAN Testing

[English](build-and-install.md) · [한국어](../build-and-install.md) · [日本語](../ja/build-and-install.md)

This repository is distributed as **source-only**: prebuilt APKs, Cubism Core, Live2D SDK archives, and model files are not included.

## 1. Prerequisites

- **JDK 21**
- **Android SDK 36** and **Build Tools 35.0.0**
- Local SDK path configured in git-ignored `local.properties`
- Official dependency cache (keep Gradle dependency locking and `--dependency-verification strict` enabled)
- Matching version of the desktop [ENE](https://github.com/An-d-u/ENE) repository on your PC

## 2. Place Cubism Core Manually

1. Review the terms on the [official Live2D Cubism SDK for Web page](https://www.live2d.com/en/sdk/download/web/).
2. Download the file listed under **Cubism Core for Web → Cubism 5.2** (or **Cubism 5.2 (Legacy URL)**, which points to the same file). Do not use automated downloads or unofficial mirrors.
3. Copy `live2dcubismcore.min.js` to:
   - `app/src/main/assets/character/lib/live2dcubismcore.min.js`
4. Keep the original copyright/license header intact, and keep any full SDK archive outside the repository or in git-ignored `local-sdk/`.

Verified Core metadata:
- **SHA-256**: `25ae938cb4fe282ce189b357bcc97e603d1e1f7ec78bf04150d401c23cdc792f`
- **Size**: `207,155` bytes
- **Core API version**: `83951616` (Core 5.1.0; note that the product label *Cubism 5.2* differs from the internal Core version)

> [!WARNING]
> Do not assume the latest SDK (R5) or Core `Latest` / `Cubism 5.3` entries from the [official download metadata](https://cubism.live2d.com/sdk-web/js/download.js) are compatible. If a different Core version is used, compatibility review and manifest updates are required. Separating Core does not itself grant expandable-application distribution approval.

## 3. Verify Core, Run Unit Tests & Build Debug APK

```powershell
# Verify manually placed Core hash
.\gradlew.bat :app:verifyLocalCore --dependency-verification strict --console=plain

# Run JVM unit tests (can run without Core)
.\gradlew.bat :app:testDebugUnitTest --dependency-verification strict --console=plain

# Build debug APK (requires valid Core)
.\gradlew.bat :app:assembleDebug --dependency-verification strict --console=plain
```

- Add `--offline` once your local Gradle dependency cache is populated.
- The built APK is written to `app/build/outputs/apk/debug/app-debug.apk`.
- Never commit built APKs, build caches, private keys, or pairing data.

## 4. Install on an Android Device

Select your target Android test device explicitly before installing. Updating with `-r` preserves existing pairing and app data.

```powershell
adb devices -l
adb -s <device-serial> install -r app/build/outputs/apk/debug/app-debug.apk
```

## 5. First LAN Pairing & Verification

1. Connect your PC (wired or Wi-Fi) and Android phone to the **same private LAN** (router client isolation or guest Wi-Fi may block traffic).
2. For a safe smoke test without calling real AI or memory, run `.venv\Scripts\python.exe -m tools.companion_smoke` from the desktop `ENE` repository root. For full usage, enable the companion server in desktop ENE.
3. Open **ENE Companion** on your phone, tap **QR Connect**, grant camera permission, scan the PC QR code, and **approve explicitly on PC**.
4. Send a test message and confirm chat sync, Live2D character display/motion/lip-sync, and foreground audio output.
5. If your PC's LAN IP changes after restart, the app automatically attempts mDNS/NSD discovery on the same Wi-Fi; if blocked by firewall or router multicast rules, use **Edit Address** to update the IP while preserving existing certificate trust (do not clear app data or re-pair first).

### Optional Instrumentation Tests

Run on a single selected test device only:

```powershell
.\gradlew.bat :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=dev.ene.companion.TokenStoreTest,dev.ene.companion.PairingPermissionTest --dependency-verification strict --console=plain
```

For detailed historical local verification logs and acceptance checklists, see the Korean original in [docs/build-and-install.md](../build-and-install.md).

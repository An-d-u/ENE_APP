<h1 align="center">ENE Companion (ENE_APP)</h1>

<p align="center">
  <strong>The Android companion app for <a href="https://github.com/An-d-u/ENE">ENE</a> — bringing Live2D presence, synced chat, voice, and camera sharing to your phone over private LAN.</strong>
</p>

<p align="center">
  <a href="README.md">English</a> ·
  <a href="README.ko.md">한국어</a> ·
  <a href="README.ja.md">日本語</a>
</p>

<p align="center">
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-Android-7F52FF?logo=kotlin&logoColor=white" />
  <img alt="Jetpack Compose" src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white" />
  <img alt="Android" src="https://img.shields.io/badge/Android-8.0%2B%20(API%2026%2B)-3DDC84?logo=android&logoColor=white" />
  <img alt="Transport" src="https://img.shields.io/badge/Transport-TLS%20%2F%20WSS%20LAN-1f883d" />
  <img alt="Status" src="https://img.shields.io/badge/status-active%20development-1f883d" />
</p>

<p align="center">
  <a href="#why-ene-companion">Why ENE Companion</a> •
  <a href="#features-at-a-glance">Features</a> •
  <a href="#quick-start">Quick Start</a> •
  <a href="#feature--setup-guides">Guides</a> •
  <a href="#documentation">Docs</a> •
  <a href="#development--verification">Development</a>
</p>

> [!IMPORTANT]
> **Source-only distribution:** Prebuilt APKs, Cubism Core, Live2D SDK archives, and model files are not included in this repository. Follow the [Local build, installation & LAN testing guide](docs/en/build-and-install.md) before building. This app requires a paired desktop instance of [ENE](https://github.com/An-d-u/ENE) on the same private LAN (or connected across networks via a private mesh VPN such as Tailscale — see [Remote Connection Guide](docs/en/remote-connection.md)).

---

## Why ENE Companion?

**ENE Companion (`ENE_APP`)** extends your desktop [ENE](https://github.com/An-d-u/ENE) partner onto Android without relying on cloud relay servers. It connects directly to your PC over a certificate-pinned TLS LAN connection, keeping conversations, Live2D character state, voice output, and visual context seamlessly in sync.

- **Full-Screen Live2D Presence on Mobile** — Streams and caches your PC Live2D model securely inside an isolated WebView with expressions, lip-sync, pose-driven response motions synced from PC, head-patting, and model retention across screen lock and brief app switches.
- **Real-Time Synced Chat & Controls** — Semi-transparent draggable chat panel over your character with PC-synced message splitting, expandable model thoughts, last-turn edit & reroll, generation progress states, and `New messages ↓` notifications.
- **Camera Sharing, Photos & Voice Input** — Opt-in front/rear camera sharing for visual questions and proactive observations (with inspectable **Seen Scene** summaries), multi-photo attachments (up to 4 images), PC-powered STT voice input, and foreground mobile audio playback.
- **Private LAN-First Security** — QR pairing with explicit PC approval, per-PC pinned CA (`tls_v1` HTTPS/WSS, cleartext blocked), Android Keystore AES-GCM credential storage, and automatic mDNS/NSD reconnection when your PC's LAN IP changes.

> [!NOTE]
> ENE Companion is an actively developed companion project for desktop [ENE](https://github.com/An-d-u/ENE). Always update PC ENE and `ENE_APP` together when adopting new protocol features; existing pairing and local placement data are preserved across updates.

---

## Features at a Glance

| Area | Highlights |
| :--- | :--- |
| **Character & Presentation** | Full-screen Live2D WebView renderer, PC model asset verification & caching, expressions, viseme lip-sync, PC-synced pose/emotion gestures & repeat counts, head-pat interaction, screen-lock model retention |
| **Chat & Sync** | Real-time conversation sync with PC, PC-controlled message splitting, expandable **View Thoughts**, last-turn **Edit** & **Reroll**, live generation progress (`chat_progress_v1`), `New messages ↓` scroll notice |
| **Camera & Scene Awareness** | Opt-in **＋ → Camera Share** (front/rear lens), on-demand camera questions & proactive observation, PC-synced intervals (default 30s / 300s) and context turns (0–20, default 5), photo-frame **Seen Scene** summary viewer |
| **Media & Voice** | Attach up to 4 JPEG/PNG/static WebP photos (EXIF & filename stripped), **＋ → Voice input · Recognize on PC** (PC STT up to 30s), foreground mobile TTS playback synced with PC playback device settings |
| **Layout & Backgrounds** | Draggable chat panel height (25–84%), independent phone character scale (50–600%) and X/Y placement (−300–400%), phone-only custom backgrounds (default, solid color, or photo with dim 0–75% & blur 0–16) |
| **Security & Connectivity** | QR scan + explicit PC approval, pinned per-PC CA over HTTPS/WSS (no cleartext fallback), Android Keystore AES-GCM token storage, automatic LAN IP rediscovery (mDNS/NSD), manual address edit (works over Tailscale/private VPN IPv4) & connection diagnostics |

---

## Quick Start

### Prerequisites

- **Android 8.0+ (API 26+)** device on the same private LAN as your PC
- **Desktop [ENE](https://github.com/An-d-u/ENE)** running a matching version
- **JDK 21**, **Android SDK 36**, and **Build Tools 35.0.0**
- **Cubism Core for Web (`Cubism 5.2`)** placed manually at `app/src/main/assets/character/lib/live2dcubismcore.min.js` — see [docs/en/build-and-install.md](docs/en/build-and-install.md)

### 1. Verify Cubism Core & Run JVM Unit Tests

```powershell
# Verify manually placed Cubism Core SHA-256
.\gradlew.bat :app:verifyLocalCore --dependency-verification strict --console=plain

# Run JVM unit tests (can also run without Core)
.\gradlew.bat :app:testDebugUnitTest --dependency-verification strict --console=plain
```

### 2. Build Debug APK

```powershell
.\gradlew.bat :app:assembleDebug --dependency-verification strict --console=plain
```

The APK is output to `app/build/outputs/apk/debug/app-debug.apk`. (Add `--offline` once your local Gradle cache is populated.)

### 3. Install & Pair with PC ENE

```powershell
adb devices -l
adb -s <device-serial> install -r app/build/outputs/apk/debug/app-debug.apk
```

1. Ensure your PC and Android phone are on the same private LAN (or connected to the same private VPN such as Tailscale; see [docs/en/remote-connection.md](docs/en/remote-connection.md)).
2. Enable the companion server in desktop **ENE** (or run `.venv\Scripts\python.exe -m tools.companion_smoke` in the `ENE` repo for a safe smoke test).
3. Open **ENE Companion** on your phone, tap **QR Connect**, scan the PC QR code, and approve the pairing on PC.

---

## Feature & Setup Guides

Click any section below to expand usage details and behavior rules.

<details>
<summary><strong>Camera Sharing, Proactive Observation & Seen Scene Summaries</strong></summary>

- Open **＋ → Camera Share** in a connected chat (disabled by default, even if camera permission was granted for QR scanning).
- Check the receiving model and local/remote badge, pick the **front or rear lens**, and independently enable **View camera when asking** and/or **Speak proactively by watching camera**.
- Mobile questions capture a single frame at the moment you tap **Send** (including drafts created via voice input). PC questions always use the shared PC screen, while phone questions use the phone camera.
- Open **⋯ → Screen observation settings** to configure the change-check interval (default **30s**), minimum proactive call interval (default **300s / 5 min**), and scene-summary retention turns (**0–20**, default **5**). Changes are saved on PC and apply to both devices.
- Replies containing a scene summary show a **photo frame icon**; tap it to open the **Seen Scene** overlay.

See [docs/mobile-input.md](docs/mobile-input.md) (Korean) for complete rules.

</details>

<details>
<summary><strong>Photo Attachments, PC STT Voice Input & Mobile Audio</strong></summary>

- **Photos (`＋ → Select Photos`)**: Attach up to **4** JPEG, PNG, or static WebP images (HEIC, animated images, and videos are not supported). Images are normalized up to 2,048px longest side / 4 MiB each with EXIF metadata and original filenames stripped before upload.
- **Voice Input (`＋ → Voice input · Recognize on PC`)**: Records up to **30 seconds** (or a shorter PC limit) and sends audio to your PC's configured STT engine. Tapping **Done** transcribes into a draft so you can review before sending; recordings and unsent transcripts are never saved to disk or logs.
- **Audio Output**: Foreground TTS playback follows PC's **TTS → Playback Device** selection without leaking audio back to PC if mobile playback is chosen and interrupted.

See [docs/mobile-input.md](docs/mobile-input.md) (Korean) for details.

</details>

<details>
<summary><strong>Full-Screen Character Placement, Motion Sync & Custom Backgrounds</strong></summary>

- **Phone Placement (`Layout`)**: Independently adjust character scale (**50–600%**) and X/Y position (**−300–400%**) without affecting PC window layout. Use **Restore Default Layout** (`100%`, `50% / 50%`) if moved off-screen.
- **Motion & Expression Sync**: Phone characters automatically follow PC's saved expression-to-emotion links, pose presets, head/body intensities, and extra gesture repeats for the active model.
- **Model Retention**: When locking the screen or briefly switching apps, the prepared Live2D model is kept hidden in memory rather than reloaded on return (unless Android kills the process or WebView renderer).
- **Custom Backgrounds (`⋯ → Background & Effects`)**: Choose default, solid color, or a local photo with dim (**0–75%**) and blur (**0–16**). Applied strictly on-device and never uploaded to PC.

See [docs/character-runtime.md](docs/character-runtime.md) (Korean) and [docs/mobile-chat-layout.md](docs/mobile-chat-layout.md) (Korean).

</details>

<details>
<summary><strong>Chat Layout, Message Splitting, Thoughts, Edit & Reroll</strong></summary>

- **Draggable Chat Panel**: Drag the top handle (or open **Layout**) to resize the translucent chat panel between **25% and 84%** height.
- **Message Splitting**: Follows PC's **Settings → Behavior → Split messages** toggle in real time without altering original message IDs or edit targets.
- **View Thoughts**: When enabled on PC, tap the sparkles icon beside an ENE reply to expand or collapse thoughts (works on older scrolled replies too; not persisted to disk).
- **Edit & Reroll**: Edit the latest user message or reroll the latest ENE reply directly from mobile. Slash commands (`/note`, `/diary`, `/obs`) remain PC-only.

See [docs/mobile-chat-layout.md](docs/mobile-chat-layout.md) (Korean) and [docs/chat-actions.md](docs/chat-actions.md) (Korean).

</details>

<details>
<summary><strong>Security Model (TLS Pinning, Keystore & WebView Isolation)</strong></summary>

- **Transport**: Requires `tls_v1` QR pairing with a per-PC CA certificate. Platform `TrustManagerFactory` validates the chain strictly against the paired CA with SNI `ene-<server_id>.invalid`; cleartext HTTP/WS, trust-all, and fallback are blocked.
- **Credential Storage**: CA, token, device/server IDs, and registration generation are encrypted in a single AES-GCM record backed by a non-exportable Android Keystore key under `noBackupFilesDir`.
- **Isolated Character WebView**: Serves only fixed bundled runtime scripts and hash-verified model assets from `https://appassets.androidplatform.net/character/index.html` with strict CSP, no file/content/network access, and no token or PC address injection into JavaScript.

See [docs/tls-transport.md](docs/tls-transport.md) (Korean) and [docs/character-runtime.md](docs/character-runtime.md) (Korean).

</details>

<details>
<summary><strong>LAN Discovery & Reconnection Recovery</strong></summary>

- After a PC restart, the app reconnects using the saved address first. If the PC's LAN IP changed, it runs foreground mDNS/NSD discovery (up to 8s, minimum 30s interval) on the same Wi-Fi and authenticates only if the server's certificate matches the pinned CA.
- If multicast discovery is blocked by your router or firewall, tap **Edit Address** to enter the new PC IP while keeping your existing certificate trust—no app reset or re-pairing required.
- Open **Connection Diagnostics** to inspect the current stage and last failure code.

</details>

<details>
<summary><strong>Connecting Across Different Networks (Tailscale / Private VPN)</strong></summary>

- Even when your PC and phone are on different networks (e.g., home PC + mobile LTE/5G or external Wi-Fi), you can connect by installing **Tailscale** (or another private mesh VPN) on both devices and signing into the same account.
- Because TLS validation is tied to your PC's pinned CA and `ene-<server_id>.invalid` SNI rather than the raw IP, switching to your PC's Tailscale **IPv4 address** (`100.x.y.z`) via **Edit Address** preserves existing pairing and certificate trust—no re-pairing required.
- Automatic mDNS/NSD discovery does not run over VPN/LTE/5G, and IPv6 addresses (`fd7a:...`) are not supported; always enter the **IPv4** address and port (default `8765`), and ensure Windows Firewall allows that port on the VPN interface.

See the full step-by-step guide in [docs/en/remote-connection.md](docs/en/remote-connection.md).

</details>

---

## Documentation

> [!NOTE]
> The essential build, installation, and remote connection guides are available in English, Korean, and Japanese. Additional design and validation documents below are currently maintained in Korean.

| Document | Language | Topic |
| :--- | :---: | :--- |
| [docs/en/build-and-install.md](docs/en/build-and-install.md) | EN / KO / JA | Cubism Core placement, Gradle build, ADB install & LAN pairing |
| [docs/en/remote-connection.md](docs/en/remote-connection.md) | EN / KO / JA | Connecting across different networks with Tailscale / private mesh VPN |
| [docs/mobile-input.md](docs/mobile-input.md) | Korean | Camera sharing, photo attachments, PC STT voice input & backgrounds |
| [docs/mobile-chat-layout.md](docs/mobile-chat-layout.md) | Korean | Full-screen layout, message splitting, View Thoughts & panel height |
| [docs/chat-actions.md](docs/chat-actions.md) | Korean | Last-turn Edit & Reroll behavior and failure recovery |
| [docs/character-runtime.md](docs/character-runtime.md) | Korean | Live2D WebView boundary, asset caching, density & lock retention |
| [docs/tls-transport.md](docs/tls-transport.md) | Korean | HTTPS/WSS TLS pinning, Keystore storage & transport verification |
| [docs/chat-icon-notices.md](docs/chat-icon-notices.md) | Korean | Lucide chat icon attribution and bundled license notice |

---

## Development & Verification

### Project Structure

```text
app/src/main/java/dev/ene/companion/
  audio/          Mobile TTS audio playback & focus handling
  camera/         CameraX opt-in camera sharing & capture
  character/      Isolated Live2D WebView, asset cache & presentation state
  connection/     HTTPS/WSS transport, TLS pinning & LAN discovery
  input/          Photo normalization & PC STT voice recording
  pairing/        QR barcode scanning & registration flow
  presentation/   Chat/character layout persistence
  protocol/       Companion v1 wire models & message codecs
  storage/        Keystore AES-GCM token & no-backup storage
  ui/             Jetpack Compose screens & controls
app/src/main/assets/character/   Shared web runtime (Cubism Core excluded)
contracts/companion/v1/          Shared PC <-> Android protocol specs & test fixtures
tools/                           Test CA generator for instrumentation tests
docs/                            Setup, architecture & validation guides
```

### Gradle Commands & CI

GitHub Actions runs `:app:testDebugUnitTest --dependency-verification strict --console=plain` on `windows-latest` with **JDK 21** and **Android SDK 36 / Build Tools 35.0.0**.

```powershell
# Verify manually placed Cubism Core
.\gradlew.bat :app:verifyLocalCore --dependency-verification strict --console=plain

# Run JVM unit tests (no Core required)
.\gradlew.bat :app:testDebugUnitTest --dependency-verification strict --console=plain

# Run Android Lint & build Debug APK (Core required)
.\gradlew.bat :app:lintDebug :app:assembleDebug --dependency-verification strict --console=plain
```

> [!CAUTION]
> Local builds (`app-debug.apk`, `app-debug-androidTest.apk`) are for **local use only**. Never commit or upload Cubism Core, SDK archives, Live2D model files, built APKs, signing keys, QR codes, or pairing tokens.

---

## Third-Party Licenses

- Chat action vector icons (`ic_chat_edit`, `ic_chat_thought`, `ic_chat_reroll`) are adapted from Lucide (`pencil`, `sparkles`, `rotate-ccw`) paths used in desktop ENE.
- Lucide icons are distributed under the **ISC License**.
- The upstream license notice is bundled at `app/src/main/assets/notices/chat-icons-LICENSE.txt` and documented in [docs/chat-icon-notices.md](docs/chat-icon-notices.md) (Korean).

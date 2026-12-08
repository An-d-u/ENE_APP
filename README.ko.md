<h1 align="center">ENE Companion (ENE_APP)</h1>

<p align="center">
  <strong><a href="https://github.com/An-d-u/ENE">ENE</a>를 위한 안드로이드 동반 앱 — 개인 LAN 위에서 Live2D 존재감, 실시간 채팅, 음성, 카메라 공유를 휴대폰으로 확장합니다.</strong>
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
  <a href="#왜-ene-동반-앱인가요">특징</a> •
  <a href="#핵심-기능-한눈에-보기">핵심 기능</a> •
  <a href="#빠른-시작">빠른 시작</a> •
  <a href="#기능-및-설정-가이드">상세 가이드</a> •
  <a href="#상세-문서">문서</a> •
  <a href="#개발-및-검증">개발</a>
</p>

> [!IMPORTANT]
> **소스 공개 안내:** 완성 APK, Cubism Core, Live2D SDK 압축파일, 모델 파일은 이 저장소에 포함하지 않습니다. 빌드 전에 [로컬 빌드·설치 및 LAN 시험 안내](docs/build-and-install.md)를 먼저 따라 주세요. 이 앱은 같은 개인 LAN에서 실행 중인 PC용 [ENE](https://github.com/An-d-u/ENE)와 페어링해 사용하며, 서로 다른 네트워크에서는 Tailscale 같은 사설 메시 VPN으로 연결할 수 있습니다([원격 연결 가이드](docs/remote-connection.md)).

---

## 왜 ENE 동반 앱인가요?

**ENE 동반 앱(`ENE_APP`)**은 외부 클라우드 중계 없이 데스크톱 [ENE](https://github.com/An-d-u/ENE)의 경험을 안드로이드 스마트폰으로 확장합니다. PC별 CA 인증서가 고정된 TLS LAN 연결로 직접 통신하며, 대화 이력·Live2D 캐릭터 상태·음성 출력·카메라 맥락을 실시간으로 동기화합니다.

- **모바일 전체 화면 Live2D 존재감** — 격리된 WebView 안에서 PC의 Live2D 모델을 검증·캐싱해 표시하며, 표정·립싱크·PC 설정을 따르는 포즈 중심 응답 동작·쓰다듬기와 화면 잠금/복귀 시 모델 보관을 지원합니다.
- **실시간 동기화 채팅과 컨트롤** — 캐릭터 위 반투명 채팅창(드래그 높이 조절)으로 PC와 대화를 동기화하며, PC 설정에 맞춘 메시지 분할 표시, 생각 보기, 마지막 대화 수정·리롤, 생성 진행 상태, `새 메시지 ↓` 안내를 제공합니다.
- **카메라 공유, 사진 첨부 및 음성 입력** — 전면·후면 카메라 공유로 질문 시 카메라 보기와 자동 관찰(**본 장면** 요약 포함)을 사용할 수 있으며, 사진 최대 4장 첨부, PC STT 기반 음성 입력, 포그라운드 모바일 음성 재생을 지원합니다.
- **개인 LAN 중심 보안 설계** — QR 스캔과 PC 명시 승인, PC별 고정 CA 기반 HTTPS/WSS(`tls_v1`, 평문 차단), Android Keystore AES-GCM 자격 증명 저장, PC IP 변경 시 mDNS/NSD 자동 탐색을 제공합니다.

> [!NOTE]
> ENE 동반 앱은 데스크톱 [ENE](https://github.com/An-d-u/ENE)와 함께 활발히 개발 중인 프로젝트입니다. 새 프로토콜 기능을 사용할 때는 PC ENE와 `ENE_APP`을 함께 업데이트해 주세요. 업데이트 시 기존 페어링과 휴대폰 배치 데이터는 유지됩니다.

---

## 핵심 기능 한눈에 보기

| 영역 | 주요 기능 |
| :--- | :--- |
| **캐릭터 & 표시** | 전체 화면 Live2D WebView 렌더러, PC 모델 자산 해시 검증 및 캐싱, 표정·viseme 립싱크, PC 동기화 포즈·감정 제스처 및 추가 반복, 쓰다듬기 상호작용, 화면 잠금 시 모델 보관 |
| **채팅 & 동기화** | PC와 실시간 대화 동기화, PC 설정 기반 메시지 분할 표시, 펼치기 가능한 **생각 보기**, 마지막 대화 쌍 **수정**·**리롤**, 생성 진행 상태(`chat_progress_v1`), `새 메시지 ↓` 스크롤 안내 |
| **카메라 & 장면 인식** | 선택형 **＋ → 카메라 공유**(전면·후면 렌즈), 질문 시 카메라 참조 및 자동 관찰, PC와 관찰 주기(기본 30초 / 300초) 및 유지 턴 수(0~20턴, 기본 5턴) 동기화, 사진 액자 **본 장면** 요약 열람 |
| **미디어 & 음성** | JPEG·PNG·정지 WebP 사진 최대 4장 첨부(EXIF·원본 파일명 제거), **＋ → 음성 입력 · PC에서 인식**(PC STT 최대 30초), PC 재생 기기 설정과 연동되는 포그라운드 모바일 TTS 재생 |
| **배치 & 배경** | 드래그 가능한 채팅창 높이(25–84%), 휴대폰 전용 캐릭터 크기(50–600%)·가로/세로 위치(−300–400%), 휴대폰 전용 커스텀 배경(기본·단색·사진, 어둡기 0–75%·흐림 0–16) |
| **보안 & 연결 복구** | QR 스캔 + PC 명시 승인, PC별 고정 CA 기반 HTTPS/WSS(평문 폴백 금지), Android Keystore AES-GCM 토큰 암호화, 같은 Wi-Fi 내 PC IP 자동 탐색(mDNS/NSD), 수동 주소 수정(Tailscale 등 사설 VPN IPv4 지원) 및 연결 진단 |

---

## 빠른 시작

### 사전 준비

- PC와 같은 개인 LAN에 연결된 **Android 8.0+ (API 26+)** 기기
- 호환 버전의 데스크톱 **[ENE](https://github.com/An-d-u/ENE)**
- **JDK 21**, **Android SDK 36**, **Build Tools 35.0.0**
- `app/src/main/assets/character/lib/live2dcubismcore.min.js`에 **Cubism Core for Web (`Cubism 5.2`)** 수동 배치 — [docs/build-and-install.md](docs/build-and-install.md) 참고

### 1. Cubism Core 검증 및 JVM 단위 테스트

```powershell
# 수동 배치한 Cubism Core SHA-256 해시 검증
.\gradlew.bat :app:verifyLocalCore --dependency-verification strict --console=plain

# JVM 단위 테스트 (Core 없이도 실행 가능)
.\gradlew.bat :app:testDebugUnitTest --dependency-verification strict --console=plain
```

### 2. 디버그 APK 빌드

```powershell
.\gradlew.bat :app:assembleDebug --dependency-verification strict --console=plain
```

빌드된 APK는 `app/build/outputs/apk/debug/app-debug.apk`에 생성됩니다(로컬 Gradle 캐시가 준비된 환경에서는 `--offline` 옵션 사용 가능).

### 3. 설치 및 PC ENE 페어링

```powershell
adb devices -l
adb -s <선택한-단말> install -r app/build/outputs/apk/debug/app-debug.apk
```

1. PC와 안드로이드 휴대폰을 같은 개인 LAN에 연결합니다(다른 네트워크에서는 양 기기에 Tailscale 같은 사설 VPN을 설치해 연결할 수 있으며, 자세한 방법은 [docs/remote-connection.md](docs/remote-connection.md)를 참고하세요).
2. 데스크톱 **ENE**에서 동반 앱 서버를 켭니다(AI·기억 호출 없이 연결만 시험하려면 `ENE` 저장소에서 `.venv\Scripts\python.exe -m tools.companion_smoke` 실행).
3. 휴대폰에서 **ENE 동반 앱**을 열고 **QR 연결**을 눌러 PC의 QR 코드를 스캔한 뒤 PC에서 명시 승인합니다.

---

## 기능 및 설정 가이드

각 항목을 클릭하면 상세 사용법과 동작 규칙을 펼쳐 볼 수 있습니다.

<details>
<summary><strong>카메라 공유, 자동 관찰 및 본 장면 요약</strong></summary>

- 연결된 채팅의 **＋ → 카메라 공유**에서 시작합니다(QR 스캔 권한을 허용했더라도 기본값은 꺼짐).
- 이미지를 받을 모델과 로컬·원격 표시를 확인하고 **전면 또는 후면 렌즈**를 고른 뒤, **질문할 때 카메라 보기**와 **카메라를 보고 먼저 말 걸기**를 각각 켤 수 있습니다.
- 모바일 질문은 **전송** 버튼을 누르는 순간의 카메라 1장을 사용합니다(음성 입력 초안도 동일). PC 질문에는 PC 공유 화면을, 휴대폰 질문에는 휴대폰 카메라를 사용합니다.
- **⋯ → 화면 관찰 설정**에서 화면 변화 확인 주기(기본 **30초**), 자동 관찰 최소 간격(기본 **300초 / 5분**), 화면 정보 유지 턴 수(**0~20턴**, 기본 **5턴**)를 조절하면 PC에 저장되어 두 기기에 함께 적용됩니다.
- 장면 요약이 포함된 답변에는 **사진 액자 아이콘**이 표시되며, 누르면 **본 장면** 창에서 당시 요약을 읽을 수 있습니다.

자세한 규칙은 [docs/mobile-input.md](docs/mobile-input.md)를 참고하세요.

</details>

<details>
<summary><strong>사진 첨부, PC STT 음성 입력 및 모바일 음성 출력</strong></summary>

- **사진 첨부 (`＋ → 사진 선택`)**: JPEG, PNG, 정지 WebP 사진을 최대 **4장** 첨부할 수 있습니다(HEIC·움직이는 이미지·동영상 미지원). 전송 전 긴 변 2,048px·장당 4 MiB 이하로 정규화하며 EXIF 메타데이터와 원본 파일명을 제거합니다.
- **음성 입력 (`＋ → 음성 입력 · PC에서 인식`)**: 최대 **30초**(또는 PC에서 지정한 더 짧은 길이)까지 녹음해 PC의 STT 엔진으로 인식합니다. **완료**는 초안 채우기 동작이며 결과를 확인한 뒤 직접 전송합니다. 녹음과 미전송 전사는 파일·로그에 남기지 않습니다.
- **음성 출력**: 포그라운드 TTS 재생은 PC의 **TTS → 재생 기기** 선택을 따르며, 휴대폰 재생 중 단절되어도 PC로 소리가 새지 않도록 구분합니다.

자세한 내용은 [docs/mobile-input.md](docs/mobile-input.md)를 참고하세요.

</details>

<details>
<summary><strong>전체 화면 캐릭터 배치, 동작 동기화 및 커스텀 배경</strong></summary>

- **휴대폰 배치 (`배치`)**: PC 창 배치에 영향을 주지 않고 휴대폰 전용 크기(**50–600%**)와 가로·세로 위치(**−300–400%**)를 조절합니다. 화면 밖으로 벗어나면 **기본 배치 복원**(`100%`, `50% / 50%`)으로 되돌릴 수 있습니다.
- **동작·표정 동기화**: 현재 모델에 대해 PC에서 저장한 표정-감정 동작 연결, 포즈 프리셋, 고개·몸통 강도, 추가 제스처 반복 횟수를 자동으로 따릅니다.
- **화면 복귀 시 모델 보관**: 화면 잠금이나 짧은 앱 전환 시 준비된 Live2D 모델을 메모리에 숨겨 보관해 복귀 시 불필요한 재로딩을 줄입니다(OS가 프로세스나 WebView 렌더러를 종료한 경우 제외).
- **배경 및 효과 (`⋯ → 배경 및 효과`)**: 기본 배경·단색·로컬 사진을 고르고 어둡기(**0–75%**)와 흐림(**0–16**)을 조절할 수 있습니다. 휴대폰에만 적용되며 PC로 업로드하지 않습니다.

자세한 내용은 [docs/character-runtime.md](docs/character-runtime.md)와 [docs/mobile-chat-layout.md](docs/mobile-chat-layout.md)를 참고하세요.

</details>

<details>
<summary><strong>채팅 배치, 메시지 분할, 생각 보기, 수정 및 리롤</strong></summary>

- **채팅창 높이 조절**: 채팅창 위쪽 손잡이를 끌거나 **배치** 메뉴에서 반투명 채팅창 높이를 **25–84%** 범위로 조절할 수 있습니다.
- **메시지 분할 표시**: PC의 **설정 → 동작 → 메시지 분할 표시**를 실시간으로 따르며, 원문 메시지 ID와 수정/리롤 대상은 변경하지 않습니다.
- **생각 보기**: PC에서 생각 표시가 켜져 있으면 ENE 답변 옆 반짝임 아이콘으로 생각 내용을 펼치거나 접을 수 있습니다(이전 답변에서도 가능, 기기 파일 미저장).
- **수정 및 리롤**: 마지막 사용자 메시지 수정과 마지막 ENE 답변 리롤을 휴대폰에서 바로 실행할 수 있습니다. `/note`, `/diary`, `/obs` 명령은 PC에서 사용합니다.

자세한 내용은 [docs/mobile-chat-layout.md](docs/mobile-chat-layout.md)와 [docs/chat-actions.md](docs/chat-actions.md)를 참고하세요.

</details>

<details>
<summary><strong>보안 구조 (TLS 고정, Keystore 및 WebView 격리)</strong></summary>

- **전송 보안**: `tls_v1` QR 페어링과 PC별 CA 인증서를 필수로 요구합니다. 플랫폼 `TrustManagerFactory`가 고정 CA 하나로 체인을 검증하고 SNI `ene-<server_id>.invalid`를 사용하며, 평문 HTTP/WS·trust-all·폴백은 차단합니다.
- **자격 증명 저장**: CA, 토큰, PC/기기 ID, 등록 세대는 비추출 Android Keystore 키로 암호화한 단일 AES-GCM 레코드로 `noBackupFilesDir`에 보관합니다.
- **격리된 캐릭터 WebView**: `https://appassets.androidplatform.net/character/index.html`에서 고정 런타임 스크립트와 해시 검증된 모델 자산만 제공하며, 엄격한 CSP 적용 및 파일·네트워크 접근 차단, 토큰·PC 주소 JavaScript 주입 금지를 지킵니다.

자세한 내용은 [docs/tls-transport.md](docs/tls-transport.md)와 [docs/character-runtime.md](docs/character-runtime.md)를 참고하세요.

</details>

<details>
<summary><strong>LAN 자동 탐색 및 연결 복구</strong></summary>

- PC 재시작 후에는 저장된 주소로 먼저 재접속하고, LAN IP가 바뀌었으면 같은 Wi-Fi에서 포그라운드 mDNS/NSD 자동 탐색(최대 8초, 최소 30초 간격)을 시도해 기존 CA 인증서와 일치하는 서버에만 인증합니다.
- 공유기 멀티캐스트 제한이나 방화벽으로 자동 탐색이 안 될 때는 앱 초기화나 재페어링 대신 **주소 수정**으로 새 IP만 입력하면 기존 인증서 신뢰가 유지됩니다.
- **연결 진단**에서 현재 연결 단계와 마지막 실패 코드를 확인할 수 있습니다.

</details>

<details>
<summary><strong>다른 네트워크에서 연결하기 (Tailscale 등 사설 VPN)</strong></summary>

- PC와 휴대폰이 같은 네트워크에 있지 않아도(예: 집 PC + 외부 Wi-Fi / 모바일 데이터 LTE·5G), 양쪽 기기에 **Tailscale** 같은 사설 메시 VPN을 설치하고 같은 계정으로 연결하면 원격으로 접속할 수 있습니다.
- TLS 검증은 IP가 아닌 PC별 고정 CA와 `ene-<server_id>.invalid` SNI를 기준으로 하므로, 앱의 **주소 수정**에서 PC의 Tailscale **IPv4 주소**(`100.x.y.z`)로 바꾸기만 하면 기존 페어링과 인증서 신뢰가 그대로 유지됩니다(재페어링 불필요).
- VPN·모바일 데이터 환경에서는 mDNS/NSD 자동 탐색이 동작하지 않으며 IPv6(`fd7a:...`)는 미지원이므로, 반드시 **IPv4** 주소와 포트(기본 `8765`)를 입력하고 Windows 방화벽에서 해당 포트가 허용되어 있는지 확인하세요.

단계별 설정과 문제 해결은 [docs/remote-connection.md](docs/remote-connection.md)를 참고하세요.

</details>

---

## 상세 문서

> [!NOTE]
> 필수 빌드·설치 및 원격 연결 안내는 한국어·영어·일본어로 제공하며, 그 외 세부 설계·검증 문서는 현재 한국어로 관리합니다.

| 문서 | 언어 | 다루는 내용 |
| :--- | :---: | :--- |
| [docs/build-and-install.md](docs/build-and-install.md) | KO / EN / JA | Cubism Core 배치, Gradle 빌드, ADB 설치, LAN 시험 및 검증 기록 |
| [docs/remote-connection.md](docs/remote-connection.md) | KO / EN / JA | Tailscale 등 사설 메시 VPN을 이용한 다른 네트워크 간 원격 연결 |
| [docs/mobile-input.md](docs/mobile-input.md) | 한국어 | 카메라 공유, 사진 첨부, PC STT 음성 입력 및 커스텀 배경 |
| [docs/mobile-chat-layout.md](docs/mobile-chat-layout.md) | 한국어 | 전체 화면 배치, 메시지 분할 표시, 생각 보기 및 채팅창 높이 |
| [docs/chat-actions.md](docs/chat-actions.md) | 한국어 | 마지막 대화 수정·리롤 규칙 및 연결 실패 복구 |
| [docs/character-runtime.md](docs/character-runtime.md) | 한국어 | Live2D WebView 경계, 자산 캐싱, 그리기 밀도 및 잠금 모델 보관 |
| [docs/tls-transport.md](docs/tls-transport.md) | 한국어 | HTTPS/WSS TLS 고정, Keystore 저장 및 전송 검증 |
| [docs/chat-icon-notices.md](docs/chat-icon-notices.md) | 한국어 | Lucide 채팅 아이콘 출처 및 동봉 라이선스 고지 |

---

## 개발 및 검증

### 프로젝트 구조

```text
app/src/main/java/dev/ene/companion/
  audio/          모바일 TTS 오디오 재생 및 포커스 처리
  camera/         CameraX 기반 선택형 카메라 공유 및 캡처
  character/      격리된 Live2D WebView, 자산 캐시 및 표시 상태
  connection/     HTTPS/WSS 전송, TLS 고정 및 LAN 자동 탐색
  input/          사진 정규화 및 PC STT 음성 녹음
  pairing/        QR 바코드 스캔 및 페어링 흐름
  presentation/   채팅·캐릭터 배치 저장
  protocol/       Companion v1 프로토콜 모델 및 코덱
  storage/        Keystore AES-GCM 토큰 및 백업 제외 저장소
  ui/             Jetpack Compose 화면 및 컨트롤
app/src/main/assets/character/   공유 웹 실행부 (Cubism Core 제외)
contracts/companion/v1/          PC <-> Android 공통 프로토콜 계약 및 테스트 픽스처
tools/                           계측 테스트용 공개 CA 생성기
docs/                            설치, 아키텍처 및 검증 문서
```

### Gradle 명령 및 CI

GitHub Actions는 `windows-latest`에서 **JDK 21**, **Android SDK 36 / Build Tools 35.0.0**으로 `:app:testDebugUnitTest --dependency-verification strict --console=plain`을 실행합니다.

```powershell
# 수동 배치한 Cubism Core 해시 검증
.\gradlew.bat :app:verifyLocalCore --dependency-verification strict --console=plain

# JVM 단위 테스트 (Core 불필요)
.\gradlew.bat :app:testDebugUnitTest --dependency-verification strict --console=plain

# Android Lint 및 디버그 APK 빌드 (Core 필수)
.\gradlew.bat :app:lintDebug :app:assembleDebug --dependency-verification strict --console=plain
```

> [!CAUTION]
> 로컬 빌드 산출물(`app-debug.apk`, `app-debug-androidTest.apk`)은 **로컬 전용**입니다. Cubism Core, SDK 압축파일, Live2D 모델 파일, 빌드된 APK, 서명 키, QR 코드, 페어링 토큰을 커밋하거나 공개 업로드하지 마세요.

---

## 서드파티 라이선스

- 채팅 액션 벡터 아이콘(`ic_chat_edit`, `ic_chat_thought`, `ic_chat_reroll`)은 PC ENE에서 사용하는 Lucide(`pencil`, `sparkles`, `rotate-ccw`) 경로를 Android 벡터로 옮긴 것입니다.
- Lucide 아이콘은 **ISC License**로 배포됩니다.
- 원문 라이선스 고지는 `app/src/main/assets/notices/chat-icons-LICENSE.txt`에 동봉되어 있으며 [docs/chat-icon-notices.md](docs/chat-icon-notices.md)에 정리되어 있습니다.

<h1 align="center">ENE Companion (ENE_APP)</h1>

<p align="center">
  <strong><a href="https://github.com/An-d-u/ENE">ENE</a> のための Android コンパニオンアプリ — プライベート LAN 越しに Live2D の存在感、リアルタイムチャット、音声、カメラ共有をスマートフォンへ広げます。</strong>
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
  <a href="#なぜ-ene-companion-なのか">特徴</a> •
  <a href="#主な機能一覧">機能一覧</a> •
  <a href="#クイックスタート">クイックスタート</a> •
  <a href="#機能とセットアップガイド">ガイド</a> •
  <a href="#ドキュメント">ドキュメント</a> •
  <a href="#開発と検証">開発</a>
</p>

> [!IMPORTANT]
> **ソースのみ公開のご案内:** ビルド済み APK、Cubism Core、Live2D SDK アーカイブ、モデルファイルはこのリポジトリに含まれていません。ビルド前に[ローカルビルド・インストール・LAN 接続ガイド](docs/ja/build-and-install.md)をご確認ください。本アプリは同じプライベート LAN 上のデスクトップ版 [ENE](https://github.com/An-d-u/ENE) とペアリングして使用します。別ネットワーク同士でも Tailscale などのプライベートメッシュ VPN を介して接続できます（[別ネットワークからの接続ガイド](docs/ja/remote-connection.md)）。

---

## なぜ ENE Companion なのか

**ENE Companion（`ENE_APP`）**は、クラウド中継サーバーを使わずにデスクトップ版 [ENE](https://github.com/An-d-u/ENE) のパートナー体験を Android スマートフォンへ拡張します。PC ごとの CA 証明書をピン留めした TLS LAN 接続で直接通信し、会話・Live2D キャラクター状態・音声・カメラ文脈をシームレスに同期します。

- **モバイル全画面の Live2D 存在感** — 隔離された WebView 内で PC の Live2D モデルを安全に検証・キャッシュし、表情・リップシンク・PC 設定に同期するポーズ中心の応答モーション・なでなで操作・画面ロック復帰時のモデル保持に対応します。
- **リアルタイム同期チャットと操作** — キャラクター上に重ねる半透明チャットパネル（ドラッグで高さ調整）を備え、PC 設定連動のメッセージ分割表示、思考表示、最新ターンの編集・リロール、生成進行状態、`新しいメッセージ ↓` 通知をサポートします。
- **カメラ共有・写真添付・音声入力** — オプトイン式の前面／背面カメラ共有によるカメラ質問・自動観察（**見た場面** 要約付き）、最大 4 枚の写真添付、PC の STT を使った音声入力、フォアグラウンドでのモバイル音声再生に対応します。
- **プライベート LAN 優先のセキュリティ** — QR スキャンと PC 側の明示承認、PC 別固定 CA による HTTPS/WSS（`tls_v1`・平文遮断）、Android Keystore AES-GCM による資格情報保護、PC の LAN IP 変更時の mDNS/NSD 自動再検出を備えます。

> [!NOTE]
> ENE Companion はデスクトップ版 [ENE](https://github.com/An-d-u/ENE) とあわせて活発に開発中のプロジェクトです。新しいプロトコル機能を利用する際は PC 版 ENE と `ENE_APP` を同時にアップデートしてください。更新しても既存のペアリングやスマホ配置データは維持されます。

---

## 主な機能一覧

| 分野 | 主な機能 |
| :--- | :--- |
| **キャラクターと表示** | 全画面 Live2D WebView レンダラー、PC モデル資産のハッシュ検証・キャッシュ、表情・viseme リップシンク、PC 同期のポーズ・感情ジェスチャーと追加リピート、なでなで操作、画面ロック時のモデル保持 |
| **チャットと同期** | PC とのリアルタイム会話同期、PC 設定に基づくメッセージ分割表示、展開可能な **思考を見る**、最新ターンの **編集**・**リロール**、生成進行状態（`chat_progress_v1`）、`新しいメッセージ ↓` スクロール通知 |
| **カメラと場面認識** | オプトイン式 **＋ → カメラ共有**（前面／背面レンズ）、質問時のカメラ参照と自動観察、PC 同期の観察間隔（既定 30 秒 / 300 秒）と保持ターン数（0〜20、既定 5）、写真フレームアイコンによる **見た場面** 要約表示 |
| **メディアと音声** | JPEG・PNG・静止 WebP 写真を最大 4 枚添付（EXIF・元ファイル名除去）、**＋ → 音声入力・PC で認識**（PC STT 最大 30 秒）、PC 再生デバイス設定と連動するフォアグラウンドモバイル TTS 再生 |
| **配置と背景** | ドラッグ可能なチャットパネル高さ（25–84%）、スマホ専用のキャラクター拡大率（50–600%）および X/Y 配置（−300–400%）、スマホ専用カスタム背景（標準・単色・写真、暗さ 0–75%・ぼかし 0–16） |
| **セキュリティと接続** | QR スキャン＋PC 明示承認、PC 別固定 CA による HTTPS/WSS（平文フォールバックなし）、Android Keystore AES-GCM トークン保護、同一 Wi-Fi 内の PC IP 自動検出（mDNS/NSD）、手動アドレス修正（Tailscale などのプライベート VPN IPv4 対応）・接続診断 |

---

## クイックスタート

### 事前準備

- PC と同じプライベート LAN に接続された **Android 8.0+ (API 26+)** 端末
- 対応バージョンのデスクトップ版 **[ENE](https://github.com/An-d-u/ENE)**
- **JDK 21**、**Android SDK 36**、**Build Tools 35.0.0**
- `app/src/main/assets/character/lib/live2dcubismcore.min.js` への **Cubism Core for Web（`Cubism 5.2`）** 手動設置 — [docs/ja/build-and-install.md](docs/ja/build-and-install.md) を参照

### 1. Cubism Core 検証と JVM 単体テスト

```powershell
# 手動配置した Cubism Core の SHA-256 ハッシュ検証
.\gradlew.bat :app:verifyLocalCore --dependency-verification strict --console=plain

# JVM 単体テスト（Core なしでも実行可能）
.\gradlew.bat :app:testDebugUnitTest --dependency-verification strict --console=plain
```

### 2. デバッグ APK のビルド

```powershell
.\gradlew.bat :app:assembleDebug --dependency-verification strict --console=plain
```

ビルドされた APK は `app/build/outputs/apk/debug/app-debug.apk` に出力されます（ローカル Gradle キャッシュがある環境では `--offline` を付与可能）。

### 3. インストールと PC 版 ENE のペアリング

```powershell
adb devices -l
adb -s <端末シリアル> install -r app/build/outputs/apk/debug/app-debug.apk
```

1. PC と Android 端末を同じプライベート LAN に接続します（別ネットワークの場合は両端末に Tailscale などのプライベート VPN を導入して接続できます。手順は [docs/ja/remote-connection.md](docs/ja/remote-connection.md) を参照してください）。
2. デスクトップ版 **ENE** でコンパニオンサーバーを有効にします（実 AI や記憶を呼ばずに接続だけ試す場合は、`ENE` リポジトリで `.venv\Scripts\python.exe -m tools.companion_smoke` を実行）。
3. スマホで **ENE Companion** を開き、**QR 接続** から PC の QR コードをスキャンして PC 側で明示承認します。

---

## 機能とセットアップガイド

各項目をクリックすると、詳細な使い方や動作ルールを展開できます。

<details>
<summary><strong>カメラ共有、自動観察、「見た場面」要約</strong></summary>

- 接続中のチャットで **＋ → カメラ共有** から開始します（QR スキャンでカメラ権限を許可していてもデフォルトはオフです）。
- 送信先モデルとローカル／リモート表示を確認し、**前面または背面レンズ** を選んで **質問時にカメラを見る**・**カメラを見て自分から話しかける** を個別に有効化できます。
- モバイルからの質問は **送信** ボタンを押した瞬間のカメラ 1 枚を使用します（音声入力の下書きも同様）。PC 質問には PC 共有画面、スマホ質問にはスマホカメラを使用します。
- **⋯ → 画面観察設定** で変化確認周期（既定 **30 秒**）、自動観察の最小間隔（既定 **300 秒 / 5 分**）、画面情報の保持ターン数（**0〜20**、既定 **5**）を変更すると PC に保存され双方に反映されます。
- 場面要約付きの応答には **写真フレームアイコン** が表示され、タップすると **見た場面** ダイアログで当時の要約を確認できます。

詳細は [docs/mobile-input.md](docs/mobile-input.md)（韓国語）を参照してください。

</details>

<details>
<summary><strong>写真添付、PC STT 音声入力、モバイル音声出力</strong></summary>

- **写真添付（`＋ → 写真を選択`）**: JPEG・PNG・静止 WebP 写真を最大 **4 枚** 添付できます（HEIC・アニメーション画像・動画は非対応）。送信前に長辺 2,048px・1 枚 4 MiB 以下へ正規化し、EXIF メタデータと元ファイル名を除去します。
- **音声入力（`＋ → 音声入力・PC で認識`）**: 最大 **30 秒**（または PC で設定したより短い時間）録音し、PC の STT エンジンで文字起こしします。**完了** は下書きへの反映であり、内容を確認してから送信します。録音や未送信の文字起こしはファイルやログに保存しません。
- **音声出力**: フォアグラウンド TTS 再生は PC の **TTS → 再生デバイス** 設定に従い、スマホ再生中に切断されても PC 側へ音声が漏れないよう分離しています。

詳細は [docs/mobile-input.md](docs/mobile-input.md)（韓国語）を参照してください。

</details>

<details>
<summary><strong>全画面キャラクター配置、モーション同期、カスタム背景</strong></summary>

- **スマホ配置（`配置`）**: PC ウィンドウの配置を変えずに、スマホ専用の拡大率（**50–600%**）と X/Y 位置（**−300–400%**）を調整できます。画面外へ動かした場合は **初期配置に戻す**（`100%`、`50% / 50%`）で復元できます。
- **モーション・表情同期**: 現在のモデルについて PC で保存した表情と感情モーションの紐付け、ポーズプリセット、頭・体の強度、追加ジェスチャーの繰り返し回数を自動的に反映します。
- **画面復帰時のモデル保持**: 画面ロックや短いアプリ切替では、準備済み Live2D モデルをメモリ上に非表示のまま保持し、復帰時の不要な再読み込みを減らします（OS によるプロセスや WebView レンダラー終了時を除く）。
- **背景と効果（`⋯ → 背景と効果`）**: 標準・単色・ローカル写真から選び、暗さ（**0–75%**）とぼかし（**0–16**）を調整できます。端末内のみに適用され、PC へアップロードされません。

詳細は [docs/character-runtime.md](docs/character-runtime.md)（韓国語）および [docs/mobile-chat-layout.md](docs/mobile-chat-layout.md)（韓国語）を参照してください。

</details>

<details>
<summary><strong>チャット配置、メッセージ分割、思考表示、編集とリロール</strong></summary>

- **チャットパネル高さ調整**: 上部ハンドルをドラッグするか **配置** メニューから、半透明チャットパネルの高さを **25–84%** の範囲で調整できます。
- **メッセージ分割表示**: PC の **設定 → 動作 → メッセージ分割表示** にリアルタイムで追従します。元のメッセージ ID や編集・リロール対象は変更しません。
- **思考を見る**: PC 側で思考表示が有効な場合、ENE の応答横のスパークルアイコンから思考内容を展開・折りたたみできます（過去の応答にも対応、端末ファイルには保存しません）。
- **編集とリロール**: 最新のユーザーメッセージ編集および最新の ENE 応答リロールをスマホから実行できます。`/note`、`/diary`、`/obs` コマンドは PC 専用です。

詳細は [docs/mobile-chat-layout.md](docs/mobile-chat-layout.md)（韓国語）および [docs/chat-actions.md](docs/chat-actions.md)（韓国語）を参照してください。

</details>

<details>
<summary><strong>セキュリティモデル（TLS ピン留め・Keystore・WebView 隔離）</strong></summary>

- **通信保護**: `tls_v1` QR ペアリングと PC 別 CA 証明書を必須とします。プラットフォームの `TrustManagerFactory` が固定 CA のみでチェーンを検証し SNI `ene-<server_id>.invalid` を使用します。平文 HTTP/WS・trust-all・フォールバックはすべて遮断します。
- **資格情報の保護**: CA・トークン・PC／端末 ID・登録世代は、エクスポート不可の Android Keystore 鍵で暗号化した単一の AES-GCM レコードとして `noBackupFilesDir` に保存します。
- **隔離されたキャラクター WebView**: `https://appassets.androidplatform.net/character/index.html` から固定ランタイムスクリプトとハッシュ検証済みモデル資産のみを提供し、厳格な CSP、ファイル／ネットワークアクセス遮断、トークンや PC アドレスの JavaScript 非注入を徹底しています。

詳細は [docs/tls-transport.md](docs/tls-transport.md)（韓国語）および [docs/character-runtime.md](docs/character-runtime.md)（韓国語）を参照してください。

</details>

<details>
<summary><strong>LAN 自動検出と再接続リカバリ</strong></summary>

- PC 再起動後は保存済みアドレスへ先に再接続し、LAN IP が変わっていた場合は同一 Wi-Fi でフォアグラウンド mDNS/NSD 自動探索（最大 8 秒、最小間隔 30 秒）を実行し、既存 CA 証明書に一致するサーバーへだけ認証します。
- ルーターのマルチキャスト制限やファイアウォールで自動探索できない場合も、アプリ初期化や再ペアリングを行わず **アドレス修正** から新しい IP を入力すれば既存の証明書信頼を維持できます。
- **接続診断** で現在の接続段階と直近の失敗コードを確認できます。

</details>

<details>
<summary><strong>別ネットワークからの接続（Tailscale などのプライベート VPN）</strong></summary>

- PC とスマホが異なるネットワークにあっても（自宅 PC ＋外出先 Wi-Fi や LTE/5G など）、両端末に **Tailscale** のようなプライベートメッシュ VPN を入れて同じアカウントで接続すればリモート接続できます。
- TLS 検証は IP ではなく PC 別固定 CA と `ene-<server_id>.invalid` SNI に紐付いているため、**アドレス修正** で PC の Tailscale **IPv4 アドレス**（`100.x.y.z`）へ切り替えるだけで既存のペアリングと証明書信頼が維持されます（再ペアリング不要）。
- VPN・モバイル通信では mDNS/NSD 自動検出は動作せず、IPv6（`fd7a:...`）も非対応のため、必ず **IPv4** アドレスとポート（既定 `8765`）を入力し、Windows ファイアウォールで該当ポートが許可されているか確認してください。

詳しい手順とトラブルシューティングは [docs/ja/remote-connection.md](docs/ja/remote-connection.md) を参照してください。

</details>

---

## ドキュメント

> [!NOTE]
> 必須のビルド・インストールおよび別ネットワーク接続案内は日本語・英語・韓国語で提供しています。その他の設計・検証ドキュメントは現在韓国語で管理されています。

| ドキュメント | 言語 | 内容 |
| :--- | :---: | :--- |
| [docs/ja/build-and-install.md](docs/ja/build-and-install.md) | JA / EN / KO | Cubism Core 設置、Gradle ビルド、ADB インストール、LAN ペアリング |
| [docs/ja/remote-connection.md](docs/ja/remote-connection.md) | JA / EN / KO | Tailscale などのプライベートメッシュ VPN を使った別ネットワーク間接続 |
| [docs/mobile-input.md](docs/mobile-input.md) | 韓国語 | カメラ共有、写真添付、PC STT 音声入力、カスタム背景 |
| [docs/mobile-chat-layout.md](docs/mobile-chat-layout.md) | 韓国語 | 全画面配置、メッセージ分割表示、思考表示、チャット高さ調整 |
| [docs/chat-actions.md](docs/chat-actions.md) | 韓国語 | 最新ターンの編集・リロール仕様と失敗時リカバリ |
| [docs/character-runtime.md](docs/character-runtime.md) | 韓国語 | Live2D WebView 境界、資産キャッシュ、描画密度、ロック時モデル保持 |
| [docs/tls-transport.md](docs/tls-transport.md) | 韓国語 | HTTPS/WSS TLS ピン留め、Keystore 保存、通信検証 |
| [docs/chat-icon-notices.md](docs/chat-icon-notices.md) | 韓国語 | Lucide チャットアイコンの帰属とバンドル済みライセンス表示 |

---

## 開発と検証

### プロジェクト構成

```text
app/src/main/java/dev/ene/companion/
  audio/          モバイル TTS 音声再生・オーディオフォーカス処理
  camera/         CameraX オプトイン式カメラ共有・撮影
  character/      隔離された Live2D WebView・資産キャッシュ・表示状態
  connection/     HTTPS/WSS 通信・TLS ピン留め・LAN 自動探索
  input/          写真正規化・PC STT 音声録音
  pairing/        QR バーコード読み取り・ペアリング処理
  presentation/   チャット・キャラクター配置の永続化
  protocol/       Companion v1 プロトコルモデル・コーデック
  storage/        Keystore AES-GCM トークン・バックアップ除外ストレージ
  ui/             Jetpack Compose 画面およびコントロール
app/src/main/assets/character/   共有 Web ランタイム（Cubism Core 除外）
contracts/companion/v1/          PC <-> Android 共通プロトコル契約・テストフィクスチャ
tools/                           計装テスト用公開 CA ジェネレーター
docs/                            セットアップ・アーキテクチャ・検証ガイド
```

### Gradle コマンドと CI

GitHub Actions は `windows-latest` 上で **JDK 21** および **Android SDK 36 / Build Tools 35.0.0** を用いて `:app:testDebugUnitTest --dependency-verification strict --console=plain` を実行します。

```powershell
# 手動配置した Cubism Core のハッシュ検証
.\gradlew.bat :app:verifyLocalCore --dependency-verification strict --console=plain

# JVM 単体テスト（Core 不要）
.\gradlew.bat :app:testDebugUnitTest --dependency-verification strict --console=plain

# Android Lint とデバッグ APK ビルド（Core 必須）
.\gradlew.bat :app:lintDebug :app:assembleDebug --dependency-verification strict --console=plain
```

> [!CAUTION]
> ローカルビルド成果物（`app-debug.apk`、`app-debug-androidTest.apk`）は **ローカル利用専用** です。Cubism Core、SDK アーカイブ、Live2D モデルファイル、ビルド済み APK、署名鍵、QR コード、ペアリングトークンをコミットしたり公開アップロードしないでください。

---

## サードパーティライセンス

- チャットアクションのベクターアイコン（`ic_chat_edit`、`ic_chat_thought`、`ic_chat_reroll`）は、デスクトップ版 ENE で使用されている Lucide（`pencil`、`sparkles`、`rotate-ccw`）のパスを Android ベクターへ移植したものです。
- Lucide アイコンは **ISC License** で配布されています。
- 原文ライセンス表示は `app/src/main/assets/notices/chat-icons-LICENSE.txt` に同梱されており、[docs/chat-icon-notices.md](docs/chat-icon-notices.md)（韓国語）に記載されています。

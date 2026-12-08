# ローカルビルド・インストール・LAN 接続ガイド

[English](../en/build-and-install.md) · [한국어](../build-and-install.md) · [日本語](build-and-install.md)

このリポジトリは **ソースのみ公開** されており、ビルド済み APK、Cubism Core、Live2D SDK アーカイブ、モデルファイルは含まれていません。

## 1. 事前準備

- **JDK 21**
- **Android SDK 36** および **Build Tools 35.0.0**
- Git 管理外の `local.properties` にローカル SDK パスを設定
- 公式依存関係キャッシュ（Gradle のバージョンロックおよび `--dependency-verification strict` を維持）
- 対応バージョンのデスクトップ版 [ENE](https://github.com/An-d-u/ENE)

## 2. Cubism Core の手動設置

1. [Live2D 公式 Cubism SDK for Web ページ](https://www.live2d.com/en/sdk/download/web/)で規約を確認します。
2. **Cubism Core for Web → Cubism 5.2**（または同一ファイルである **Cubism 5.2 (Legacy URL)**）から `live2dcubismcore.min.js` を直接保存してください。自動ダウンロードや非公式ミラーは使用しないでください。
3. 保存したファイルを次の場所へコピーします：
   - `app/src/main/assets/character/lib/live2dcubismcore.min.js`
4. 元の著作権・ライセンス表示を保持し、フル SDK アーカイブを保有している場合はリポジトリ外または Git 除外の `local-sdk/` に保管してください。

検証済み Core 情報：
- **SHA-256**: `25ae938cb4fe282ce189b357bcc97e603d1e1f7ec78bf04150d401c23cdc792f`
- **サイズ**: `207,155` バイト
- **Core API バージョン**: `83951616`（Core 5.1.0。公式ページの製品表記 *Cubism 5.2* と内部バージョンは異なります）

> [!WARNING]
> [公式ダウンロード案内データ](https://cubism.live2d.com/sdk-web/js/download.js)にある最新 SDK（R5）や Core の `Latest` / `Cubism 5.3` を互換バージョンとみなさないでください。別バージョンを使う場合は互換性検証と manifest 更新が必要です。また、Core の分離のみで拡張性アプリケーションの配信許可が得られるわけではありません。

## 3. Core 検証・単体テスト・デバッグ APK ビルド

```powershell
# 手動配置した Core のハッシュ検証
.\gradlew.bat :app:verifyLocalCore --dependency-verification strict --console=plain

# JVM 単体テスト（Core なしでも実行可能）
.\gradlew.bat :app:testDebugUnitTest --dependency-verification strict --console=plain

# デバッグ APK ビルド（有効な Core が必須）
.\gradlew.bat :app:assembleDebug --dependency-verification strict --console=plain
```

- 依存関係キャッシュが揃っている環境では `--offline` を付けて実行できます。
- ビルド出力は `app/build/outputs/apk/debug/app-debug.apk` に生成されます。
- APK、ビルドキャッシュ、秘密鍵、ペアリング登録情報は絶対にコミットしないでください。

## 4. Android 端末へのインストール

インストール対象の Android 端末を明示的に選択して実行します。`-r` を付けることで既存のペアリングやアプリデータを維持したまま更新できます。

```powershell
adb devices -l
adb -s <端末シリアル> install -r app/build/outputs/apk/debug/app-debug.apk
```

## 5. 初回 LAN ペアリングと動作確認

1. PC（有線または Wi-Fi）と Android 端末を **同じプライベート LAN** に接続します（ルーターのクライアント分離やゲスト Wi-Fi は通信を遮断する場合があります）。
2. 実 AI や記憶を呼び出さずに接続のみ検証する場合は、PC の `ENE` リポジトリルートで `.venv\Scripts\python.exe -m tools.companion_smoke` を実行します。通常利用時はデスクトップ版 ENE でコンパニオンサーバーを有効にします。
3. スマホで **ENE コンパニオンアプリ** を開き、**QR 接続** → カメラ権限許可 → PC の QR をスキャン → **PC 側で明示的に承認** します。
4. テストメッセージを送信し、チャット同期、Live2D キャラクターの表示・モーション・リップシンク、フォアグラウンド音声再生を確認します。
5. PC 再起動で LAN IP が変わった場合、同じ Wi-Fi 内で mDNS/NSD 自動探索を試行します。ファイアウォールやマルチキャスト制限で探索できない場合は、アプリデータ削除や再ペアリングを行わず **アドレス修正** から新しい IP を入力してください（既存の証明書信頼が維持されます）。

### 任意の計装テスト

選択した 1 台の検証端末でのみ実行してください：

```powershell
.\gradlew.bat :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=dev.ene.companion.TokenStoreTest,dev.ene.companion.PairingPermissionTest --dependency-verification strict --console=plain
```

詳細な過去のローカル検証記録や受け入れチェックリストは、韓国語原本の [docs/build-and-install.md](../build-and-install.md) を参照してください。

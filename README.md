# Flat Frontier

スーパーフラットの拠点世界を開拓して街を発展させる Minecraft MOD です。

## MOD 概要

- **MOD 名**: Flat Frontier
- **MOD ID**: `flatfrontier`
- **対応**: Minecraft Java Edition / NeoForge 26.1.2
- **内容**: スーパーフラットの拠点世界を開拓し、街を発展させていくサンドボックス系 MOD
- 将来的に、Web 建物エディタで出力した建物 JSON を読み込んで建物を配置する仕組みを追加予定です。

現在はまだ開発初期段階で、最小構成（テスト用ブロック・アイテム・クリエイティブタブ）のみ実装しています。

## 開発環境

| 項目 | バージョン |
| --- | --- |
| Minecraft | 26.1.2 |
| NeoForge | 26.1.2.75 |
| Gradle | 9.2.1（Wrapper 同梱） |
| Java (JDK) | 25 |
| Gradle プラグイン | ModDevGradle (`net.neoforged.moddev`) 2.0.141 |

> NeoForge 26.1 系は **Java 25** を要求します。`java -version` で 25 が使われるよう設定してください。

### パッケージ構成

```
com.kakitanitakuya.flatfrontier
├── FlatFrontier.java          … MOD メインクラス（@Mod エントリポイント）
└── registry
    ├── ModBlocks.java         … ブロック登録
    ├── ModItems.java          … アイテム登録
    └── ModCreativeTabs.java   … クリエイティブタブ登録
```

## ビルド方法

プロジェクトルート（このファイルがある場所）で次を実行します。

```bash
./gradlew build
```

成功すると `build/libs/flatfrontier-0.1.0.jar` が生成されます。

## 起動方法（開発用クライアント）

開発用の Minecraft クライアントを起動して動作確認できます。

```bash
./gradlew runClient
```

その他の実行タスク:

```bash
./gradlew runServer   # 開発用サーバーを起動
./gradlew runData     # データ生成（src/generated/resources へ出力）
```

## 実装済みの内容

- NeoForge 26.1.2 対応の最小 MOD 開発環境
- テスト用ブロック: `flatfrontier:frontier_planks`（開拓木材 / Frontier Planks）
- テスト用アイテム: `flatfrontier:building_wand`（建築ワンド / Building Wand、機能は未実装）
- 専用クリエイティブタブ「Flat Frontier」に上記を配置
- 日本語 / 英語の言語ファイル

テクスチャはビルドと表示確認用の仮の単色画像です。Minecraft 公式テクスチャは同梱していません。

## 今後の実装予定

- [ ] Web 建物エディタが出力する**建物 JSON の読み込み**
- [ ] **建物配置システム**（読み込んだ JSON をワールドに配置）
- [ ] **拠点ワールド**（スーパーフラットの開拓拠点）
- [ ] **ワールドボーダー**による開拓範囲の管理
- [ ] **遠征ゲート**
- [ ] **通貨フロン**
- [ ] **工事時間システム**
- [ ] 建築ワンドの機能実装

## 仕様書

開発の基準となる仕様書は `docs/` に置きます。

- [docs/Flat_Frontier_基本仕様書_Ver0.1.txt](docs/Flat_Frontier_基本仕様書_Ver0.1.txt) … 現行の開発基準（Ver.0.1）

仕様書は本リポジトリの開発基準（ベースライン）として扱います。機能の追加・変更は仕様書の改訂（Ver 番号の更新）を伴います。

## GitHub 管理

本リポジトリ（MOD 本体）は Git / GitHub で管理します。

- 管理対象は MOD 本体（`/Users/kakitanitakuya/dev/flat-frontier-mod`）のみ。
- Web 建物エディタ（`/Users/kakitanitakuya/dev/flat-frontier-building-editor`）は**別リポジトリ**として管理し、本リポジトリには含めません。
- ビルド成果物・実行ディレクトリ・各種 jar（Gradle Wrapper を除く）・ログ・Minecraft アセットは `.gitignore` で除外しています。

### コミットしてはいけないもの

- Minecraft 公式 jar
- Minecraft 公式テクスチャ・アセット（`minecraft-assets/`, `public/textures/minecraft/` など）
- ビルド成果物（`build/`, `out/`, `*.jar`）、実行ディレクトリ（`run/`）、ログ（`*.log`）

## 開発ルール

仕様書 §14「Claude Code への開発ルール」に準拠します。

- MOD 本体の編集は `/Users/kakitanitakuya/dev/flat-frontier-mod` のみで行う。
- Web 建物エディタの編集は `/Users/kakitanitakuya/dev/flat-frontier-building-editor` のみで行う。
- MOD 本体の作業中に Web エディタフォルダを勝手に編集しない（その逆も同様）。
- Minecraft 公式 jar / 公式テクスチャをリポジトリに同梱・コミットしない。
- 仕様書にない大規模機能を勝手に追加しない。
- 各 Phase の実装後に、変更ファイル・追加クラス・ビルド結果・読み込み結果・次の実装内容を報告する。

## ライセンス / 注意

- 本リポジトリには Minecraft 公式のアセット（テクスチャ等）は含まれていません。
- 既存の Web 建物エディタ（`flat-frontier-building-editor`）とは別リポジトリとして管理します。

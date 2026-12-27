# shift-management-app
大学イベント向けのシフト調整アプリ。共通リンクで希望を集め、仮シフトの作成・調整から確定までを支援する。

## ローカル開発

Java 21、Node.js 26.13.1、npm、Docker Compose を使います。Gradle はリポジトリに含まれる Wrapper を使います。

### PostgreSQL

リポジトリのルートに `.env` を作成し、`YOUR_LOCAL_PASSWORD` を自分の開発用パスワードに置き換えます。`.env` は Git の対象外です。

```dotenv
SHIFT_DB_PASSWORD=YOUR_LOCAL_PASSWORD
```

リポジトリのルートで実行します。

```bash
docker compose up -d --wait db
```

PostgreSQL 17 に `127.0.0.1:5433` から接続できます。

### バックエンド

リポジトリのルートから、macOS の zsh で実行します。

```zsh
cd backend
IFS= read -rs 'SHIFT_DB_PASSWORD?開発用DBパスワード: '
```

入力を求められたら `.env` に設定した値を入力し、Enter を押します。続けて同じターミナルで実行します。

```zsh
export SHIFT_DB_PASSWORD
./gradlew clean test
./gradlew bootRun --args='--server.port=8081'
```

テストは Spring Boot のデータソース経由で `SELECT 1` を実行します。起動ログに `Tomcat started on port 8081` が出れば起動完了です。停止するには `Control+C` を押し、`unset SHIFT_DB_PASSWORD` を実行します。

### フロントエンド

別のターミナルをリポジトリのルートで開いて実行します。

```bash
cd frontend
npm ci
npm run build
npm run dev
```

`npm run build` で型チェックとビルドを実行します。画面を確認するには、開発サーバーが表示した `Local` の URL をブラウザで開きます。
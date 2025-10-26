# PracticeToDoApp (Jetpack Compose ToDoアプリ)

これは、モダンなAndroid開発アーキテクチャの学習と実践のために構築した、ToDoアプリケーションのポートフォリオプロジェクトです。

## 📱 スクリーンショット
<img src="https://github.com/user-attachments/assets/38b70c8f-967f-4588-a8ba-ea3e12d25061" alt="アプリの画面" width="500">

## ✨ 主な機能

* タスクの追加
* タスクの削除
* タスクの完了（チェックマークと取り消し線）
* 各操作に対するフィードバック（スナックバー表示）

## 🛠️ 技術スタックとアーキテクチャ

このプロジェクトは、単に機能するアプリを作るだけでなく、**現代のAndroid開発現場で採用されている、堅牢でスケーラブルな設計**を学習し、実践することを最重要視しました。

* **UI:** **Jetpack Compose**
    * XMLを一切使用せず、100% Kotlinによる宣言的なUI構築。
* **アーキテクチャ:** **MVVM** (Model-View-ViewModel)
    * UIロジックとビジネスロジックを明確に分離。
* **DI (依存性注入):** **Hilt**
    * `ViewModel` や `Repository` のインスタンス生成をHiltに任せることで、コードの結合度を下げ、テスト容易性を向上。
* **非同期処理:** **Kotlin Coroutines**
* **状態管理:** **`StateFlow` & `SharedFlow`**
    * **UI State (`StateFlow`):** ViewModelからUIへ画面の状態（タスクリストなど）を単一方向データフロー（UDF）で通知。
    * **Effect (`SharedFlow`):** スナックバー表示などの「一度きり」のイベントをUIに通知。
* **データ層:** **Repository パターン**
    * ViewModelが「データがどこから来るか（メモリか？DBか？）」を意識しないよう、データ層を抽象化。
* **その他:**
    * `androidx.lifecycle:lifecycle-runtime-compose` (`collectAsStateWithLifecycle` の使用)
    * `androidx.hilt:hilt-navigation-compose` (`hiltViewModel()` の使用)

## 📚 学習目的

このプロジェクトは、以下のモダンな開発原則を実践するために構築されました。

1.  **単一方向データフロー (UDF) の徹底**
    * UIからの操作は `Event` としてViewModelに渡され、ViewModelは `UiState`（`StateFlow`）と `Effect`（`SharedFlow`）のみをUIに公開する、モダンなMVVMパターンを実装しました。
2.  **責務の分離**
    * `Activity` は画面のコンテナとしてのみ機能。
    * `Composable`（UI層）は状態（State）を受け取って表示することと、イベントをViewModelに通知することに専念。
    * `ViewModel`（UIロジック層）は、UIの状態管理とビジネスロジックの実行に専念。
    * `Repository`（データ層）は、データの取得・保存ロジックに専念。
3.  **HiltによるDIの実践**
    * `@HiltViewModel`, `@Inject constructor`, `@Module`, `@Binds`, `@Singleton` などを使い、依存関係を外部から注入する設計を学びました。

## 🚧 今後の課題 (Next Steps)

現在のバージョンでは、タスクは `Repository` のメモリ上に一時的に保存されているだけです。

* **[ ] データの永続化:** **Room** データベースを導入し、アプリを完全に終了してもタスクが消えないように改修する。
* **[ ] テストコードの作成:**
    * `TaskListViewModel` に対する**ユニットテスト**（JUnit/Turbine）を記述する。
    * Composeの**UIテスト**を記述し、品質保証プロセスを学ぶ。

## 🚀 実行方法

1.  `git clone https://github.com/PANAKA-4696/PracticeToDoApp.git`
2.  Android Studio でプロジェクトを開き、ビルドを実行します。

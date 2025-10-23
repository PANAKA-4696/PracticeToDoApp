package jp.ac.neec.it.k023c0024.practicetodoapp.data

import javax.inject.Inject
import javax.inject.Singleton

// TaskRepository の「実際の実装」クラス。
// (Impl = Implementation の略)
// @Inject constructor()を付けておくことで、Hiltがこのクラスの作り方を知ることができます。
// TaskRepository の「実際の実装」クラス。
// @Singleton の目印を（AppModuleではなく）ここに追加することで、
// Hiltに「このクラスはアプリ内で1つだけ(シングルトン)にしてください」と教えます。
// これにより、`tasks` リストがアプリ実行中ずっと保持されます。
@Singleton // ← (2) この @Singleton をクラスに追加！
class TaskRepositoryImpl @Inject constructor() : TaskRepository {
    // (1) タスクのリストをクラス内で保持する（DBの代わり）
    // ダミーデータを初期値として持つ MutableList を作成
    private val tasks = mutableListOf(
        "【Repo】Jetpack Composeを学ぶ",
        "【Repo】ToDoアプリを完成させる",
        "【Repo】GitHubにプッシュする",
        "【Repo】牛乳を買う"
    )

    // (2) getTasks の実装
    override fun getTasks(): List<String> {
        // 現在保持しているリストの "コピー" を返す
        // (外部から直接 `tasks` リストを変更できないようにするため)
        return tasks.toList()
    }

    // (3) addTask の実装
    override fun addTasks(taskName: String) {
        // リストの先頭に新しいタスクを追加
        tasks.add(0, taskName)
    }

    // (4) deleteTask の実装
    override fun deleteTask(taskName: String) {
        // リストから指定されたタスクを削除
        tasks.remove(taskName)
    }
}
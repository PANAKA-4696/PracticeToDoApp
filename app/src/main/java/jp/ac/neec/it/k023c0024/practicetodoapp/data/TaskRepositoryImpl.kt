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
    // String ではなく Task オブジェクトを保持する
    private val tasks = mutableListOf(
        Task(id = 1L, name = "【Repo】Jetpack Composeを学ぶ", isChecked = false),
        Task(id = 2L, name = "【Repo】ToDoアプリを完成させる", isChecked = true), // (ダミーでtrueも入れておく)
        Task(id = 3L, name = "【Repo】GitHubにプッシュする", isChecked = false),
        Task(id = 4L, name = "【Repo】牛乳を買う", isChecked = false)
    )

    // (2) getTasks の実装
    override fun getTasks(): List<Task> { // Taskを返す
        // リストのコピーを返す
        return tasks.toList()
    }

    // (3) addTask の実装
    override fun addTasks(taskName: String) {
        // (a) 新しいタスクのIDを計算する
        // (最後のタスクのID + 1。もしタスクが0件なら 1L から)
        val newId = (tasks.lastOrNull()?.id ?: 0L) + 1L

        // (b) 新しいTaskオブジェクトを作成
        val newTask = Task(
            id = newId,
            name = taskName,
            isChecked = false // (最初は必ず未チェック)
        )

        // (c) リストの先頭に新しいタスクを追加
        tasks.add(0, newTask)
    }

    // (4) deleteTask の実装
    override fun deleteTask(task: Task) { // タスクを受けとる
        // IDが一致するタスクをリストから削除
        tasks.removeIf{ it.id == task.id }
    }

    // (5) updateTask の実装 (新しい関数)
    override fun updateTask(task: Task) {
        // (a) 更新対象のタスクがリストの何番目にあるかを探す
        val index = tasks.indexOfFirst { it.id == task.id }

        // (b) もし見つかったら...
        if (index != -1) {
            // (c) リストのその場所を、新しい `task` オブジェクトで丸ごと差し替える
            tasks[index] = task
        }
    }
}
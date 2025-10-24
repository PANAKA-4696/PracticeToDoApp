package jp.ac.neec.it.k023c0024.practicetodoapp.data

// タスクデータを扱う Repository（貯蔵庫）の設計図 (Interface)。
// ViewModel は、この設計図だけを知っていれば良い。
// (実際の実装がダミーデータなのか、APIなのかを知らなくて良い）
// Repositoryの設計図
interface TaskRepository {
    // タスクリストを取得する
    fun getTasks(): List<Task> // ← StringからTaskに変更

    // 新しいタスクを追加する
    fun addTasks(taskName: String)
    // タスクを削除する
    // (注: 今の実装では ViewModel 側でリスト操作をしているが、
    // 本来はここで「DBから削除」などの処理を行う)
    fun deleteTask(task: Task) // ← StringからTaskに変更

    // 指定されたタスクの状態（チェック状態など）を更新する
    fun updateTask(task: Task)
}
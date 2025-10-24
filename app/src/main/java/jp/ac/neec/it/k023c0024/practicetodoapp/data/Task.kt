package jp.ac.neec.it.k023c0024.practicetodoapp.data

// ToDoタスクのデータモデル（設計図）
// @param id タスクを一意に識別するためのID
// @param name タスクの内容（例: "牛乳を買う"）
// @param isChecked タスクが完了したかどうか (true = 完了)

data class Task (
    val id: Long, // (リスト操作のため Int より Long が推奨されます)
    val name: String,
    val isChecked: Boolean
)
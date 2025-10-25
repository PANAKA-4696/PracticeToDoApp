package jp.ac.neec.it.k023c0024.practicetodoapp.ui.list

import jp.ac.neec.it.k023c0024.practicetodoapp.data.Task


// ToDoリスト画面の状態（State）、イベント（Event）、副作用（Effect）を「契約(Contract)」として定義するファイル。

// UIの状態（State）を表すデータクラス
// data class にすることで、中身が同じなら「同じもの」として扱われるようになります（.equals()や.hashCode()の自動生成）
data class TaskListUiState(
    // ToDoタスクの文字列リスト
    // (2) Stringのリストから Task のリストに変更
    val taskList: List<Task> = emptyList(), //初期値は空のリスト
    //今ローディング中かどうか
    val isLoading: Boolean = false
)

// UIからViewModelへ送るイベント（Event）
// sealed interface (シールドインターフェース) を使うと、
// このEventがどんな種類か（例: Load, Delete）をコンパイラが把握しやすくなります。
sealed interface TaskListEvent {
    // 画面が読み込まれたとき（または再読み込み）のイベント
    // object にすると、データを持たないイベントとして、シングルトン（1個しか存在しない）で扱えます。
    object OnAppear : TaskListEvent

    // タスクが削除されたときのイベント
    // data class なので、削除対象のタスク(task)という情報を持てます。
    data class OnDelete(val task: Task) : TaskListEvent

    // 新しいタスクが追加されたときのイベント
    // @param taskName 追加するタスクの文字列
    data class OnAddTask(val taskName: String) : TaskListEvent // StringのままでOK

    // タスクのチェックボックスがトグル（ON/OFF切り替え）されたときのイベント
    // @param task 状態を変更する対象のタスク
    data class OnToggleCheck(val task: Task) : TaskListEvent
}

// ViewModelからUIへ送る一度きりの副作用（Effect）
// 例: スナックバー表示、トースト表示、画面遷移など
sealed interface TaskListEffect {
    // スナックバーを表示する
    data class ShowSnackbar(val message: String) : TaskListEffect
}
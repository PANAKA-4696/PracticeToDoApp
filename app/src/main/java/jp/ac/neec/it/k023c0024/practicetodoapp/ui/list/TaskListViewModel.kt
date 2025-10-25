package jp.ac.neec.it.k023c0024.practicetodoapp.ui.list

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import androidx.lifecycle.viewModelScope
import jp.ac.neec.it.k023c0024.practicetodoapp.data.Task
import jp.ac.neec.it.k023c0024.practicetodoapp.data.TaskRepository
import kotlinx.coroutines.launch

// ▼▼▼ Hiltのための目印 ▼▼▼
// 1. @HiltViewModel
//    Hiltに「これはViewModelだから管理してね」と教える。
//    これにより、HiltがこのViewModelを自動的に作成できるようになります。
@HiltViewModel

// ▼▼▼ Hiltのための目印 ▼▼▼
// 2. @Inject constructor()
//    Hiltに「このViewModelを作るには、このコンストラクタ(設計図)を使ってね」と教える。
//    (今は空っぽですが、将来RepositoryなどをHiltに自動で入れてもらうために必要です)
class TaskListViewModel @Inject constructor(
    // Hiltが AppModule の設定を見て、自動的に TaskRepositoryImpl のインスタンスをここに入れてくれる
    private val taskRepository: TaskRepository
) : ViewModel(){
    //状態管理

    // (1) UI State (画面の状態)
    // MutableStateFlow: 変更可能なStateFlow。ViewModelの "中だけ" で使う。 ( _uiState )
    private val _uiState = MutableStateFlow(TaskListUiState())
    // StateFlow: 外部（UI）に公開する "読み取り専用" のStateFlow。
    // UIはこれを監視(collect)して、状態が変わったら自動で再描画されます。
    val uiState = _uiState.asStateFlow()

    // (2) Effect (一度きりのイベント)
    // MutableSharedFlow: 変更可能なSharedFlow。ViewModelの "中だけ" で使う。 ( _effect )
    private val _effect = MutableSharedFlow<TaskListEffect>()
    // SharedFlow: 外部（UI）に公開する "読み取り専用" のSharedFlow。
    // UIはこれを監視(collect)して、イベントが飛んできたら一度だけ処理（スナックバー表示など）を行います。
    val effect = _effect.asSharedFlow()

    // (3) Event (ユーザー操作の入り口)
    // UIから送られてくるEventを処理する唯一の関数。
    fun dispatch(event: TaskListEvent){
        // `when` を使って、飛んできたEventの種類によって処理を分岐する
        when (event) {
            // 「画面が読み込まれた」イベントが来た場合
            is TaskListEvent.OnAppear -> {
                loadTasks()
            }

            // 「タスクが削除された」イベントが来た場合
            is TaskListEvent.OnDelete ->{
                deleteTask(event.task) // (Taskを渡す)
            }

            // 「タスクが追加された」イベントが来た場合
            is TaskListEvent.OnAddTask -> {
                addTask(event.taskName)
            }

            // 「チェック」イベントが着た場合
            is TaskListEvent.OnToggleCheck -> {
                toggleCheck(event.task)
            }
        }
    }

    // --- ViewModel内のプライベートな処理 ---

    // タスクを読み込む処理
    private fun loadTasks(){
        // ViewModel が自分でダミーデータを作るのをやめる
        // val dummyTasks = listOf(...) // ← 削除する

        // 代わりに、Repository に「タスクちょうだい」とお願いする
        val tasksFromRepo = taskRepository.getTasks()

        // _uiStateを更新する
        _uiState.update { currentState ->
            // 現在のStateをコピーして、tasksリストだけをダミーデータで上書き
            currentState.copy(
                taskList = tasksFromRepo // ← Repoから来たリストで更新
            )

        }
    }

    // タスクを削除する処理
    private fun deleteTask(taskToDelete: Task){ // Taskを受け取る用に変更
        // (2) Repository にタスク削除を依頼する
        taskRepository.deleteTask(taskToDelete)

        // (3) Repository から最新のリストを再読み込みして画面を更新する
        loadTasks()

        // (4) Effectの発行（スナックバー）はそのまま残す
        viewModelScope.launch {
            _effect.emit(TaskListEffect.ShowSnackbar(message = "「$taskToDelete」を削除しました"))
        }
    }

    // (3) 新しい addTask() 関数を追加
    private  fun addTask(taskName: String){
        // Repository にタスク追加を依頼
        taskRepository.addTasks(taskName)

        // リストを再読み込みして画面を更新
        loadTasks()

        // ついでにスナックバーも出す
        viewModelScope.launch {
            _effect.emit(TaskListEffect.ShowSnackbar(message = "「$taskName」を追加しました"))
        }
    }

    // タスクのチェック状態をトグル（反転）する
    private fun toggleCheck(task: Task){
        // (a) taskの isChecked プロパティだけを反転させた "コピー" を作る
        val updatedTask = task.copy(isChecked = !task.isChecked)

        // (b) Repositoryに「このTaskで情報を更新して」と依頼
        taskRepository.updateTask(updatedTask)

        // (c) リストを再読み込みして画面を更新
        loadTasks()
    }
}
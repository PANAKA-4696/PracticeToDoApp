package jp.ac.neec.it.k023c0024.practicetodoapp.ui.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import jp.ac.neec.it.k023c0024.practicetodoapp.ui.theme.PracticeToDoAppTheme
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.style.TextDecoration
import jp.ac.neec.it.k023c0024.practicetodoapp.data.Task

//【賢いコンポーネント (Smart Component)】
// ViewModelと接続し、状態(State)の監視とイベント(Event)の送信を行う、
// 画面全体の親となるコンポーザブル。
@Composable
fun TaskListScreen(
    // (1) Hiltを使ってViewModelを取得する
    // `hiltViewModel()` と書くだけで、Hiltが自動的に
    // TaskListViewModel を見つけて、インスタンスを渡してくれます。
    viewModel: TaskListViewModel = hiltViewModel()
){
    // (2) ViewModelのUiStateを監視(collect)する
    // `collectAsStateWithLifecycle()` を使うことで、
    // uiState (StateFlow) の値が変わるたびに、`uiState` 変数が自動で更新され、
    // このコンポーザブルが再描画されます。
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // (3) Effect (SharedFlow) を監視する
    // スナックバー（画面下に出る一時的なメッセージ）を表示するための準備
    val snackbarHostState = remember{ SnackbarHostState() }

    // `LaunchedEffect` は、特定のキーが変わったときに {} の中の処理を実行します。
    // `viewModel.effect` をキーにすることで、新しいEffectが発行されるたびに
    // {} の中が実行されます。
    LaunchedEffect(viewModel.effect) {
        // ViewModelのEffect(SharedFlow)を監視
        viewModel.effect.collect { effect ->
            // Effectの種類によって処理を分岐
            when (effect) {
                // 「スナックバーを表示しろ」というEffectが来たら
                is TaskListEffect.ShowSnackbar -> {
                    // スナックバーを画面に表示する
                    snackbarHostState.showSnackbar(
                        message = effect.message,
                        withDismissAction = true
                    )
                }
            }
        }
    }

    // (4) 画面が表示されたことをViewModelに通知する
    // `LaunchedEffect(Unit)` は、このコンポーザブルが "初めて" 画面に表示されたときに
    // 1回だけ {} の中の処理を実行します。
    LaunchedEffect(Unit) {
        // ViewModelに「画面が表示されたよ(OnAppear)」というEventを送る
        viewModel.dispatch(TaskListEvent.OnAppear)
    }

    // (a) 入力テキストボックス用の「状態」をUI側で持つ
    // (これはViewModelのUiStateに入れても良いですが、UIで完結する状態はUIで持つのが一般的です)
    var inputText by remember { mutableStateOf("") }

    // (5) UIの枠組み (Scaffold)
    // `Scaffold` を使うと、スナックバーを表示する場所を簡単に用意できます。
    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        // (b) Scaffold の bottomBar (画面下部) に入力欄を追加
        bottomBar = {
            TaskInputBar(
                text = inputText,
                onTextChange = {inputText = it}, // テキストが変更されたら状態を更新
                onAddTask = {
                    // 追加ボタンが押されたら、Eventを発行
                    viewModel.dispatch(TaskListEvent.OnAddTask(inputText))
                    // テキストボックスを空にする
                    inputText = ""
                }
            )
        },
    ) { innerPadding ->
        // (6) 実際のリスト表示UIを呼び出す
        // 賢いコンポーネント(TaskListScreen)はロジックに集中し、
        // 実際の見た目は「Dumb(アホな)コンポーネント」に任せます。
        TodoList(
            uiState = uiState, // (a) 監視しているUiStateをそのまま渡す
            onDeleteTask = { task ->
                // (b) 削除ボタンが押されたら、ViewModelに「削除イベント」を送る
                viewModel.dispatch(TaskListEvent.OnDelete(task))
            },
            // (★ 3. TodoListに新しいイベント(onToggleCheck)を渡す)
            onToggleCheck = { task ->
                viewModel.dispatch(TaskListEvent.OnToggleCheck(task))
            },
            modifier = Modifier.padding(innerPadding) // (c) Scaffoldが計算した余白を渡す
        )
    }
}

// (7) 新しいコンポーザブル：タスク入力バー
@Composable
fun TaskInputBar(
    text: String,
    onTextChange: (String) -> Unit,
    onAddTask: () -> Unit,
    modifier: Modifier = Modifier
){
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp) //要素間のスペース
    ){
        // (a) テキスト入力欄
        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,
            label = { Text("新しいタスク") },
            modifier = Modifier.weight(1f) // 残りの幅を全部もらう
        )

        // (b) 追加ボタン
        Button(
            onClick = onAddTask,
            // テキストが空のときはボタンを押せないようにする
            enabled = text.isNotBlank()
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "タスクを追加"
            )
        }
    }
}


//【アホなコンポーネント (Dumb Component)】
// UIの「見た目」だけを担当する。ViewModelのことは何も知らない。
// (1) `uiState` を受け取って画面に表示する
// (2) ユーザー操作（クリックなど）を `onDeleteTask` のようなコールバック関数で親に通知するだけが仕事です。
@Composable
fun TodoList(
    // (★ 4. TodoList の引数を Task 対応に変更)
    uiState: TaskListUiState, // (1) 表示するデータ
    onDeleteTask: (Task) -> Unit, // (2) 親に通知するイベント String -> Taskに変更
    onToggleCheck: (Task) -> Unit, // 新しい引数の追加
    modifier: Modifier = Modifier
){
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(vertical = 8.dp)
    ){
        // `uiState.taskList` (ViewModelから来たリスト) を使って
        // `items` を実行します。
        // (★ 5. key を指定するとパフォーマンスが向上する)
        items(
            items = uiState.taskList,
            key = { task -> task.id } // (各タスクをIDで一意に識別する)
        ){ task -> // (taskName ではなく task オブジェクト全体を受け取る)
            TodoItem(
                task = task, // (★ 6. task オブジェクトを丸ごと渡す)
                // 削除(×)ボタンが押されたら...
                onDeleteClick = {
                    // ...親から渡された `onDeleteTask` 関数を呼び出す
                    onDeleteTask(task) // taskオブジェクトを渡す
                },
                onToggleCheck = {
                    onToggleCheck(task) // (★ 7. 新しいイベントを渡す)
                }
            )
        }
    }
}

//【アホなコンポーネント (Dumb Component)】
// ToDoの1行分の見た目だけを担当。
@Composable
// (★ 8. TodoItem の引数を Task 対応に変更)
fun TodoItem(
    task: Task, // (taskName や checked をバラバラに受け取るのをやめ、Taskで受け取る)
    onDeleteClick: () -> Unit, // (1) 削除ボタンが押されたことを親に通知する
    onToggleCheck: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        // (★ 9. Checkbox を Task の状態と連動させる)
        Checkbox(
            checked = task.isChecked, // (taskの状態でチェックON/OFFを決める)
            onCheckedChange = { onToggleCheck() } // (チェックが押されたらイベントを親に通知)
        )
        Spacer(modifier = Modifier.width(16.dp))

        // (★ 10. Text を Task の状態と連動させる)
        Text(
            text = task.name, // (taskの名前を表示)
            // (もしタスクがチェック済みなら、取り消し線を入れる)
            textDecoration = if (task.isChecked){
                TextDecoration.LineThrough
            } else {
                TextDecoration.None
            },
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(16.dp))

        // (2) IconButtonのonClickで、親から渡された関数を呼び出す
        IconButton(onClick = onDeleteClick){
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "タスクを削除"
            )
        }
    }
}

// --- プレビュー ---
// プレビューは `TodoList` (Dumbコンポーネント) に対して行います。
// これにより、ViewModelがなくてもUIの確認ができます。
// (★ 11. プレビューも Task オブジェクトを使うように修正)
@Preview(showBackground = true)
@Composable
fun TodoListPreview(){
    PracticeToDoAppTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ){
            // (1) プレビュー用のダミーデータ(UiState)を作る
            val dummyState = TaskListUiState(
                taskList = listOf(
                    Task(id = 1L, name = "プレビュー：Jetpack Compose", isChecked = false),
                    Task(id = 2L, name = "プレビュー：ToDoアプリ", isChecked = true) // (チェック済み)
                )
            )
            // プレビューをColumnで囲み、入力欄も表示してみる
            Column {
                // (2) ダミーデータをDumbコンポーネントに渡して表示
                TodoList(
                    uiState = dummyState,
                    onDeleteTask = {}, // プレビューでは何もしない
                    onToggleCheck = {} // 新しいイベントのダミーを追加
                )
                TaskInputBar(
                    text = "プレビューのテキスト",
                    onTextChange = {},
                    onAddTask = {}
                )
            }

        }
    }
}
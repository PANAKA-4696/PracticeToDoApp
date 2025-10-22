package jp.ac.neec.it.k023c0024.practicetodoapp.ui.list

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import jp.ac.neec.it.k023c0024.practicetodoapp.ui.theme.PracticeToDoAppTheme
import androidx.hilt.navigation.compose.hiltViewModel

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

    // (5) UIの枠組み (Scaffold)
    // `Scaffold` を使うと、スナックバーを表示する場所を簡単に用意できます。
    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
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
            modifier = Modifier.padding(innerPadding) // (c) Scaffoldが計算した余白を渡す
        )
    }
}

//【アホなコンポーネント (Dumb Component)】
// UIの「見た目」だけを担当する。ViewModelのことは何も知らない。
// (1) `uiState` を受け取って画面に表示する
// (2) ユーザー操作（クリックなど）を `onDeleteTask` のようなコールバック関数で親に通知するだけが仕事です。
@Composable
fun TodoList(
    uiState: TaskListUiState, // (1) 表示するデータ
    onDeleteTask: (String) -> Unit, // (2) 親に通知するイベント
    modifier: Modifier = Modifier
){
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(vertical = 8.dp)
    ){
        // `uiState.taskList` (ViewModelから来たリスト) を使って
        // `items` を実行します。
        items(uiState.taskList){ taskName ->
            TodoItem(
                taskName = taskName,
                checked = false, // (今はまだチェック機能は未実装)
                // 削除(×)ボタンが押されたら...
                onDeleteClick = {
                    // ...親から渡された `onDeleteTask` 関数を呼び出す
                    onDeleteTask(taskName)
                }
            )
        }
    }
}

//【アホなコンポーネント (Dumb Component)】
// ToDoの1行分の見た目だけを担当。
@Composable
fun TodoItem(
    taskName: String,
    checked: Boolean,
    onDeleteClick: () -> Unit, // (1) 削除ボタンが押されたことを親に通知する
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Checkbox(
            checked = checked,
            onCheckedChange = null
        )
        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = taskName,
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
                    "プレビュー：Jetpack Compose",
                    "プレビュー：ToDoアプリ"
                )
            )
            // (2) ダミーデータをDumbコンポーネントに渡して表示
            TodoList(
                uiState = dummyState,
                onDeleteTask = {} // プレビューでは何もしない
            )
        }
    }
}
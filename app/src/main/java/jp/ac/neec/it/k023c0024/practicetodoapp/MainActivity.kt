package jp.ac.neec.it.k023c0024.practicetodoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role.Companion.Checkbox
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import jp.ac.neec.it.k023c0024.practicetodoapp.ui.theme.PracticeToDoAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContent{ }の中が、この画面に表示する内容
        setContent {
            PracticeToDoAppTheme {//アプリのテーマ(デザイン)
                //Scaffold:アプリの枠組み Surface:土台や表面
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    //新しく作ったTodoListScreenを呼び出す
                    //Scaffoldが計算した余白(innerPadding)をmodifierとして渡す
                    TodoListScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
// ToDoの一行分
@Composable
fun TodoItem(taskName: String, checked: Boolean, modifier: Modifier = Modifier){
    Row(
        modifier = modifier
            .fillMaxSize()//Row全体を横幅いっぱいに
            .padding(horizontal = 16.dp, vertical = 8.dp), //横に16,縦に8の余白
        verticalAlignment = Alignment.CenterVertically //中の要素を縦方向の中央にそろえる
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = null //今はまだクリックしても何もなくてOK
        )
        Spacer(modifier = Modifier.width(16.dp)) //チェックボックスとテキストの間に16dpの隙間

        Text(
            text = taskName,
            modifier = Modifier.weight(1f) //このtextが残りのスペースを全部もらう
        )
        Spacer(modifier = Modifier.width(16.dp)) //テキストとボタンの間に16dpの隙間

        IconButton(onClick = {/* 今はまだクリックしても何もしなくてOK */}) {
            Icon(
                imageVector = Icons.Default.Close, //標準の「閉じる(X)」アイコン
                contentDescription = "タスクを削除" //読み上げ機能用の説明
            )
        }

    }
}

//プレビュー用の関数
@Preview(showBackground = true)
@Composable
fun TodoItemPreview(){
    PracticeToDoAppTheme {
        //Columnで縦に二つ並べてプレビューしてみましょう
        Column {
            TodoItem(taskName = "Jetpack Composeを学ぶ", checked = true)
            TodoItem(taskName = "ToDoアプリを完成させる", checked = false)
        }
    }
}

//ToDoリスト全体を表示する画面
@Composable
fun TodoListScreen(modifier: Modifier = Modifier){
    //(1)表示したいダミーのデータリストを作成。
    val taskList = listOf(
        "Jetpack Composeを学ぶ",
        "ToDoアプリを完成させる",
        "GitHubにプッシュする",
        "牛乳を買う",
        "部屋の掃除をする",
        "ランニングする",
        "本を読む"
    )

    //(2)スクロール可能なリスト
    LazyColumn(
        modifier = modifier.padding(vertical = 8.dp) //リストの上下に少し余白
    ){
        //(3)リストの数だけTodoItemを繰り返す
        items(taskList) { taskName ->
            TodoItem(taskName = taskName, checked = false)
        }
    }
}

//TodoListScreen用のプレビュー関数
@Preview(showBackground = true)
@Composable
fun TodoListScreenPreview(){
    PracticeToDoAppTheme {
        TodoListScreen()
    }
}

package jp.ac.neec.it.k023c0024.practicetodoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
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
                    //Greetingを呼び出すときのmodifierを、Scaffoldのpaddingを適用するものに変更
                    Greeting(//定義した関数を呼び出し
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
//Greeting関数の定義のほうを変更
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier){
    // Column に、呼び出し元から渡された modifier (Scaffoldのpaddingなど) を適用します。
    // その上で、さらに内側に 16dp の padding を追加します。
    //Textを縦に並べるColumnを追加
    Column(
        modifier = modifier.padding(16.dp)
    ){//周りに16dpの余白を追加
        Text(
            text = "こんにちは、 $name!",
            fontSize = 24.sp //文字サイズを24spに指定
        )
        Text(
            text = "ToDoアプリを作ろう！",
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PracticeToDoAppTheme {
        //Greeting("Android")を呼び出すだけ
        //modifierは渡さなくてOK(modifier = Modifierとデフォルト値が入っているため)
        //プレビュー側もmodifierを指定する必要はない
        Greeting("Android")
    }
}
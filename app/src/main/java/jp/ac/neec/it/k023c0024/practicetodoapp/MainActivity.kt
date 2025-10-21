package jp.ac.neec.it.k023c0024.practicetodoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import dagger.hilt.android.AndroidEntryPoint // ← (1) Hiltのimportを追加
import jp.ac.neec.it.k023c0024.practicetodoapp.ui.list.TaskListScreen // ← (2) これから作る画面のimport
import jp.ac.neec.it.k023c0024.practicetodoapp.ui.theme.PracticeToDoAppTheme

//Hiltの目印
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //setContentの中身をこれだけに書き換える
        setContent{
            PracticeToDoAppTheme {
                // これから作る、ViewModelと接続された
                // 「賢い」画面コンポーネントを呼び出す
                TaskListScreen()
            }
        }
    }
}
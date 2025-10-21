package jp.ac.neec.it.k023c0024.practicetodoapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp


// @HiltAndroidApp
// これを付けることで、Hiltが「このアプリは自分が管理する！」と認識します。
// Hiltはこのクラスを起点にして、コードの自動生成を開始します。
@HiltAndroidApp

// Androidアプリの本体である `Application` クラスを継承（機能を引き継ぐ）して、`TodoApplication` クラスを作ります。
class TodoApplication : Application() {
    // 今は中身はからっぽでOK
    // Hiltが裏側で必要な処理を追加してくれる
}
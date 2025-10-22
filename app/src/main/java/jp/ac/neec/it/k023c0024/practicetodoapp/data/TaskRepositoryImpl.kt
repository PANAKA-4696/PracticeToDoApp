package jp.ac.neec.it.k023c0024.practicetodoapp.data

import javax.inject.Inject

// TaskRepository の「実際の実装」クラス。
// (Impl = Implementation の略)
// @Inject constructor()を付けておくことで、Hiltがこのクラスの作り方を知ることができます。

class TaskRepositoryImpl @Inject constructor() : TaskRepository {
    //TaskRepository (設計図) で定義された getTasks() を「実装」する
    override fun getTasks(): List<String> {
        // ViewModel にあったダミーデータを、こちらに引っ越してくる
        return listOf(
            "【Repo】Jetpack Composeを学ぶ", // (Repoから来たことがわかるように)
            "【Repo】ToDoアプリを完成させる",
            "【Repo】GitHubにプッシュする",
            "【Repo】牛乳を買う",
            "【Repo】部屋の掃除をする",
            "【Repo】ランニングする",
            "【Repo】本を読む"
        )
    }
}
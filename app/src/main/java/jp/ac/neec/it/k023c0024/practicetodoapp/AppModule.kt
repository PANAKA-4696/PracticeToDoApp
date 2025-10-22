package jp.ac.neec.it.k023c0024.practicetodoapp

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import jp.ac.neec.it.k023c0024.practicetodoapp.data.TaskRepository
import jp.ac.neec.it.k023c0024.practicetodoapp.data.TaskRepositoryImpl
import javax.inject.Singleton
import dagger.hilt.components.SingletonComponent

// Hiltに「依存関係（どの設計図にどの実装を渡すか）」を教えるためのモジュール。
@Module
@InstallIn(SingletonComponent::class) // この設定をアプリ全体(Singleton)で有効にする
abstract class AppModule {
    //「TaskRepository (設計図) が欲しい」と言われたら、
    //「TaskRepositoryImpl (実装) のインスタンスを渡してあげて」とHiltに教える
    @Binds
    @Singleton // アプリ内で1つだけ生成（シングルトン）するようにする
    abstract  fun bindTaskRepository(
        impl: TaskRepositoryImpl
    ): TaskRepository
}
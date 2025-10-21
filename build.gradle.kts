// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false

    // Hiltのプラグイン（バージョン 2.51.1）をプロジェクトで使えるように定義します。
    // `apply false` は「今すぐここで使うんじゃなくて、使う準備だけしてね」という意味です。
    id("com.google.dagger.hilt.android") version "2.51.1" apply false
}
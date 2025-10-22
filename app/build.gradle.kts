plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)

    // 'kapt' (Kotlin Annotation Processing Tool) を有効にします。
    // Hiltは、私たちが書いた `@HiltViewModel` などの目印（アノテーション）をもとに
    // 必要なコードを "自動生成" します。kaptは、その自動生成をKotlinで行うための道具です。
    id("kotlin-kapt")

    // 手順1で定義したHiltプラグインを、この":app"モジュールで「実際に使います！」と宣言する
    id("com.google.dagger.hilt.android")
}

android {
    namespace = "jp.ac.neec.it.k023c0024.practicetodoapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "jp.ac.neec.it.k023c0024.practicetodoapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // Hiltのライブラリ本体
    // これにより `@HiltViewModel` などのHiltの機能が使えるようになります。
    implementation("com.google.dagger:hilt-android:2.51.1")

    // Hiltの「コード自動生成くん」（コンパイラ）です。
    // `kapt` の道具を使って、実際にコードを生成するのがこの子です。
    kapt("com.google.dagger:hilt-android-compiler:2.51.1")

    // ViewModelのStateFlowを、ライフサイクル（画面の表示中/非表示中）を
    // 考慮しながら安全に監視(collect)するためのライブラリです。
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.3")

    // HiltがCompose内でViewModelを簡単に見つけられるようにする
    // (`hiltViewModel()`関数を提供してくれる)ライブラリです。
    implementation("androidx.hilt:hilt-navigation-compose:1.2.0")
}

// kaptのおまじないです。
// これを入れておくと、Hiltがコード生成に失敗したときに、
// エラーメッセージをより分かりやすく表示してくれるようになります。
kapt {
    correctErrorTypes = true
}
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.undergroundaudio"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.undergroundaudio"
        minSdk = 21
        targetSdk = 35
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
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // Core ExoPlayer
    implementation("androidx.media3:media3-exoplayer:1.4.1")

    // UI components cho PlayerView (nếu bạn dùng layout XML/Compose Video/Audio UI)
    implementation ("androidx.media3:media3-ui:1.4.1")

    // MediaSessionService + tương tác notification, lockscreen, bluetooth
    implementation ("androidx.media3:media3-session:1.4.1")

    // Làm việc với URI từ SAF (ACTION_OPEN_DOCUMENT, ACTION_OPEN_DOCUMENT_TREE)
    implementation ("androidx.documentfile:documentfile:1.0.1")

    //Làm việc với Corountine
    implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.9.0")
    implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")

    // Jetpack compose
    implementation ("androidx.activity:activity-compose:1.9.0")
    implementation ("androidx.compose.ui:ui:1.7.0")
    implementation ("androidx.compose.material3:material3:1.3.0")
    implementation ("androidx.lifecycle:lifecycle-runtime-compose:2.8.4")

    //Notifivation and Compat
    implementation ("androidx.core:core-ktx:1.13.1")
    implementation ("androidx.media:media:1.7.0") // Cho backward compat điều khiển media

    //(Tùy chọn) Metadata & Image loading cho artwork
    //implementation "io.coil-kt:coil:2.6.0"
    //implementation "io.coil-kt:coil-compose:2.6.0" // Nếu dùng Compose

    //Lifecycle & ViewModel (quản lý state UI)
    //implementation "androidx.lifecycle:lifecycle-runtime-ktx:2.8.4"
    //implementation "androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.4"
}
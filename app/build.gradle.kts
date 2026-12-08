plugins {
    id("com.android.application") version "8.7.3"
    id("org.jetbrains.kotlin.android") version "1.9.24"
}
android {
    namespace = "ru.alyona.palette"
    compileSdk = 35

    defaultConfig {
        applicationId = "ru.alyona.palette"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
dependencies {
    implementation("androidx.core:core:1.13.0")
    implementation("androidx.recyclerview:recyclerview:1.1.0")
}

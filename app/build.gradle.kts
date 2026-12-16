plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.peach.robloxoptimizer"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.peach.robloxoptimizer"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}

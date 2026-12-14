
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.adshield.browser"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.adshield.browser"
        minSdk = 28
        targetSdk = 35
        versionCode = 2
        versionName = "0.2.0"
    }
}

dependencies {
    implementation("org.mozilla.geckoview:geckoview:162.0.20261204170453")
}

plugins {
    id("com.android.application") version "9.5.3"
}

android {
    namespace = "com.example.baith7"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.baith7"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }
}

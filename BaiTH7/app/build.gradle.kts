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

dependencies {
    implementation("androidx.activity:activity-ktx:1.13.0")
    implementation("androidx.appcompat:appcompat:1.8.0")
    implementation("androidx.constraintlayout:constraintlayout:2.2.2")
    implementation("com.google.android.material:material:1.14.0")
}

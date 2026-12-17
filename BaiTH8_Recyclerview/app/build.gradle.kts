plugins {
    id("com.android.application") version "9.5.3"
}

android {
    namespace = "com.example.baith8_recyclerview"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.baith8_recyclerview"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("androidx.cardview:cardview:1.0.0")
    implementation("androidx.activity:activity-ktx:1.13.0")
    implementation("androidx.appcompat:appcompat:1.8.0")
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation("com.google.android.material:material:1.14.0")
}

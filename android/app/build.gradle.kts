plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.vitalplay"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.vitalplay"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
}

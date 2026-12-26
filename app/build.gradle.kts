plugins {
    id("com.android.application")
}

android {
    namespace = "com.cuz.micosplash"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.cuz.micosplash"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    compileOnly("de.robv.android.xposed:api:82")
}

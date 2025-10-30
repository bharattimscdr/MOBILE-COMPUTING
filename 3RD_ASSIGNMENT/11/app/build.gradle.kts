plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.c03_11"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.c03_11"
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
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    // OkHttp for network calls
    implementation("com.squareup.okhttp3:okhttp:4.11.0")
// For our list (RecyclerView) and visual design (CardView)
    implementation("androidx.recyclerview:recyclerview:1.3.1")
    implementation("androidx.cardview:cardview:1.0.0")
// Add this to help with JSON parsing later
    implementation("com.google.code.gson:gson:2.10.1")
}
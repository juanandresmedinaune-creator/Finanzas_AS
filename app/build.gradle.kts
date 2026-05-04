plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)

    // 🔥 KSP (reemplaza kapt)
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.example.app_finanzas"

    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.app_finanzas"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.3"
    }
}

dependencies {

    // BASE
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    // COMPOSE
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)

    // NAVIGATION
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // VIEWMODEL
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")

    // ROOM (🔥 CON KSP)
    implementation("androidx.room:room-ktx:2.6.1")
    ksp("androidx.room:room-compiler:2.6.1")

    // RETROFIT
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // TESTS
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
}
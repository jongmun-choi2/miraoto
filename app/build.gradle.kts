plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.compose.compiler)
    id("com.google.devtools.ksp")
    id("com.google.dagger.hilt.android")
    id("com.google.gms.google-services")
    id("com.google.firebase.crashlytics")
}

android {
    namespace = "com.illuminarean.miraoto"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.illuminarean.miraoto"
        minSdk = 30
        targetSdk = 34
        versionCode = 3
        versionName = "0.2.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            isDebuggable = true
            isShrinkResources = false
            isMinifyEnabled = false

            buildConfigField("String", "SERVER_URL", "\"https://m.user-api-gw.dev.miraoto.jp\"")
            buildConfigField("String", "VERSION_NAME_KEY", "\"android_dev_app_version_name\"")
            buildConfigField("String", "VERSION_CODE_KEY", "\"android_dev_app_version_code\"")
            buildConfigField("String", "ESSENTIAL_KEY", "\"android_dev_app_essential\"")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        create("qa") {
            applicationIdSuffix = ".qa"
            isDebuggable = false
            isShrinkResources = false
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("debug")
            buildConfigField("String", "SERVER_URL", "\"https://m.user-api-gw.qa.miraoto.jp\"")
            buildConfigField("String", "VERSION_NAME_KEY", "\"android_prod_app_version_name\"")
            buildConfigField("String", "VERSION_CODE_KEY", "\"android_prod_app_version_code\"")
            buildConfigField("String", "ESSENTIAL_KEY", "\"android_prod_app_essential\"")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        create("stg") {
            applicationIdSuffix = ".stg"
            isDebuggable = false
            isShrinkResources = true
            isMinifyEnabled = true
            signingConfig = signingConfigs.getByName("debug")
            buildConfigField("String", "SERVER_URL", "\"https://user-api-gw.stg.miraoto.jp\"")
            buildConfigField("String", "VERSION_NAME_KEY", "\"android_stg_app_version_name\"")
            buildConfigField("String", "VERSION_CODE_KEY", "\"android_stg_app_version_code\"")
            buildConfigField("String", "ESSENTIAL_KEY", "\"android_stg_app_essential\"")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        release {
            isMinifyEnabled = false
            isShrinkResources = true
            isMinifyEnabled = true
            signingConfig = signingConfigs.getByName("debug")
            buildConfigField("String", "SERVER_URL", "\"https://user-api-gw.dev.miraoto.jp\"")
            buildConfigField("String", "VERSION_NAME_KEY", "\"android_prod_app_version_name\"")
            buildConfigField("String", "VERSION_CODE_KEY", "\"android_prod_app_version_code\"")
            buildConfigField("String", "ESSENTIAL_KEY", "\"android_prod_app_essential\"")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        buildConfig = true
        compose = true
        viewBinding = true
        dataBinding = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.firebase.config.ktx)
    implementation(libs.androidx.window)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // compose
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    debugImplementation(libs.androidx.ui.tooling)
    implementation(libs.androidx.navigation.compose)

    //Component
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.viewpager2)

    // retrofit2
    implementation(libs.retrofit)
    implementation(libs.okhttp)
    implementation(libs.logging.interceptor)

    // moshi
    implementation(libs.moshi.converter)
    ksp(libs.moshi.kotlin.codegen)

    // di - hilt
    implementation(libs.hilt.android)
    implementation(libs.androidx.hilt.navigation.compose)
    ksp(libs.hilt.compiler)

    // Firebase
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.crashlytics)
    implementation(libs.firebase.analytics)

    // Wheel Date Picker - Compose
    implementation(libs.wheelview)

    // EncryptedSharedPreferences
    implementation(libs.androidx.security.crypto.ktx)

    implementation(libs.androidx.fragment.ktx)

    // glide
    // Glide
    implementation(libs.glide)
    ksp(libs.compiler)

    implementation(libs.sceneview)
    implementation(libs.androidx.media3.exoplayer)
    implementation(libs.androidx.media3.exoplayer.dash)
    implementation(libs.androidx.media3.ui)

    // Blur
    implementation(libs.blurView)
}
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.ksp)
    alias(libs.plugins.ktLint)
    alias(libs.plugins.protobuf)
    alias(libs.plugins.hiltApplication)
    alias(libs.plugins.android.library)
//    alias(libs.plugins.google.crashlytics)
//    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
    alias(libs.plugins.jetbrains.kotlin.parcelize)
    alias(libs.plugins.safe.args.navigation)
//    alias(libs.plugins.google.services)
}

android {
    namespace = "com.hellotractor.notes.presentation"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        //consumerProguardFiles("consumer-rules.pro")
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

    kotlin {
        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
    }
    buildFeatures{
        viewBinding = true
        dataBinding = true
    }
}

dependencies {
    implementation(project(":domain"))
    implementation(libs.bundles.coroutines)
    implementation(libs.androidx.datetime)
    implementation(libs.bundles.android)
    implementation(libs.bundles.hilt)
    implementation(libs.bundles.utilities)
    implementation(libs.bundles.google)
    implementation(libs.bundles.firebase)
    implementation(libs.bundles.viewModels)
    implementation(libs.bundles.navigation)
    implementation(libs.bundles.image.tools)
    implementation(libs.kotlin.extension)
    ksp(libs.hilt.compiler)
}

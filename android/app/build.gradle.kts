plugins {
    id("com.android.application")
    id("kotlin-android")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.jasrmgdev.juan_by_juan"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_17.toString()
    }

    defaultConfig {
      applicationId = "com.jasrmgdev.juan_by_juan"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    flavorDimensions += "environment"
    productFlavors {
      // each non-prod flavor gets its own application id so all four installs sit side by side
      create("dev") {
        dimension = "environment"
        applicationIdSuffix = ".dev"
        versionNameSuffix = "-dev"
        resValue("string", "app_name", "Juan by Juan DEV")
      }
      create("uat") {
        dimension = "environment"
        applicationIdSuffix = ".uat"
        versionNameSuffix ="-uat"
        resValue("string", "app_name", "Juan by Juan UAT")
      }
      create("qat") {
        dimension = "environment"
        applicationIdSuffix = ".qat"
        versionNameSuffix ="-qat"
        resValue("string", "app_name", "Juan by Juan QAT")
      }
      create("prod") {
        dimension = "environment"
        resValue("string", "app_name", "Juan by Juan")
      }
    }

    buildTypes {
        release {
            // TODO: Add your own signing config for the release build.
            // Signing with the debug keys for now, so `flutter run --release` works.
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

flutter {
    source = "../.."
}

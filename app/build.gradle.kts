plugins {
    id("com.android.application")
}

android {
    namespace = "com.nyklundamade.pickulacka"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.nyklundamade.pickulacka"
        minSdk = 26
        targetSdk = 36
        versionCode = 12
        versionName = "1.8"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        buildConfigField("String", "TEST_DEVICE_ID", "\"\"")
    }

    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        debug {
            // Hash testovacího telefonu (vypíše ho AdMob/UMP do Logcatu). Jen pro ladicí verzi:
            // testovací reklamy a vynucený formulář GDPR jako v EU.
            buildConfigField("String", "TEST_DEVICE_ID", "\"C352EA010C0305993CF2406A8CE887EA\"")
        }
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {

    implementation("androidx.appcompat:appcompat:1.8.0")
    implementation("com.google.android.material:material:1.14.0")
    implementation("androidx.constraintlayout:constraintlayout:2.2.2")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")

    implementation("com.google.android.play:app-update:2.1.0")
    implementation("com.google.android.gms:play-services-ads:25.6.0")
    implementation("com.google.android.ump:user-messaging-platform:4.0.0")
}
plugins {
    id("com.android.application") version "9.0.1"
}

android {
    namespace = "com.n0711.acsc423.lab6"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.n0711.acsc423.lab6"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
}

dependencies {
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test:core:1.6.1")
    androidTestImplementation("androidx.test:runner:1.6.2")
    implementation("androidx.recyclerview:recyclerview:1.4.0")
}

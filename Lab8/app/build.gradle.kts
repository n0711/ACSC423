plugins {
    id("com.android.application") version "9.0.1"
}

android {
    namespace = "com.n0711.acsc423.lab8"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.n0711.acsc423.lab8"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("com.android.volley:volley:1.2.1")
    implementation("com.google.code.gson:gson:2.10")
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    testImplementation("junit:junit:4.13.2")
}

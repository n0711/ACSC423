import java.util.Properties

plugins {
    id("com.android.application") version "9.0.1"
}

val mapsKey = Properties().apply {
    val local = rootProject.file("local.properties")
    if (local.isFile) local.inputStream().use { load(it) }
    val secrets = rootProject.file("secrets.properties")
    if (secrets.isFile) secrets.inputStream().use { load(it) }
}.getProperty("MAPS_API_KEY", "MISSING_MAPS_API_KEY")

android {
    namespace = "com.n0711.acsc423.lab7"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.n0711.acsc423.lab7"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        manifestPlaceholders["MAPS_API_KEY"] = mapsKey
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("com.google.android.gms:play-services-maps:20.0.0")
    implementation("androidx.fragment:fragment:1.8.9")
    implementation("androidx.core:core:1.16.0")
    testImplementation("junit:junit:4.13.2")
}

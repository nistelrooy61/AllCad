plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.nistelrooy61.allcad"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.nistelrooy61.allcad"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
    }

    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.0")
    implementation("androidx.activity:activity-compose:1.9.0")
    implementation(platform("androidx.compose:compose-bom:2024.05.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")

    // Açık Kaynak Harita Motoru (MapLibre)
    implementation("org.maplibre.gl:android-sdk:11.0.0")

    // Açık Kaynak Koordinat Dönüşüm Motoru (ITRF96 / TUREF)
    implementation("org.locationtech.proj4j:proj4j:1.3.0")
    implementation("org.locationtech.proj4j:proj4j-epsg:1.3.0")

    // Açık Kaynak Geometri ve Alan/Mesafe Hesaplama (JTS)
    implementation("org.locationtech.jts:jts-core:1.19.0")
}

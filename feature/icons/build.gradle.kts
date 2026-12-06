// :feature:icons : Galerie des 10 icônes de lanceur (S17).
// Étape prévue : M2. Squelette M0, voir docs/STATUS.md.
plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "app.kavryt.feature.icons"
    compileSdk = libs.versions.compileSdk.get().toInt()

    defaultConfig {
        minSdk = libs.versions.minSdk.get().toInt()
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(project(":core:domain"))
    implementation(project(":core:model"))
    implementation(project(":core:common"))
    implementation(project(":core:designsystem"))
    implementation(project(":core:ui"))
}

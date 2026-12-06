// :feature:plugins : Catalogue, détail, installation et gestion des extensions (S04 à S09).
// Étape prévue : M5. Squelette M0, voir docs/STATUS.md.
plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "app.kavryt.feature.plugins"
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

// :feature:customization : Personnalisation et profils (S10 à S16).
// Étape prévue : M6. Squelette M0, voir docs/STATUS.md.
plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "app.kavryt.feature.customization"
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

// :core:datastore : Réglages persistants (DataStore).
// Étape prévue : M3. Squelette M0, voir docs/STATUS.md.
plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "app.kavryt.core.datastore"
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
    api(project(":core:model"))
    implementation(project(":core:common"))
}

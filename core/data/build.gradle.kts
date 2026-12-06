// :core:data : Dépôts : seul accès aux sources de données, exposent des Flow.
// Étape prévue : M3. Squelette M0, voir docs/STATUS.md.
plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "app.kavryt.core.data"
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
    api(project(":core:domain"))
    implementation(project(":core:model"))
    implementation(project(":core:common"))
    implementation(project(":core:datastore"))
    implementation(project(":core:database"))
    implementation(project(":core:network"))
    implementation(project(":core:security"))
}

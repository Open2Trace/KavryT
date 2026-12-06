plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "app.kavryt"
    compileSdk = libs.versions.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "app.kavryt"
        minSdk = libs.versions.minSdk.get().toInt()
        targetSdk = libs.versions.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0.0-m0"
    }

    buildTypes {
        debug {
            // Permet d'installer la version de test à côté d'une version publiée.
            applicationIdSuffix = ".debug"
        }
        release {
            // R8 et la signature de release arrivent à l'étape M10.
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    // L'application assemble les modules du produit (dossier de conception, section 2.1).
    // Hors produit : :tools:kvp-cli (construit et signe des .kvp, étapes M4 et M5) et :core:testing (tests).
    implementation(project(":core:common"))
    implementation(project(":core:data"))
    implementation(project(":core:database"))
    implementation(project(":core:datastore"))
    implementation(project(":core:designsystem"))
    implementation(project(":core:domain"))
    implementation(project(":core:model"))
    implementation(project(":core:network"))
    implementation(project(":core:security"))
    implementation(project(":core:ui"))
    implementation(project(":feature:backup"))
    implementation(project(":feature:customization"))
    implementation(project(":feature:dashboard"))
    implementation(project(":feature:icons"))
    implementation(project(":feature:onboarding"))
    implementation(project(":feature:plugins"))
    implementation(project(":feature:search"))
    implementation(project(":feature:settings"))
    implementation(project(":feature:updates"))
    implementation(project(":plugin:api"))
    implementation(project(":plugin:runtime"))
    implementation(project(":plugin:signing"))
    testImplementation(project(":core:testing"))

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui.tooling.preview)
    debugImplementation(libs.androidx.compose.ui.tooling)
}

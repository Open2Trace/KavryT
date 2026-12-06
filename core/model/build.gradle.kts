import org.jetbrains.kotlin.gradle.dsl.JvmTarget

// :core:model : Modèles purs (JVM) : icônes de lanceur, saisons, versions, identifiants.
// Étape prévue : M0 à M3. Module JVM pur : aucun import android.* autorisé.
plugins {
    `java-library`
    alias(libs.plugins.kotlin.jvm)
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

dependencies {
    testImplementation(libs.junit)
}

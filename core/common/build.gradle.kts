import org.jetbrains.kotlin.gradle.dsl.JvmTarget

// :core:common : Utilitaires et erreurs communes (JVM pur).
// Étape prévue : M3. Module JVM pur : aucun import android.* autorisé.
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

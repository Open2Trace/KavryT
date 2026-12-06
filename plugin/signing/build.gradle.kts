import org.jetbrains.kotlin.gradle.dsl.JvmTarget

// :plugin:signing : Format .kvp : lecture sûre, intégrité SHA-256, signature ECDSA P-256 (JVM pur).
// Étape prévue : M4. Module JVM pur : aucun import android.* autorisé.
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
    api(project(":plugin:api"))
    implementation(project(":core:common"))
    testImplementation(libs.junit)
}

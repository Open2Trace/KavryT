import org.jetbrains.kotlin.gradle.dsl.JvmTarget

// :tools:kvp-cli : Outil en ligne de commande : construire, signer et vérifier des .kvp (JVM pur).
// Étape prévue : M4. Module JVM pur : aucun import android.* autorisé.
plugins {
    application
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

application {
    mainClass.set("app.kavryt.tools.kvpcli.MainKt")
}

dependencies {
    implementation(project(":plugin:api"))
    implementation(project(":plugin:signing"))
    testImplementation(libs.junit)
}

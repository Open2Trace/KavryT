// Fichier de build racine : déclare les plugins sans les appliquer.
// Chaque module applique ceux dont il a besoin ; les versions viennent de gradle/libs.versions.toml.
//
// Avec Android Gradle plugin 9, Kotlin est intégré : il n'y a pas de plugin kotlin-android.
// Déclarer ici kotlin.jvm et kotlin.compose à la version voulue aligne aussi la version de Kotlin
// utilisée par AGP (qui embarque Kotlin 2.2.10 par défaut).
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.compose) apply false
}

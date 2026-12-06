# Architecture

Ce document décrit l'architecture **telle qu'elle est dans le code à l'étape M0**. Le dossier de conception reste la référence pour ce qui est prévu ; les écarts sont listés dans [STATUS.md](STATUS.md).

## Principes

- **Un sens de dépendance.** `:app` assemble tout. Les modules `feature` dépendent du domaine (`:core:domain`) et de l'interface commune (`:core:designsystem`, `:core:ui`), jamais de `:core:data` ni les uns des autres.
- **Le domaine ne connaît pas Android.** `:core:domain` définit les cas d'usage et les interfaces de dépôts ; `:core:data` les implémente et reste le seul à appeler les sources de données (réglages, base, réseau).
- **Six modules purs JVM**, sans aucun import `android.*` : `:core:model`, `:core:common`, `:core:domain`, `:plugin:api`, `:plugin:signing`, `:tools:kvp-cli`. Ils se compilent et se testent sans Android, donc sans téléphone et sans SDK.
- **Les outils restent hors de l'APK.** `:tools:kvp-cli` (construire, signer et vérifier des `.kvp`) et `:core:testing` (faux dépôts, données d'exemple) ne sont pas des dépendances de production.
- **MVVM et flux de données à sens unique** pour l'interface, avec Coroutines, DataStore et Room, à partir de l'étape M3.

## Les 25 modules

| Module | Type | Rôle | Étape |
|---|---|---|---|
| `:app` | Application | Point d'entrée, thème, navigation, alias d'icônes | M0, puis M2 et M9 |
| `:core:model` | JVM pur | Modèles purs : icônes de lanceur, saisons, versions | M0 à M3 |
| `:core:common` | JVM pur | Utilitaires et erreurs communes | M3 |
| `:core:domain` | JVM pur | Cas d'usage et interfaces de dépôts | M0 à M8 |
| `:core:designsystem` | Android | Thème Material 3, jetons, saisons, effets, polices | M1 |
| `:core:ui` | Android | Composants partagés : boutons, cartes, feuilles, états vides | M1 |
| `:core:data` | Android | Dépôts, seul accès aux sources de données | M3 |
| `:core:datastore` | Android | Réglages persistants | M3 |
| `:core:database` | Android | Room : extensions installées, historique, index de recherche | M3 |
| `:core:network` | Android | Client HTTPS et lecture du catalogue signé | M5 et M8 |
| `:core:security` | Android | Keystore, chiffrement des exports et sauvegardes | M6 |
| `:core:testing` | Android | Utilitaires de test | M3 |
| `:plugin:api` | JVM pur | Contrat d'extension : manifeste, permissions | M4 |
| `:plugin:signing` | JVM pur | Format `.kvp`, intégrité SHA-256, signature ECDSA P-256 | M4 |
| `:plugin:runtime` | Android | Installation, stockage, courtier de permissions, quarantaine | M5 |
| `:feature:onboarding` | Android | Premier lancement | M9 |
| `:feature:dashboard` | Android | Tableau de bord | M9 |
| `:feature:plugins` | Android | Catalogue, détail, installation et gestion des extensions | M5 |
| `:feature:customization` | Android | Personnalisation et profils | M6 |
| `:feature:icons` | Android | Galerie des 10 icônes de lanceur | M2 |
| `:feature:search` | Android | Recherche, filtres, historique, suggestions | M7 |
| `:feature:updates` | Android | Mises à jour réelles uniquement | M8 |
| `:feature:settings` | Android | 10 sections de réglages et réinitialisation | M3 |
| `:feature:backup` | Android | Export et import chiffrés, instantanés | M6 |
| `:tools:kvp-cli` | JVM pur | Outil en ligne de commande pour les `.kvp` | M4 |

À l'étape M0, seuls `LauncherIcon` (`:core:model`), `UpdateRules` (`:core:domain`) et l'écran provisoire de `:app` contiennent du code utile. Les autres modules ne contiennent qu'un fichier `Module.kt` qui les marque comme présents.

## Graphe des dépendances

Vue simplifiée : `:core:common` (utilisé presque partout) et `:core:model` (dans la plupart des modules) n'y figurent pas toujours, pour garder le schéma lisible. Les scripts `build.gradle.kts` font foi.

```mermaid
graph TD
    app[":app"] --> feature["feature:* (9 modules)"]
    app --> runtime[":plugin:runtime"]
    app --> data[":core:data"]
    feature --> domain[":core:domain"]
    feature --> ui[":core:ui"]
    ui --> designsystem[":core:designsystem"]
    data --> domain
    data --> datastore[":core:datastore"]
    data --> database[":core:database"]
    data --> network[":core:network"]
    data --> security[":core:security"]
    network --> security
    runtime --> signing[":plugin:signing"]
    runtime --> domain
    runtime --> security
    signing --> pluginapi[":plugin:api"]
    domain --> model[":core:model"]
    datastore --> model
    database --> model
```

Hors de ce graphe : `:core:testing` (dépend de `:core:domain` et `:core:model`, utilisé par les tests) et `:tools:kvp-cli` (dépend de `:plugin:api` et `:plugin:signing`).

## Outils de build

Les versions viennent toutes de `gradle/libs.versions.toml`. Elles ont été relevées sur les pages officielles le 2026-12-05 et n'ont pas encore été essayées ensemble (voir [STATUS.md](STATUS.md)).

| Élément | Version |
|---|---|
| Android Gradle plugin (AGP) | 9.5.3 |
| Gradle | 9.6.0 |
| Kotlin | 2.4.21 |
| JDK | 17 minimum |
| `compileSdk` et `targetSdk` | 37 |
| `minSdk` | 26 (Android 8.0) |
| Compose BOM | 2026.11.01 |
| activity-compose | 1.13.0 |
| JUnit | 4.13.2 |

Choix qui découlent d'AGP 9 :

- Kotlin est intégré à AGP : il n'y a pas de plugin `kotlin-android`. Les modules Android n'appliquent que le plugin Android, plus le plugin de compilation Compose pour `:app`.
- Les modules purs JVM utilisent le plugin `org.jetbrains.kotlin.jvm`. Le déclarer dans le script racine (`apply false`) aligne la version de Kotlin utilisée par AGP sur 2.4.21.
- `compileSdk` est à 37 parce que la version de Compose retenue l'exige.
- Les dépôts Maven sont déclarés une seule fois dans `settings.gradle.kts`, et un module ne peut pas en ajouter.

## Conventions

- Package racine `app.kavryt` ; chaque module a son propre sous-package (`app.kavryt.core.model`, `app.kavryt.feature.icons`, etc.), qui sert aussi d'espace de noms Android.
- Identifiant d'application `app.kavryt`, avec le suffixe `.debug` pour la version de test.
- Aucun texte d'interface écrit en dur dans les écrans : tout passe par `strings.xml`, en anglais (par défaut) et en français. Seuls les noms propres des 10 icônes (`LauncherIcon.displayName`, dans `:core:model`) ne sont pas traduits.

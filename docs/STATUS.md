# Statut du projet

Dernière mise à jour : 2026-12-06 — version 1.0.0-m0, étape M0 « Fondations ».

Ce fichier dit ce qui est fait, ce qui a été vérifié et comment, et ce qui ne l'est pas. Il ne contient que des faits contrôlés : quand une chose n'a pas été essayée, elle est écrite comme telle.

## Vocabulaire des statuts

| Statut | Sens |
|---|---|
| Conçu | Décrit dans le dossier de conception, aucun code |
| Écrit | Le code existe, il n'a pas été compilé |
| Compilé | Compilé avec succès |
| Testé (JVM) | Des tests automatiques s'exécutent et réussissent, sans téléphone |
| Testé (appareil) | Essayé sur un téléphone ou un émulateur |
| Terminé | Testé, documenté, relu |

Une fonction n'est jamais déclarée terminée si elle n'a pas été testée.

## Résumé de l'étape M0

| Élément | Statut |
|---|---|
| Projet Gradle de 25 modules, catalogue de versions, wrapper | Écrit (jamais synchronisé ni compilé avec Gradle) |
| Application installable (écran provisoire, icône, textes FR et EN) | Écrit |
| Modules purs JVM (6) | Compilés et testés à la main, hors Gradle |
| Workflow de CI GitHub | Premier passage le 2026-12-06 : arrêt sur « Permission denied » (`gradlew` non exécutable après l'envoi sur GitHub). Correctif écrit, pas encore revérifié |
| Documentation (README, docs/) | Écrite |

**Conclusion honnête : M0 n'est pas terminée.** Elle le sera quand le projet aura été synchronisé et compilé (par GitHub Actions ou Android Studio), et que l'écran provisoire se sera affiché sur un téléphone ou un émulateur.

## Statut par module

| Module | Contenu à ce jour | Statut |
|---|---|---|
| `:app` | Application, activité, écran provisoire Compose, ressources, icône adaptative | Écrit |
| `:core:model` | `LauncherIcon` (10 icônes) et 8 tests | Testé (JVM), à la main |
| `:core:domain` | `UpdateRules` et 5 tests | Testé (JVM), à la main |
| `:core:common`, `:plugin:api`, `:plugin:signing` | Un fichier de repère chacun | Compilé, à la main |
| `:tools:kvp-cli` | Point d'entrée provisoire : sans argument il affiche un message, avec un argument il échoue avec le code 2 | Compilé et exécuté, à la main |
| `:core:data`, `:core:database`, `:core:datastore`, `:core:designsystem`, `:core:network`, `:core:security`, `:core:testing`, `:core:ui` | Un fichier de repère chacun | Écrit |
| `:plugin:runtime` | Un fichier de repère | Écrit |
| `:feature:*` (9 modules) | Un fichier de repère chacun | Écrit |

Les modules marqués « à la main » ont été compilés avec le compilateur Kotlin 2.0.21 livré dans Gradle 8.14.3 (seul outil disponible là où le projet a été écrit) et testés avec JUnit 4.13.2. Ce n'est ni Kotlin 2.4.21 ni Gradle 9.6.0, qui sont les versions du projet.

## Ce qui a été vérifié, et comment

Un script de contrôle a été exécuté sur le projet tel qu'il est livré. Résultat : tous les contrôles passent.

| Contrôle | Résultat |
|---|---|
| Catalogue de versions : le fichier se lit, chaque `version.ref` existe, chaque référence `libs.*` des 27 scripts Gradle existe | Réussi |
| `settings.gradle.kts` déclare 25 modules, qui correspondent aux 25 dossiers | Réussi |
| Les 19 espaces de noms Android sont uniques | Réussi |
| Le graphe de dépendances n'a aucun cycle ; aucune des 9 fonctions ne dépend de `:core:data` ni d'une autre fonction | Réussi |
| Les 6 modules purs JVM ne dépendent que de modules purs JVM et n'importent rien d'`android.*` | Réussi |
| `:app` assemble les 22 modules du produit, ni `:tools:kvp-cli` ni `:core:testing` | Réussi |
| Les 10 fichiers XML sont bien formés ; toutes les ressources référencées existent ; les chaînes françaises et anglaises concordent | Réussi |
| Compilation à la main des 6 modules JVM, puis des tests : 8 tests dans `:core:model` et 5 dans `:core:domain`, tous réussis | Réussi |
| `kvp-cli` : le programme s'exécute, une commande inconnue sort avec le code 2 | Réussi |
| Syntaxe des 21 fichiers Kotlin Android et des 27 scripts Gradle (les « références introuvables », normales sans le SDK Android, sont ignorées) | Réussi |
| Contrôle négatif : une erreur de syntaxe volontaire est bien détectée par ce même contrôle | Réussi |

L'icône a été dessinée en SVG puis rendue en image pour vérifier que le K reste dans la zone sûre d'une icône adaptative. Le rendu par Android lui-même n'a pas été vu.

## Ce qui n'a pas été vérifié

- **La synchronisation et le build Gradle.** Aucun Android SDK ni accès réseau pour Gradle là où le projet a été écrit. Les versions d'AGP 9.5.3, Gradle 9.6.0, Kotlin 2.4.21, Compose BOM 2026.11.01 et activity-compose 1.13.0 ont été relevées sur les pages officielles, pas essayées ensemble.
- **La compilation de l'écran Compose.** Les appels d'API de `M0Screen.kt` et `MainActivity.kt` ont été relus un par un, rien de plus.
- **Le lancement sur un appareil**, le rendu de l'icône sur un lanceur et l'icône thématique d'Android 13.
- **Android lint** et la réduction de code R8 (R8 est désactivé jusqu'à M10).
- **Les tests avec la chaîne du projet** : ils tournent avec Kotlin 2.0.21, pas 2.4.21, et pas via la tâche Gradle `test`.
- **Le workflow `.github/workflows/ci.yml` en entier.** Son premier passage s'est arrêté dès l'étape de build (voir ci-dessus) : ni la synchronisation Gradle ni la compilation n'ont encore tourné.

## Écarts avec le dossier de conception

1. **Pas de plugins de convention.** Le dossier prévoit `build-logic/convention`. Chaque module a pour l'instant son propre script explicite. Raison : écrire une couche de plugins Gradle sans pouvoir la lancer ajoute des erreurs possibles au-dessus d'un build qui n'a pas encore tourné. À reprendre une fois le premier build réussi.
2. **Pas de lint Kotlin.** Ni ktlint ni detekt ne sont configurés, seulement un `.editorconfig`. Android lint n'est pas configuré : il garde les réglages par défaut d'AGP.
3. **La compilation de référence est la tienne.** Le dossier visait « Compilé (CI) ». Depuis le 2026-12-05, c'est toi qui compiles, avec le workflow GitHub fourni (premier passage le 2026-12-06) ou avec Android Studio.
4. **Activité provisoire.** `MainActivity` est exportée avec le filtre de lancement pour que l'application s'ouvre. À l'étape M2, elle devient non exportée et les 10 alias d'icônes prennent le relais.
5. **`:app` n'embarque pas les outils.** Le dossier range `:tools:kvp-cli` et `:core:testing` dans la famille « Outils ». Ils ne sont donc pas dans l'APK : `:core:testing` sert aux tests de `:app`, et `kvp-cli` servira à construire et signer des extensions (étapes M4 et M5).
6. **Pas encore de `LICENSE`, de `samples/`, de `release.yml`, ni des documents PLUGINS, ICONS, DESIGN et SECURITY.** Ils arrivent avec les étapes qui en ont besoin.

## Décisions en attente

- **Licence du code** (dossier, section 9.1) : à choisir avant de publier le projet.
- **Adresse du catalogue de mises à jour** (étape M8) : à fournir plus tard. Tant qu'il n'y en a pas, l'écran des mises à jour n'annoncera aucune mise à jour.

## Prochaine étape

1. Relancer la compilation (GitHub Actions ou Android Studio) et me transmettre la première erreur éventuelle.
2. Corriger jusqu'à un build propre, puis installer l'APK.
3. M1, le design system : commencer par une planche visuelle à valider avant d'écrire les composants.

# KAVRYT — Christmas Edition

Application Android de personnalisation, en Kotlin, Jetpack Compose et Material 3 : thème sombre de Noël, 10 icônes de lanceur, extensions signées, mises à jour vérifiées.

**Version actuelle : 1.0.0-m0, étape M0 « Fondations ».** C'est un squelette : l'application s'installe et affiche un écran provisoire. Les vrais écrans commencent à l'étape M1 (design system).

> **État réel.** Les modules purs JVM ont été compilés et testés à la main (13 tests, tous verts). Tout le reste (build Gradle, Compose, installation sur téléphone) est écrit mais **n'a pas encore été compilé**. Le détail, module par module, est dans [docs/STATUS.md](docs/STATUS.md).

## Compiler l'APK de test

Ce qu'il faut :

- Android Studio récent, en version stable.
- La plateforme Android **API 37** (Android Studio propose de l'installer pendant la synchronisation, sinon *Tools › SDK Manager*).
- Une connexion Internet à la première synchronisation : Gradle 9.6.0 et les bibliothèques sont téléchargés.
- JDK 17 ou plus : celui fourni avec Android Studio convient.
- Environ 3 Go de mémoire libre pour Gradle.

Étapes :

1. Dans Android Studio, *File › Open*, puis choisis le dossier `kavryt`.
2. Attends la fin de la synchronisation Gradle (barre de progression en bas). La première fois, c'est long.
3. *Build › Build Bundle(s) / APK(s) › Build APK(s)*.
   Ou en terminal, depuis le dossier du projet : `./gradlew :app:assembleDebug` (sous Windows : `gradlew.bat :app:assembleDebug`).
4. L'APK se trouve dans `app/build/outputs/apk/debug/app-debug.apk`. Son identifiant est `app.kavryt.debug`, pour qu'il puisse cohabiter avec une future version publiée.
5. Pour l'installer : bouton *Run* d'Android Studio avec un téléphone en mode développeur ou un émulateur (Android 8.0, API 26, ou plus récent), ou `adb install -r app/build/outputs/apk/debug/app-debug.apk`.

Ce que tu dois voir : un écran noir profond avec quelques flocons discrets, le titre KAVRYT, « Christmas Edition », quatre pastilles (rouge, vert, blanc, bleu glacier) et une carte « Les fondations sont posées » avec la version.

## Compiler sans Android Studio (GitHub Actions)

Si le projet est sur GitHub, le workflow `.github/workflows/ci.yml` construit l'APK à chaque envoi sur la branche `main`, ou à la demande (onglet *Actions*, workflow « CI », bouton *Run workflow*) :

1. Ouvre l'onglet **Actions** du dépôt, puis le dernier passage.
2. S'il est vert, descends tout en bas de la page du passage : dans la section **Artifacts**, télécharge `kavryt-debug-apk`. C'est un zip qui contient `app-debug.apk`.
3. Installe l'APK sur ton téléphone (Android te demandera d'autoriser l'installation depuis cette source).
4. S'il est rouge, ouvre le job `build`, repère la première ligne en rouge et envoie-moi une capture. Le journal complet se télécharge par la roue crantée en haut à droite (*Download log archive*).

Le fichier `gradlew` perd son droit d'exécution quand le projet passe par Windows ou par l'envoi de fichiers dans le navigateur : le workflow le rétablit lui-même (étape « Rendre gradlew exécutable »).

## Lancer les tests

```
./gradlew test
```

Cette commande compile tous les modules, y compris ceux qu'`assembleDebug` ne construit pas (`:tools:kvp-cli`, `:core:testing`), et exécute les 13 tests JVM : 8 dans `:core:model`, 5 dans `:core:domain`. Les rapports sont dans `core/model/build/reports/tests/test/index.html` et `core/domain/build/reports/tests/test/index.html`.

## Si ça ne compile pas

C'est possible : le build Gradle n'a jamais pu être lancé là où le projet a été écrit. Envoie-moi :

1. Le **premier** message d'erreur rouge de l'onglet *Build* d'Android Studio, ou du job `build` de GitHub Actions (pas la fin du journal : les erreurs suivantes en découlent presque toujours).
2. La version d'Android Studio (*Help › About*).
3. Le texte exact de toute alerte d'Android Studio sur le plugin Android Gradle.

Je corrige, tu recompiles. Chaque correction est notée dans [CHANGELOG.md](CHANGELOG.md).

### Si Android Studio refuse le plugin Android Gradle (AGP 9.5.3)

Les versions sont réunies dans `gradle/libs.versions.toml` (clé `agp`) et `gradle/wrapper/gradle-wrapper.properties` (version de Gradle). AGP 9.5 exige Gradle 9.6.0, JDK 17 et au plus l'API 37. Si ton Android Studio est trop ancien :

- Le plus simple est de le mettre à jour.
- Sinon, dis-moi la version d'AGP que ton Android Studio accepte : je baisse `agp` et la version de Gradle qui va avec, d'après le tableau de compatibilité officiel d'Android. Ne les change pas à la main au hasard, les deux doivent rester cohérents.

## Ce que contient M0

- 25 modules Gradle (voir [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md)) : l'application, 11 modules `core`, 3 modules `plugin`, 9 modules `feature` et 1 outil en ligne de commande. La plupart ne contiennent encore qu'un fichier de repère.
- Un catalogue de versions unique : `gradle/libs.versions.toml`.
- Une application installable : écran provisoire en Compose, thème sombre, textes en français et en anglais, icône adaptative (monogramme K) avec version thématique pour Android 13 et plus.
- Deux morceaux de code réel, testés :
  - `LauncherIcon` (`:core:model`) : la liste des 10 icônes de lanceur (Original KAVRYT, Christmas Edition, Christmas Neon, Christmas Snow, Christmas Red, Christmas Blue, Midnight, Dark, Neon, Minimal). Les icônes elles-mêmes arrivent à l'étape M2 : pour l'instant, seule la liste existe dans le code.
  - `UpdateRules` (`:core:domain`) : la règle qui décide si une mise à jour existe. Elle ne répond jamais « disponible » si le catalogue n'est pas vérifié ou si la version est absente.
- Aucune permission Android et aucun accès réseau dans cette version.

## Principes qui guident le projet

- KAVRYT ne demande jamais d'identifiants TikTok.
- Toute intégration avec un service tiers passe par ses interfaces officiellement autorisées, sans contourner ses restrictions ni son authentification.
- Une extension est un paquet `.kvp` signé et déclaratif. Du code téléchargé n'est jamais exécuté.
- Une mise à jour n'est affichée que si elle existe réellement et si le catalogue est vérifié.
- Une fonction n'est déclarée terminée qu'après avoir été testée. Le vocabulaire des statuts est expliqué dans [docs/STATUS.md](docs/STATUS.md).

## Documentation

| Fichier | Contenu |
|---|---|
| [docs/STATUS.md](docs/STATUS.md) | Ce qui est fait, vérifié ou non, et les écarts avec le dossier de conception |
| [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) | Modules, règles de dépendance, outils de build |
| [docs/ROADMAP.md](docs/ROADMAP.md) | Les étapes M0 à M10 |
| [docs/TESTING.md](docs/TESTING.md) | Comment tester et ce qui est testé |
| [CHANGELOG.md](CHANGELOG.md) | Historique des versions |

## Licence

Pas encore choisie : décision en attente. Tant qu'aucun fichier `LICENSE` n'existe, tous les droits sont réservés.

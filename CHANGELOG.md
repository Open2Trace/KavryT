# Historique des versions

Le format s'inspire de [Keep a Changelog](https://keepachangelog.com/fr/). Les numéros de version suivent [SemVer](https://semver.org/lang/fr/). Pendant le développement, chaque étape du plan porte le suffixe `-mN` (par exemple `1.0.0-m0`) ; la version `1.0.0` est visée à l'étape M10.

## [Non publié]

### Corrigé

- `ci.yml` : le premier passage du workflow s'arrêtait sur « Permission denied » (code 126) parce que `gradlew` perd son droit d'exécution quand le projet est envoyé sur GitHub depuis Windows ou le navigateur. Le workflow le rétablit maintenant lui-même (étape « Rendre gradlew exécutable »). Correctif écrit, pas encore revérifié par un nouveau passage.

### Ajouté

- README : section sur la compilation avec GitHub Actions.

## [1.0.0-m0] — 2026-12-06 — Étape M0, Fondations

### Ajouté

- Projet Gradle de 25 modules : `:app`, 11 modules `core`, 3 modules `plugin`, 9 modules `feature` et l'outil `:tools:kvp-cli`.
- Catalogue de versions unique (`gradle/libs.versions.toml`) : Android Gradle plugin 9.5.3, Gradle 9.6.0, Kotlin 2.4.21, Compose BOM 2026.11.01, `compileSdk` et `targetSdk` 37, `minSdk` 26.
- Wrapper Gradle (`gradlew`, `gradlew.bat`) pointant vers Gradle 9.6.0.
- Application installable : écran provisoire en Compose et Material 3, thème sombre aux couleurs de Noël, textes en français et en anglais, aucune permission.
- Icône adaptative (monogramme K, liseré bleu glacier) avec version thématique pour Android 13 et plus.
- `LauncherIcon` dans `:core:model` : la liste des 10 icônes de lanceur, avec 8 tests.
- `UpdateRules` dans `:core:domain` : une mise à jour n'est jamais annoncée si le catalogue n'est pas vérifié ou si la version est absente, avec 5 tests.
- `:tools:kvp-cli` : point d'entrée provisoire.
- Documentation : `README.md`, `docs/STATUS.md`, `docs/ARCHITECTURE.md`, `docs/ROADMAP.md`, `docs/TESTING.md`.
- Workflow GitHub Actions `ci.yml`, jamais exécuté.

### Limites connues

- Le build Gradle n'a pas été lancé : voir `docs/STATUS.md`.
- Pas de plugins de convention (`build-logic`) ni de lint Kotlin.
- `MainActivity` est exportée avec le filtre de lancement jusqu'à l'étape M2.
- Pas de fichier `LICENSE` : la licence reste à choisir.

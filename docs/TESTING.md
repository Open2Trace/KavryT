# Tests

Règle du projet : **une fonction n'est déclarée terminée que si elle a été testée**. Ce document dit comment lancer les tests, ce qu'ils vérifient aujourd'hui, et ce qui est prévu ensuite. Les statuts par module sont dans [STATUS.md](STATUS.md).

## Lancer les tests

Depuis le dossier du projet (sous Windows, remplace `./gradlew` par `gradlew.bat`) :

| Commande | Effet |
|---|---|
| `./gradlew test` | Compile tous les modules et exécute tous les tests JVM |
| `./gradlew :core:model:test` | Tests de `:core:model` seulement |
| `./gradlew :core:domain:test` | Tests de `:core:domain` seulement |
| `./gradlew :app:assembleDebug` | Construit l'APK de test, sans lancer de test |

Après une exécution, Gradle écrit un rapport HTML par module, par exemple `core/model/build/reports/tests/test/index.html`.

## Tests existants (étape M0)

Tous sont des tests JUnit 4 sur des modules purs JVM : ils ne demandent ni téléphone ni émulateur.

| Module | Test | Ce qu'il vérifie |
|---|---|---|
| `:core:model` | `ilYAExactementDixIcones` | Les 10 icônes de lanceur sont toutes présentes |
| | `lesIdentifiantsSontUniques` | Aucun identifiant d'icône en double |
| | `lesIdentifiantsSontEnMinusculesAvecTiretsBas` | Les identifiants gardent un format stable : minuscules séparées par des tirets bas |
| | `lIconeParDefautEstOriginal` | L'icône par défaut est « Original KAVRYT » |
| | `fromIdRetrouveChaqueIcone` | Retrouver une icône par son identifiant fonctionne pour les 10 |
| | `fromIdRenvoieNullPourUnIdentifiantInconnu` | Un identifiant inconnu ne donne aucune icône |
| | `cinqIconesDeNoelEtCinqIconesToutesSaisons` | 5 icônes de Noël et 5 icônes de toutes saisons |
| | `lesIconesDeNoelCommencentParChristmas` | Les icônes de Noël ont un identifiant en `christmas_…` |
| `:core:domain` | `uneVersionPlusRecenteEtVerifieeEstDisponible` | Une version plus récente, dans un catalogue vérifié, est « disponible » |
| | `laMemeVersionEstAJour` | La même version donne « à jour » |
| | `uneVersionPlusAncienneNEstJamaisProposee` | Une version plus ancienne n'est jamais proposée |
| | `uncatalogueNonVerifieNAnnonceJamaisDeMiseAJour` | Un catalogue non vérifié donne « impossible à vérifier », jamais « disponible » |
| | `sansVersionDansLeCatalogueOnNAffirmeRien` | Sans numéro de version dans le catalogue, rien n'est affirmé |

Le dernier groupe applique la règle du projet : ne jamais afficher une mise à jour comme disponible si elle n'existe pas réellement.

## Ce qui est prévu

La colonne « Vérification visée » de [ROADMAP.md](ROADMAP.md) donne, pour chaque étape, le niveau de test attendu. En résumé :

- **Tests JVM** (sans téléphone) : modèles, règles de mise à jour, format `.kvp`, signature et intégrité, courtier de permissions, réglages, recherche. Le dossier prévoit aussi des tests de sécurité sur le format `.kvp` (archives piégées, signatures invalides, retour en arrière de version).
- **Tests d'interface** : captures de référence du design system (M1), écrans de réglages, de personnalisation et de recherche.
- **Tests sur appareil** : bascule entre les 10 icônes de lanceur, installation d'une extension de bout en bout, notifications de mise à jour.

## Comment les contrôles de M0 ont été faits

Là où le projet a été écrit, il n'y a ni Android SDK, ni accès réseau pour Gradle. Les contrôles ont donc été faits sans Gradle, par un script qui :

1. lit le catalogue de versions et vérifie que chaque référence `libs.*` des scripts existe ;
2. compare `settings.gradle.kts` aux dossiers, vérifie l'unicité des espaces de noms, l'absence de cycle et les règles de dépendance ;
3. contrôle que les XML sont bien formés et que les ressources référencées existent ;
4. compile à la main les 6 modules purs JVM avec le compilateur Kotlin 2.0.21 et exécute les tests avec JUnit 4.13.2 ;
5. vérifie la syntaxe des fichiers Kotlin Android et des scripts Gradle, en ignorant les erreurs de références introuvables, normales sans le SDK, et en s'assurant sur une erreur volontaire que ce contrôle sait échouer.

Ces contrôles ne remplacent pas un vrai build : ils attrapent les fautes de structure et de syntaxe, pas celles qui n'apparaissent qu'avec le SDK, AGP et Compose. C'est ton premier build dans Android Studio qui fera foi.

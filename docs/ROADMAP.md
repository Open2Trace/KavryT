# Feuille de route

Le développement avance module par module. À chaque étape : j'écris, je vérifie tout ce qui peut l'être sans Android, tu compiles dans Android Studio, je corrige à partir des erreurs que tu me transmets, puis le statut est mis à jour dans [STATUS.md](STATUS.md). Rien n'est déclaré terminé avant d'avoir été testé.

Les numéros d'écrans (S01 à S31) renvoient au dossier de conception.

| Étape | Contenu | Vérification visée | Statut |
|---|---|---|---|
| **M0 Fondations** | Gradle multi-modules, catalogue de versions, plugins de convention, CI, lint, README, `docs/STATUS.md` | Compilé ; modules purs JVM compilés à la main ici | **Livrée, en attente de compilation chez toi.** Plugins de convention et lint reportés (voir [STATUS.md](STATUS.md)) |
| M1 Design system | Planche visuelle à valider, jetons, thèmes clair et sombre, polices, composants, effets (neige, lumières, givre), chargement, registre de saisons | Compilé ; captures de référence | À faire. Commence par la planche visuelle, à valider avant le code |
| M2 Multi-icônes | 10 icônes vectorielles adaptatives, alias, `IconManager`, galerie S17 | Testé (appareil), 3 lanceurs | À faire |
| M3 Données et réglages | DataStore, Room, 10 sections de réglages, réinitialisation, instantanés | Testé (JVM) et interface | À faire |
| M4 Plugins, socle | `:plugin:api`, `:plugin:signing`, `:tools:kvp-cli`, tests de sécurité | Testé (JVM), faisable sans Android | À faire |
| M5 Plugins, exécution et écrans | Installation, permissions, quarantaine, catalogue, S04 à S09, 3 extensions d'exemple | Testé (appareil) | À faire |
| M6 Personnalisation et sauvegardes | S10 à S16, profils, export et import chiffrés, S26 | Testé (JVM et interface) | À faire |
| M7 Recherche | Index, filtres, tris, historique, suggestions, S18 | Testé (JVM et interface) | À faire |
| M8 Mises à jour et notifications | Catalogue signé, états de mise à jour, WorkManager, canaux, S19 | Testé (JVM et appareil) | À faire. Demande l'adresse du catalogue |
| M9 Tableau de bord et finitions | S01, S02, S03, S30, transitions, chargement | Testé (interface) | À faire |
| M10 Durcissement et 1.0.0 | Revue de sécurité, performance (profil de base), accessibilité, documentation, APK signé | Terminé | À faire |

## Ordre et dépendances

- M1 précède les écrans : il fournit le thème et les composants que tous les modules `feature` réutilisent.
- M4 ne dépend pas d'Android : il peut être écrit et testé même si le build Android pose problème.
- M5 s'appuie sur M3 (stockage) et M4 (format et signature).
- M8 s'appuie sur M4 (vérification de signature) et sur l'adresse du catalogue, qui reste à fournir.

## Ce qui ne changera pas

Les principes listés dans le [README](../README.md) valent pour toutes les étapes : pas d'identifiants TikTok, uniquement des interfaces officiellement autorisées, aucun code téléchargé exécuté, aucune mise à jour annoncée si elle n'existe pas réellement.

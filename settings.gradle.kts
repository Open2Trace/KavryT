pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
    }
}

rootProject.name = "kavryt"

// 25 modules : l'application + 24 modules rangés en app, core, plugin, feature et tools.
include(":app")
include(":core:common")
include(":core:data")
include(":core:database")
include(":core:datastore")
include(":core:designsystem")
include(":core:domain")
include(":core:model")
include(":core:network")
include(":core:security")
include(":core:testing")
include(":core:ui")
include(":feature:backup")
include(":feature:customization")
include(":feature:dashboard")
include(":feature:icons")
include(":feature:onboarding")
include(":feature:plugins")
include(":feature:search")
include(":feature:settings")
include(":feature:updates")
include(":plugin:api")
include(":plugin:runtime")
include(":plugin:signing")
include(":tools:kvp-cli")

pluginManagement {
    includeBuild("build-logic")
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
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "TRAINING"
include(
    ":app",
    ":core:common",
    ":core:domain",
    ":core:data",
    ":core:designsystem",
    ":core:navigation",
    ":feature:onboarding",
    ":feature:mainmenu",
    ":feature:timer",
    ":feature:settings",
    ":feature:statistics",
)

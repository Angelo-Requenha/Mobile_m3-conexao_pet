rootProject.name = "ConexaoPet"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

// shared: código Kotlin comum (telas, estado e dados) usado por todas as plataformas.
include(":shared")
// androidApp: aplicativo Android que exibe as telas do módulo shared.
include(":androidApp")
// desktopApp: janela para testar o app no computador (Windows, macOS, Linux).
include(":desktopApp")

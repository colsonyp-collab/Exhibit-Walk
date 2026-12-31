pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // The PICO Spatial SDK is published here.
        maven {
            url = uri("https://artifact.bytedance.com/repository/Volcengine")
            name = "PicoSpatialSdk"
            content { includeGroupByRegex("com\\.pico.*") }
        }
    }
}

rootProject.name = "ExhibitWalk"
include(":app")

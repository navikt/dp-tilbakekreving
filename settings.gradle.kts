dependencyResolutionManagement {
    repositories {
        maven("https://github-package-registry-mirror.gc.nav.no/cached/maven-release")
    }
    versionCatalogs {
        create("libs") {
            from("no.nav.dagpenger:dp-version-catalog:20261202.357")
        }
    }
}

rootProject.name = "dp-tilbakekreving"

include("openapi")

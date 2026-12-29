pluginManagement {
    includeBuild("build-logic")
    repositories { google(); mavenCentral(); gradlePluginPortal() }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories { google(); mavenCentral() }
}
rootProject.name = "sample-android-app"
include(
    ":app",
    ":core:common", ":core:designsystem", ":core:network", ":core:database",
    ":core:security", ":core:testing", ":core:navigation",
    ":feature:authentication", ":feature:dashboard", ":feature:profile", ":feature:settings",
    ":data", ":domain",
)

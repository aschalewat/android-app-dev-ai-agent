plugins { `kotlin-dsl` }

java { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }

dependencies {
    compileOnly(libs.android.gradle.plugin)
    compileOnly(libs.kotlin.gradle.plugin)
    compileOnly(libs.compose.compiler.gradle.plugin)
    compileOnly(libs.ksp.gradle.plugin)
}

gradlePlugin {
    plugins {
        register("androidApplication") { id = "sample.android.application"; implementationClass = "AndroidApplicationConventionPlugin" }
        register("androidLibrary") { id = "sample.android.library"; implementationClass = "AndroidLibraryConventionPlugin" }
        register("androidCompose") { id = "sample.android.compose"; implementationClass = "AndroidComposeConventionPlugin" }
        register("androidHilt") { id = "sample.android.hilt"; implementationClass = "AndroidHiltConventionPlugin" }
        register("androidFeature") { id = "sample.android.feature"; implementationClass = "AndroidFeatureConventionPlugin" }
    }
}

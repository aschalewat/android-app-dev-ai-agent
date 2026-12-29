// Compiles and tests the Android-free parts of the sample (domain + data/auth) on a plain JVM.
// Exists because the Android SDK is not always available (CI sandboxes, quick local checks).
// It does NOT replace the real module builds.
plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.serialization)
}
sourceSets {
    main {
        kotlin.srcDirs("../../domain/src/main/kotlin", "../../data/src/main/kotlin")
        // Android-only code (Keystore, DataStore, Hilt modules) cannot compile on a plain JVM.
        kotlin.exclude("**/auth/local/**", "**/data/di/**")
    }
    test { kotlin.srcDirs("../../domain/src/test/kotlin", "../../data/src/test/kotlin") }
}
dependencies {
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.retrofit)
    implementation(libs.retrofit.kotlinx.serialization)
    implementation(libs.okhttp)
    implementation("javax.inject:javax.inject:1")
    testImplementation(libs.junit)
    testImplementation(libs.mockk)
    testImplementation(libs.turbine)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.okhttp.mockwebserver)
}
tasks.test { testLogging { events("passed", "failed", "skipped"); showStandardStreams = false } }

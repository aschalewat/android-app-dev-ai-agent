plugins {
    id("sample.android.library")
    id("sample.android.hilt")
    alias(libs.plugins.kotlin.serialization)
}
android {
    namespace = "com.example.sample.core.network"
    buildFeatures { buildConfig = true }
}
dependencies {
    api(libs.retrofit)
    api(libs.retrofit.kotlinx.serialization)
    api(libs.okhttp)
    implementation(libs.okhttp.logging)
    api(libs.kotlinx.serialization.json)
    implementation(project(":core:common"))
    testImplementation(libs.okhttp.mockwebserver)
}

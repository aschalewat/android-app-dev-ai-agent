plugins {
    id("sample.android.library")
    id("sample.android.hilt")
    alias(libs.plugins.kotlin.serialization)
}
android { namespace = "com.example.sample.data" }
dependencies {
    api(project(":domain"))
    implementation(project(":core:common"))
    implementation(project(":core:network"))
    implementation(project(":core:security"))
    implementation(project(":core:database"))
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.kotlinx.serialization.json)
    testImplementation(libs.okhttp.mockwebserver)
}

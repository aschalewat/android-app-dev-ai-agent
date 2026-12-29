plugins {
    id("sample.android.library")
    alias(libs.plugins.kotlin.serialization)
}
android { namespace = "com.example.sample.core.navigation" }
dependencies { api(libs.kotlinx.serialization.json) }

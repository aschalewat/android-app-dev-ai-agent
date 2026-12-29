plugins { id("sample.android.library") }
android { namespace = "com.example.sample.core.testing" }
dependencies {
    api(libs.kotlinx.coroutines.test)
    api(libs.junit)
    api(libs.turbine)
    api(project(":core:common"))
}

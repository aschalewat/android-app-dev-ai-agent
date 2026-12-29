plugins { id("sample.android.library") }
android { namespace = "com.example.sample.core.common" }
dependencies { api(libs.kotlinx.coroutines.core) }

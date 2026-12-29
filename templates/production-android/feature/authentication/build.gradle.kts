plugins { id("sample.android.feature") }
android { namespace = "com.example.sample.feature.authentication" }
dependencies { testImplementation(project(":core:testing")) }

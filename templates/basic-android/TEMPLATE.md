# Basic Android template
Single-module Kotlin + Compose + Material 3 + MVVM + Hilt + Navigation Compose app, Gradle Kotlin DSL with a version catalog.

Rename `com.example.basicapp` (package, namespace, applicationId), then `./gradlew assembleDebug testDebugUnitTest ktlintCheck detekt`.
Not compiled in the framework sandbox (no Android SDK). Catalog versions marked UNVERIFIED in `gradle/libs.versions.toml` must be confirmed first. Grow into the production template (`templates/production-android`) when you need modules.

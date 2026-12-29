# Scaffold checklist
1. `settings.gradle.kts` lists all modules.
2. Each module has `namespace`.
3. `gradle.properties` has `org.gradle.caching=true`, `org.gradle.parallel=true`.
4. `local.properties` is git-ignored; SDK via ANDROID_HOME.
5. Run `grep -R "com.example.app" .` to confirm placeholders replaced.

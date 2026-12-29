# Android development guide

## Workflow
1. `/android-init MyApp production` (or copy `templates/…`).
2. `/android-feature <description>` runs requirements → design → implementation → QA/security → independent review → remediation.
3. `./scripts/run-quality-checks.sh && ./scripts/run-tests.sh` locally; CI repeats them.
4. `/android-release <version>` prepares artifacts; a human runs the signed build and publishes.

## Architecture in practice
- Domain is pure Kotlin (`domain/` is a JVM module so it cannot import Android).
- Data layer maps DTO/Entity → Domain and converts failures to `AppError`.
- ViewModels expose one `StateFlow<UiState>`; effects via `Channel`.
- Hilt for DI; convention plugins in `build-logic` keep module build files tiny.

## Worked example
`examples/sample-android-app` implements email/password authentication: `domain` (use cases, validator), `data/auth` (Retrofit + `TokenStore`), `core:security` (AES-GCM Keystore cipher), `feature:authentication` (Compose + ViewModel), session-driven navigation in `app`. Lifecycle documents and independent reviews are in `examples/sample-android-app/docs/`; read `docs/reports/feature-report-authentication.md` there for what was and was not run.

## Environment variants
Flavors `dev|staging|prod` set `API_BASE_URL` (placeholder `.invalid` hosts). Signing uses env vars only.

## Dependencies
Add via `gradle/libs.versions.toml`; justify new dependencies in the PR. Versions: see `VERSIONS.md`.

## Platform notes
Windows: PowerShell scripts (`scripts/*.ps1`) and Git Bash for hooks. Linux/macOS: `scripts/*.sh`. Android Studio, IntelliJ and VS Code all work with the Gradle wrapper; Claude Code runs in a terminal beside them.

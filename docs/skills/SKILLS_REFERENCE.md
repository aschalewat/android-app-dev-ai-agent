# Skills reference

Skills live in `.claude/skills/<name>/SKILL.md` with supporting material in `references/` (progressive disclosure: the short SKILL.md is loaded when relevant; reference files are read only when needed). Agents preload skills via their `skills:` frontmatter. Every SKILL.md contains: description, when to use, required inputs, procedure, technical standards, examples, common mistakes, validation checklist, expected outputs (checked by `scripts/validate-claude-config.sh`). This table is generated from the files.

| Skill | Description | Reference files |
|---|---|---|
| `accessibility` | Make Android UIs accessible (TalkBack, contrast, scaling). | `references/checklist.md` |
| `android-project-initialisation` | Scaffold a new Android project from the framework templates with verified environment. | `references/scaffold-checklist.md` |
| `android-release-management` | Prepare signed releases, versioning and Play documentation. | `references/play-checklist.md` |
| `android-security` | Review/implement Android security per OWASP MASVS. | `references/grep-checks.md` |
| `authentication-implementation` | Implement email/password and token-based auth securely. | `references/auth-flow.md` |
| `cicd-implementation` | Implement GitHub Actions / GitLab CI pipelines for Android. | `references/pipeline-notes.md` |
| `clean-architecture` | Apply layered architecture with enforceable dependency rules. | `references/layer-checks.md` |
| `code-review` | Perform structured, severity-rated code review. | `references/checklist.md` |
| `dependency-vulnerability-assessment` | Assess dependencies for known vulnerabilities and licences. | `references/tools.md` |
| `gradle-build-management` | Maintain Gradle Kotlin DSL builds, version catalog and convention plugins. | `references/catalog-notes.md` |
| `integration-testing` | Test layers together: Room, MockWebServer, Hilt. | `references/patterns.md` |
| `jetpack-compose-development` | Build Compose UI following state-hoisting and Material 3. | `references/screen-template.md` |
| `kotlin-development` | Write idiomatic, safe, testable Kotlin for Android. | `references/idioms.md` |
| `material-design-3` | Apply Material 3 colour, typography, shape, components and adaptive layouts. | `references/tokens.md` |
| `mvvm-implementation` | Implement ViewModels, UiState, events and effects. | `references/viewmodel-template.md` |
| `navigation-implementation` | Implement Navigation Compose graphs with type-safe routes. | `references/nav-notes.md` |
| `performance-optimisation` | Measure and improve startup, rendering, memory, DB and network. | `references/checklist.md` |
| `retrofit-api-integration` | Implement Retrofit/OkHttp clients with auth, errors, retry and tests. | `references/client-template.md` |
| `room-database` | Design Room schemas, DAOs, migrations and tests. | `references/migration-template.md` |
| `technical-documentation` | Write accurate technical docs with Mermaid and ADRs. | `references/adr-template.md` |
| `ui-testing` | Write Compose UI and Espresso tests. | `references/compose-test.md` |
| `unit-testing` | Write fast, deterministic JVM unit tests. | `references/viewmodel-test.md` |

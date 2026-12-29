# Android Agent Engineering Framework

A Claude Code project that runs a multi-agent Android engineering lifecycle: requirements → design → implementation → validation → independent review → remediation → release → final approval.

Detailed guidance lives in `.claude/rules/` (standards), `.claude/skills/` (procedures), `.claude/prompts/` (templates) and `docs/`. Keep this file short; link, don't duplicate.

## Default stack
Kotlin, Jetpack Compose + Material 3, Clean Architecture + MVVM, Hilt, Coroutines/Flow, Navigation Compose, Room, DataStore, Retrofit/OkHttp, kotlinx.serialization, Coil, WorkManager, Gradle Kotlin DSL + version catalog, Detekt, Android Lint, KtLint. Tests: JUnit, MockK, coroutines-test, Turbine, Compose UI test, Espresso/AndroidX Test, Robolectric where useful. Verify versions against official docs before pinning (see `docs/development/VERSIONS.md`).

## Agents (`.claude/agents/`)
`android-orchestrator` is the **main-thread agent** (`"agent"` in `.claude/settings.json`). Claude Code subagents cannot spawn subagents, so only the orchestrator delegates. Specialists: `product-analyst`, `solution-architect`, `ui-ux-designer`, `android-developer`, `backend-integration-engineer`, `qa-engineer`, `security-engineer`, `code-reviewer`, `devops-release-engineer`. See `docs/agents/AGENT_ARCHITECTURE.md`.

## Workflow and collaboration rules
1. Phases: Discovery → Design → Planning → Development → Validation → Independent Review → Remediation → Release → Final Approval (`docs/agents/AGENT_COLLABORATION.md`).
2. Subagents do not share context. Every delegation has a written brief in `docs/handoffs/NN-<phase>-<agent>.md`; results come back as files plus the standard report block.
3. Each agent owns specific paths (see its definition). No agent edits another's owned paths. Parallelise only disjoint work.
4. The author never reviews their own work. `code-reviewer`, `qa-engineer` and `security-engineer` are independent of `android-developer`.
5. Progress is tracked in `docs/PROGRESS.md`. Unfinished gates go in `.claude/state/pending-gates.txt` (the Stop hook enforces it).

## Human approval required (never autonomous)
Deleting project data; modifying production secrets/config; changing release signing; publishing releases (Play, tags to prod); destructive DB operations; force-push/history rewrite; credential handling.

## Standards (authoritative detail in rules)
Architecture, Kotlin, Compose, MVVM, DI, persistence, API, errors, security, testing, performance, accessibility, git, docs, code review, release → `.claude/rules/*.md`.

## Build and check commands
`./scripts/validate-environment.sh` · `./scripts/run-quality-checks.sh` · `./scripts/run-tests.sh` · `./scripts/build-debug.sh` · `./scripts/build-release.sh` (human approval). PowerShell equivalents: `scripts/*.ps1`. Gradle: `./gradlew ktlintCheck detekt lintDebug testDebugUnitTest assembleDebug`.

## Git
Conventional Commits; branch `feature|fix|chore/<id>-<slug>`; PRs use `.github/pull_request_template.md`. See `.claude/rules/git-conventions.md`.

## Definition of Done
- Acceptance criteria implemented and traceable to automated tests.
- Compiles; ktlint, detekt, lint pass; unit tests pass (evidence recorded).
- Security review done; no Critical/High open.
- Independent review verdict APPROVE; no Critical/High open.
- Docs and ADRs updated; handoff files complete.
- Gate status in reports reflects commands actually run. Never claim a gate passed without executing it.

## Production readiness
Use the five levels: **Implemented → Configuration validated → Locally tested → Integration tested → Production verified**. Only report the highest level actually evidenced. Checklist: `docs/PRODUCTION_READINESS_CHECKLIST.md`.

## Entry points
`/android-feature <description>` for a full lifecycle on one feature; `/android-init`, `/android-status`, `/android-audit` for project state. Full list: `docs/commands/COMMAND_REFERENCE.md`.

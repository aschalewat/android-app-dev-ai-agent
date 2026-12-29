---
paths:
  - "**/*.kt"
---

# Kotlin coding standards
- Follow Kotlin coding conventions; formatting is enforced by ktlint (`.editorconfig`), static rules by Detekt.
- Prefer `val`, immutable data classes, sealed interfaces for state/errors; expose read-only types (`StateFlow`, `List`).
- No `!!` on external/unknown data; use safe calls, `requireNotNull` with message, or explicit error types.
- No `GlobalScope`; inject `CoroutineDispatcher`s; never hardcode `Dispatchers.*` in testable classes.
- Use `suspend` + structured concurrency; handle `CancellationException` (never swallow it).
- Public APIs have explicit return types; KDoc on public classes with non-obvious behaviour.
- Functions ≤ ~40 lines, classes with a single reason to change; avoid premature abstraction.
- No `TODO` without an issue reference. No commented-out code.

---
name: kotlin-development
description: Write idiomatic, safe, testable Kotlin for Android. Use when: Any Kotlin implementation or review.
---

# kotlin-development

## Description
Write idiomatic, safe, testable Kotlin for Android.

## When to use
Any Kotlin implementation or review.

## Required inputs
Task description, target module, existing conventions.

## Procedure
1. Read neighbouring code and .claude/rules/kotlin-coding-standards.md.
2. Model state with sealed interfaces and immutable data classes.
3. Use coroutines with injected dispatchers; propagate cancellation.
4. Write unit tests next to new logic.
5. Run ktlintFormat, detekt, unit tests for the module.

## Technical standards
Null-safety, immutability, explicit API visibility (internal by default in modules), no !!, no GlobalScope.

## Examples
```kotlin
sealed interface Result<out T> { data class Ok<T>(val v: T): Result<T>; data class Err(val e: AppError): Result<Nothing> }
```

Larger reference material: `references/idioms.md`.

## Common mistakes
Swallowing CancellationException; blocking in suspend functions; mutable public state.

## Validation checklist
- [ ] ktlint/detekt clean
- [ ] No !!/GlobalScope
- [ ] Tests added

## Expected outputs
Kotlin source and tests.

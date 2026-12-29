---
name: gradle-build-management
description: Maintain Gradle Kotlin DSL builds, version catalog and convention plugins. Use when: Build config changes.
---

# gradle-build-management

## Description
Maintain Gradle Kotlin DSL builds, version catalog and convention plugins.

## When to use
Build config changes.

## Required inputs
Change request.

## Procedure
1. Edit gradle/libs.versions.toml, never inline versions.
2. Share config in build-logic convention plugins.
3. Enable build cache/parallel; configuration cache where compatible.
4. Verify with ./gradlew help && assembleDebug.
5. Check AGP/Kotlin/Compose compiler compatibility matrix.

## Technical standards
Version catalog, convention plugins, no dynamic versions (`+`).

## Examples
`alias(libs.plugins.android.application)`.

Larger reference material: `references/catalog-notes.md`.

## Common mistakes
Dynamic versions; duplicated config per module.

## Validation checklist
- [ ] No inline versions
- [ ] Builds

## Expected outputs
Gradle changes.

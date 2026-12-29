---
name: android-project-initialisation
description: Scaffold a new Android project from the framework templates with verified environment. Use when: Starting a new app or adding the framework to an existing one.
---

# android-project-initialisation

## Description
Scaffold a new Android project from the framework templates with verified environment.

## When to use
Starting a new app or adding the framework to an existing one.

## Required inputs
App name, package id, minSdk, template (basic|production).

## Procedure
1. Run scripts/validate-environment.sh and note missing JDK/SDK.
2. Copy templates/<type> to the target (refuse to overwrite).
3. Rename package and app id consistently (directories, namespace, manifest, Gradle).
4. Check gradle/libs.versions.toml versions against official release notes; update if stale.
5. Generate Gradle wrapper if absent (`gradle wrapper`).
6. Run assembleDebug and unit tests if an SDK is present; otherwise record NOT RUN.

## Technical standards
Gradle Kotlin DSL, version catalog, namespace set in build.gradle.kts, no secrets, `.gitignore` includes local.properties and keystores.

## Examples
`/android-init Notes production` creates `notes/` with core/, feature/, build-logic/.

Larger reference material: `references/scaffold-checklist.md`.

## Common mistakes
Leaving `com.example.app` in some files; hardcoding SDK paths; committing local.properties.

## Validation checklist
- [ ] No placeholder package remains
- [ ] Wrapper present
- [ ] Environment report saved
- [ ] Build status honestly recorded

## Expected outputs
New project tree and environment report.

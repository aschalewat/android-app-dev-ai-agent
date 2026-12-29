---
description: Initialise a new Android project from a framework template
argument-hint: "<app name> [basic|production]"
---

# /android-init

**Purpose:** Create a new app from templates/basic-android or templates/production-android.

**Required inputs:** App name, package id, template (default production), minSdk.
**Arguments received:** $ARGUMENTS

**Delegation:** devops-release-engineer (build), android-developer. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Ask for app name/package only if missing.
2. Copy the chosen template into a new directory under the repo (never overwrite existing files; stop if the target exists).
3. Replace placeholders (`com.example.app`, app name) consistently.
4. Run `./scripts/validate-environment.sh` and report missing prerequisites.
5. Create docs/PROGRESS.md.
6. If an Android SDK exists, run `./gradlew assembleDebug`; otherwise state it was NOT RUN.

## Expected outputs
New project directory, docs/PROGRESS.md, environment report.

## Validation
Directory compiles when SDK is present; no leftover placeholders (`grep -r 'com.example.app'` only where intended).
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.

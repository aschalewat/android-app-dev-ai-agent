---
name: cicd-implementation
description: Implement GitHub Actions / GitLab CI pipelines for Android. Use when: CI/CD changes.
---

# cicd-implementation

## Description
Implement GitHub Actions / GitLab CI pipelines for Android.

## When to use
CI/CD changes.

## Required inputs
Target platform(s), secrets names.

## Procedure
1. Separate PR validation from release workflows.
2. Use pinned action versions, Gradle caching, JDK 17+ setup.
3. Steps: build, ktlint, detekt, lint, unit tests, dependency check, artifacts.
4. Release: manual approval environment, secrets from CI store, signing via env.
5. Never auto-publish to Play.

## Technical standards
Least-privilege tokens; no secrets echoed; artifacts retained briefly.

## Examples
See ci-cd/.

Larger reference material: `references/pipeline-notes.md`.

## Common mistakes
Secrets in logs; publishing on push to main.

## Validation checklist
- [ ] Pipelines YAML valid
- [ ] Manual gate for release

## Expected outputs
Pipeline files.

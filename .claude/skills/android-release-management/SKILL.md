---
name: android-release-management
description: Prepare signed releases, versioning and Play documentation. Use when: Release prep.
---

# android-release-management

## Description
Prepare signed releases, versioning and Play documentation.

## When to use
Release prep.

## Required inputs
Version, passed gates.

## Procedure
1. Verify gates evidenced.
2. Set versionName/Code.
3. Confirm signing by env vars.
4. Human approves; build bundleRelease/assembleRelease.
5. Verify signature; produce notes and Play checklist; stop before upload.

## Technical standards
See rules/release-management.md.

## Examples
`./scripts/build-release.sh` (human-run).

Larger reference material: `references/play-checklist.md`.

## Common mistakes
Committing keystores; reusing versionCode.

## Validation checklist
- [ ] Approval recorded
- [ ] Signature verified

## Expected outputs
Release docs/artifacts.

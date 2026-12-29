---
name: android-security
description: Review/implement Android security per OWASP MASVS. Use when: Security review or secure feature work.
---

# android-security

## Description
Review/implement Android security per OWASP MASVS.

## When to use
Security review or secure feature work.

## Required inputs
Scope, manifest, network config.

## Procedure
1. Inventory: permissions, exported components, deep links, WebViews, storage, network config.
2. Check secrets and logging.
3. Check auth/token storage and crypto usage.
4. Run dependency scan (see dependency-vulnerability-assessment).
5. Write findings with severity and file:line.

## Technical standards
MASVS areas: STORAGE, CRYPTO, AUTH, NETWORK, PLATFORM, CODE, RESILIENCE.

## Examples
See reference grep set.

Larger reference material: `references/grep-checks.md`.

## Common mistakes
Reporting scanner results when scanner did not run; printing secrets in the report.

## Validation checklist
- [ ] Findings cite evidence
- [ ] NOT CHECKED listed

## Expected outputs
Security review doc.

---
name: code-review
description: Perform structured, severity-rated code review. Use when: Reviewing diffs.
---

# code-review

## Description
Perform structured, severity-rated code review.

## When to use
Reviewing diffs.

## Required inputs
Diff, design, requirements.

## Procedure
1. Read the diff fully; map to requirements.
2. Check correctness, architecture, security, perf, maintainability, tests.
3. Run static analysis if available.
4. Write findings with file:line and fix suggestions.
5. Give verdict per rules/code-review.md.

## Technical standards
Severity scheme in rules/code-review.md.

## Examples
`HIGH | data/AuthRepo.kt:42 | token logged | remove log`.

Larger reference material: `references/checklist.md`.

## Common mistakes
Style nitpicks drowning real issues; trusting summaries.

## Validation checklist
- [ ] Verdict consistent

## Expected outputs
Review doc.

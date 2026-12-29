---
name: ui-testing
description: Write Compose UI and Espresso tests. Use when: Screens and flows.
---

# ui-testing

## Description
Write Compose UI and Espresso tests.

## When to use
Screens and flows.

## Required inputs
Screen spec, test tags.

## Procedure
1. Use createComposeRule/createAndroidComposeRule.
2. Test rendering per state and interactions via semantics.
3. Add accessibility checks.
4. Run on emulator/device (connectedDebugAndroidTest); if none, record NOT RUN.

## Technical standards
Prefer semantics over tags; avoid sleeps; use waitUntil.

## Examples
`composeRule.onNodeWithText("Sign in").assertIsEnabled()`.

Larger reference material: `references/compose-test.md`.

## Common mistakes
Brittle index-based selectors; skipping error state.

## Validation checklist
- [ ] each UI state
- [ ] a11y

## Expected outputs
UI tests.

---
name: jetpack-compose-development
description: Build Compose UI following state-hoisting and Material 3. Use when: Creating or changing screens/components.
---

# jetpack-compose-development

## Description
Build Compose UI following state-hoisting and Material 3.

## When to use
Creating or changing screens/components.

## Required inputs
Screen spec from docs/design, UiState/events contract.

## Procedure
1. Define `UiState` and `UiEvent` first.
2. Write stateless `XxxContent(state, onEvent, modifier)` and a thin `XxxScreen(viewModel)` that collects state.
3. Implement all states (loading, empty, error, content).
4. Add previews (light/dark/large font).
5. Add Compose UI tests with test tags/semantics.

## Technical standards
Material 3 theme roles, `collectAsStateWithLifecycle`, stable parameters, string resources, a11y semantics.

## Examples
See references/screen-template.md.

Larger reference material: `references/screen-template.md`.

## Common mistakes
Collecting state without lifecycle; business logic in composables; hardcoded colours/strings.

## Validation checklist
- [ ] All states
- [ ] Previews
- [ ] a11y semantics
- [ ] UI test

## Expected outputs
Composables, previews, UI tests.

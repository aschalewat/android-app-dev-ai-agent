---
name: navigation-implementation
description: Implement Navigation Compose graphs with type-safe routes. Use when: Adding screens/flows/deep links.
---

# navigation-implementation

## Description
Implement Navigation Compose graphs with type-safe routes.

## When to use
Adding screens/flows/deep links.

## Required inputs
Navigation flow doc.

## Procedure
1. Define routes (type-safe @Serializable objects in current Navigation Compose; verify version).
2. Per-feature nav graph extension functions.
3. Pass IDs not objects; use SavedStateHandle.
4. Deep links validated.
5. Test with TestNavHostController.

## Technical standards
Single NavHost; feature modules expose `fun NavGraphBuilder.xxxGraph(navController)`.

## Examples
`composable<ProfileRoute> { ProfileScreen() }`.

Larger reference material: `references/nav-notes.md`.

## Common mistakes
Passing large objects; navigating from composition; unvalidated deep links.

## Validation checklist
- [ ] Back stack behaviour tested

## Expected outputs
Nav graph code and tests.

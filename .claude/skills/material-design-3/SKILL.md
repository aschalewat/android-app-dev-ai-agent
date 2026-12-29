---
name: material-design-3
description: Apply Material 3 colour, typography, shape, components and adaptive layouts. Use when: Defining themes/tokens or choosing components.
---

# material-design-3

## Description
Apply Material 3 colour, typography, shape, components and adaptive layouts.

## When to use
Defining themes/tokens or choosing components.

## Required inputs
Brand constraints, target devices.

## Procedure
1. Define ColorScheme (light/dark, optional dynamic colour on API 31+ with fallback).
2. Define Typography and Shapes; spacing tokens in designsystem.
3. Choose M3 components (TopAppBar, NavigationBar, ListItem, Cards, Dialogs).
4. Use WindowSizeClass for adaptive navigation (bar/rail/drawer).
5. Check contrast.

## Technical standards
Use colour roles (primary, onPrimary, surfaceContainer…), no raw hex in feature code.

## Examples
`MaterialTheme(colorScheme = if (dark) darkScheme else lightScheme, typography = AppTypography)`.

Larger reference material: `references/tokens.md`.

## Common mistakes
Using Material 2 components; overriding colours per-component; ignoring dark theme.

## Validation checklist
- [ ] Light+dark
- [ ] Contrast ≥4.5:1
- [ ] Adaptive layouts

## Expected outputs
Theme code and design-token doc.

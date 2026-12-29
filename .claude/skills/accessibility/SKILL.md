---
name: accessibility
description: Make Android UIs accessible (TalkBack, contrast, scaling). Use when: UI design or review.
---

# accessibility

## Description
Make Android UIs accessible (TalkBack, contrast, scaling).

## When to use
UI design or review.

## Required inputs
Screen specs.

## Procedure
1. Check targets ≥48dp, contrast, font scale 200%.
2. Add contentDescription/semantics/roles.
3. Verify focus order and merging.
4. Run accessibility checks in Compose tests.

## Technical standards
WCAG 2.2 AA mapped to Android.

## Examples
`Modifier.semantics { heading() }`.

Larger reference material: `references/checklist.md`.

## Common mistakes
Decorative images with descriptions; colour-only meaning.

## Validation checklist
- [ ] TalkBack pass
- [ ] 200% font

## Expected outputs
A11y findings/fixes.

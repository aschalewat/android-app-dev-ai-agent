---
name: clean-architecture
description: Apply layered architecture with enforceable dependency rules. Use when: Designing modules, adding use cases/repositories, reviewing layering.
---

# clean-architecture

## Description
Apply layered architecture with enforceable dependency rules.

## When to use
Designing modules, adding use cases/repositories, reviewing layering.

## Required inputs
Requirements, current module graph.

## Procedure
1. Identify domain models and use cases.
2. Define repository interfaces in domain.
3. Implement in data with mappers.
4. Wire with Hilt in app/feature modules.
5. Verify no inward-rule violations (grep imports).

## Technical standards
Dependency rule; domain is pure Kotlin; mapping at boundaries.

## Examples
`feature:auth -> domain <- data`.

Larger reference material: `references/layer-checks.md`.

## Common mistakes
Leaking DTO/Entity to UI; use cases that only forward calls; domain importing Android.

## Validation checklist
- [ ] Imports checked
- [ ] Mappers tested

## Expected outputs
Design doc and code.

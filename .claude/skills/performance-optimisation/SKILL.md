---
name: performance-optimisation
description: Measure and improve startup, rendering, memory, DB and network. Use when: Perf work or review.
---

# performance-optimisation

## Description
Measure and improve startup, rendering, memory, DB and network.

## When to use
Perf work or review.

## Required inputs
Target flow, device class.

## Procedure
1. Establish baseline (Macrobenchmark, Layout Inspector, StrictMode, query plans).
2. Find the dominant cost.
3. Fix one thing at a time.
4. Re-measure and record.

## Technical standards
Never optimise without measurement; document trade-offs.

## Examples
`@Stable`/immutable models; `LazyColumn(key = { it.id })`.

Larger reference material: `references/checklist.md`.

## Common mistakes
Premature optimisation; measuring on emulator only.

## Validation checklist
- [ ] before/after numbers

## Expected outputs
Perf report.

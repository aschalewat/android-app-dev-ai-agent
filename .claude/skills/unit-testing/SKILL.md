---
name: unit-testing
description: Write fast, deterministic JVM unit tests. Use when: New logic or bug fix.
---

# unit-testing

## Description
Write fast, deterministic JVM unit tests.

## When to use
New logic or bug fix.

## Required inputs
Class under test, acceptance criteria.

## Procedure
1. List behaviours and edge cases.
2. Use fakes for repositories; MockK for boundaries.
3. `runTest` with injected TestDispatcher; Turbine for Flow.
4. Run ./gradlew testDebugUnitTest.

## Technical standards
AAA, one behaviour per test, no sleeps.

## Examples
See reference.

Larger reference material: `references/viewmodel-test.md`.

## Common mistakes
Testing implementation details; shared mutable fixtures.

## Validation checklist
- [ ] Edge/error cases
- [ ] Deterministic

## Expected outputs
Test classes.

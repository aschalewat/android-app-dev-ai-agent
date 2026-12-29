---
name: integration-testing
description: Test layers together: Room, MockWebServer, Hilt. Use when: Repository/sync/auth flows.
---

# integration-testing

## Description
Test layers together: Room, MockWebServer, Hilt.

## When to use
Repository/sync/auth flows.

## Required inputs
Component boundaries.

## Procedure
1. In-memory Room DB test for DAOs.
2. MockWebServer for API + repository.
3. Hilt test modules to swap bindings.
4. WorkManager tests via TestListenableWorkerBuilder.

## Technical standards
Real components inside the boundary, fakes outside.

## Examples
`Room.inMemoryDatabaseBuilder(context, AppDb::class.java).build()`.

Larger reference material: `references/patterns.md`.

## Common mistakes
Hitting real network; shared state between tests.

## Validation checklist
- [ ] failure modes covered

## Expected outputs
Integration tests.

---
name: room-database
description: Design Room schemas, DAOs, migrations and tests. Use when: Any persistence work.
---

# room-database

## Description
Design Room schemas, DAOs, migrations and tests.

## When to use
Any persistence work.

## Required inputs
Data model and queries.

## Procedure
1. Define entities with indices and foreign keys.
2. DAOs with Flow reads, suspend writes, @Transaction where needed.
3. Enable exportSchema and commit schema JSON.
4. Write Migration + MigrationTestHelper test.
5. In-memory DAO tests.

## Technical standards
No destructive fallback; entities internal to data; TypeConverters minimal.

## Examples
`@Database(entities=[NoteEntity::class], version=2, exportSchema=true)`.

Larger reference material: `references/migration-template.md`.

## Common mistakes
Forgetting to bump version; missing indices; main-thread queries.

## Validation checklist
- [ ] Schema JSON committed
- [ ] Migration tested

## Expected outputs
Entities, DAOs, migrations, tests.

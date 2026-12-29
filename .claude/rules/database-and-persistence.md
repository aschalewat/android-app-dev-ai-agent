---
paths:
  - "**/{data,database}/**/*.kt"
---

# Database and persistence
- Room: one `@Database` per app/module boundary; `exportSchema = true` with schema directory committed; every schema change has a `Migration` and a migration test. No `fallbackToDestructiveMigration` in production (needs human approval).
- DAOs return `Flow` for observed data and `suspend` for writes; queries off the main thread (Room enforces this).
- Index columns used in WHERE/JOIN; avoid `SELECT *` on wide tables; use transactions for multi-step writes.
- Entities are internal to `data`; map to domain models.
- Preferences/settings in DataStore (Proto or Preferences). Secrets/tokens never in plain DataStore/SharedPreferences (see security rule).
- Destructive database operations require human approval.

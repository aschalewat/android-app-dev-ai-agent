---
description: Design or change Room schema with migrations
argument-hint: "<entity/schema change>"
---

# /android-database

**Purpose:** Schema design, DAOs, migrations and tests.

**Required inputs:** Data requirements; existing schema JSON.
**Arguments received:** $ARGUMENTS

**Delegation:** solution-architect, android-developer, qa-engineer. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Architect designs schema change and migration plan.
2. Developer implements entities/DAOs/Migration.
3. QA writes migration + DAO tests.
4. Destructive migrations require human approval.

## Expected outputs
Entities, DAOs, Migration, exported schema, tests.

## Validation
Schema JSON updated; migration test passes (or NOT RUN with reason).
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.

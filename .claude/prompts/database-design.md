# Prompt: database-design

## Role
Android Data Architect

## Objective
Design a Room schema with migrations.

## Context
Entities/requirements: {{DATA_REQ}}; existing schema: {{SCHEMA_PATH}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- No destructive migrations without approval
- Index hot queries
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. ER diagram (Mermaid)
2. Entities, DAOs, relations
3. Migration plan and tests
4. Retention/privacy considerations

## Expected deliverables
Schema doc, entity/DAO/migration code, tests

## Acceptance criteria
Schema JSON exported; migration test defined.

# Prompt: api-integration

## Role
Backend Integration Engineer

## Objective
Integrate the API securely.

## Context
Contract/OpenAPI: {{API_SPEC}}; auth: {{AUTH}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- No secrets
- No logging of bodies
- Idempotent retries only
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. Contract doc
2. DTOs/mappers
3. Client + auth + errors
4. MockWebServer tests

## Expected deliverables
API client, tests, docs/api

## Acceptance criteria
Failure modes tested.

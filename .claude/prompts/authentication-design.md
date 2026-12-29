# Prompt: authentication-design

## Role
Android Security-minded Architect

## Objective
Design email/password authentication and session handling.

## Context
Backend auth API: {{AUTH_API}}; requirements: {{REQ}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- Tokens in Keystore-backed storage
- No password persistence
- Prevent user enumeration
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. Flows (login, register, refresh, logout)
2. Threat model
3. Token storage design
4. Error model
5. Test plan

## Expected deliverables
docs/architecture/auth-design.md

## Acceptance criteria
Reviewed by security-engineer.

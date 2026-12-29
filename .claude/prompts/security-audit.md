# Prompt: security-audit

## Role
Android Security Engineer

## Objective
Audit against OWASP MASVS.

## Context
Scope: {{SCOPE}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- Redact secrets
- Evidence per finding
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. Inventory attack surface
2. Run checks/scanners
3. Rate findings
4. Remediation
5. List NOT CHECKED

## Expected deliverables
docs/security/security-review-*.md

## Acceptance criteria
Findings with file:line, severity.

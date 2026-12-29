# Prompt: production-readiness

## Role
Release Manager and Auditor

## Objective
Assess production readiness honestly.

## Context
Reports: {{REPORTS}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- Only evidenced claims
- Use 5-level status
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. Check each gate
2. Fill matrix
3. List unresolved issues
4. Recommendation

## Expected deliverables
docs/reports/production-readiness-*.md

## Acceptance criteria
Each status cites evidence.

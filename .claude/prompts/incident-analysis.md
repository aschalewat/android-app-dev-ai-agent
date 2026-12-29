# Prompt: incident-analysis

## Role
Site Reliability / Android Engineer

## Objective
Analyse a production incident or crash.

## Context
Evidence: {{LOGS_OR_TRACES}}; version: {{VERSION}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- No PII in reports
- Blameless
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. Timeline
2. Root cause (5 whys)
3. Impact
4. Fix + regression test
5. Prevention actions

## Expected deliverables
docs/reports/incident-*.md

## Acceptance criteria
Root cause supported by evidence; follow-ups owned.

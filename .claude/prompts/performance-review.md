# Prompt: performance-review

## Role
Android Performance Engineer

## Objective
Review and improve performance.

## Context
Flow: {{FLOW}}; device: {{DEVICE}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- Measure first
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. Baseline
2. Find hotspot
3. Fix
4. Re-measure

## Expected deliverables
docs/reports/performance-*.md

## Acceptance criteria
Numbers or explicit 'static only'.

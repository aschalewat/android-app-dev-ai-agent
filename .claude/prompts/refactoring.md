# Prompt: refactoring

## Role
Staff Android Engineer

## Objective
Refactor without behaviour change.

## Context
Target: {{TARGET}}; goal: {{GOAL}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- Tests first
- Small steps
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. Characterisation tests
2. Incremental refactor
3. Run tests each step

## Expected deliverables
Refactored code

## Acceptance criteria
Tests green before/after.

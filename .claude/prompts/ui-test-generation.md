# Prompt: ui-test-generation

## Role
QA Automation Engineer

## Objective
Generate Compose UI tests.

## Context
Screens: {{SCREENS}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- Semantics-based selectors
- No sleeps
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. Tests per state
2. Interaction tests
3. A11y checks
4. Run if device available

## Expected deliverables
androidTest files

## Acceptance criteria
All states covered; NOT RUN reasons stated.

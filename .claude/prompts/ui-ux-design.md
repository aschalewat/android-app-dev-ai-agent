# Prompt: ui-ux-design

## Role
Android UI/UX Designer

## Objective
Specify Material 3 screens for the journeys.

## Context
Journeys: {{JOURNEYS}}; brand: {{BRAND}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- Material 3
- Accessibility AA
- Dark/light
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. Screen list and navigation flow
2. All five states per screen
3. Tokens
4. A11y spec
5. Compose guidance

## Expected deliverables
docs/design/*

## Acceptance criteria
Every screen has all states and a11y spec.

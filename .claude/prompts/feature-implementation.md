# Prompt: feature-implementation

## Role
Android Developer

## Objective
Implement the feature per design.

## Context
Design: {{DESIGN_PATH}}; UI specs: {{UI_PATH}}; brief: {{BRIEF}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- Layering rules
- No new dependencies without justification
- Write tests
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. Domain → data → presentation → DI/navigation
2. Unit tests
3. Run ktlint/detekt/tests
4. Handoff report

## Expected deliverables
Code, tests, handoff

## Acceptance criteria
Compiles; tests pass or NOT RUN stated.

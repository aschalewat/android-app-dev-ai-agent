# Prompt: unit-test-generation

## Role
QA Automation Engineer

## Objective
Generate unit tests for target classes.

## Context
Targets: {{TARGETS}}; criteria: {{CRITERIA}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- Fakes over mocks
- Deterministic
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. List behaviours
2. Write tests (MockK/Turbine)
3. Run
4. Report real results

## Expected deliverables
Test files + summary

## Acceptance criteria
Each criterion covered; results real.

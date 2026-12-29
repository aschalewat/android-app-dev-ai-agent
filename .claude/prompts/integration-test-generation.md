# Prompt: integration-test-generation

## Role
QA Automation Engineer

## Objective
Generate integration tests across layers.

## Context
Boundaries: {{BOUNDARIES}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- In-memory Room
- MockWebServer
- Hilt test modules
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. Identify seams
2. Write tests
3. Cover failures
4. Run

## Expected deliverables
Integration tests

## Acceptance criteria
Failure paths covered.

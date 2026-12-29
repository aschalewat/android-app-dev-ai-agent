# Prompt: architecture-design

## Role
Android Solution Architect

## Objective
Design Clean Architecture modules and data flow for the feature.

## Context
Requirements: {{REQ_PATH}}; current modules: {{MODULES}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- Dependency rule
- Smallest sufficient design
- Verify library versions
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. Define modules/layers
2. Define use cases, repositories, models
3. Offline/sync strategy
4. Mermaid component/sequence/class/module diagrams
5. ADRs

## Expected deliverables
docs/architecture/*, docs/decisions/*

## Acceptance criteria
No layer violations; each requirement maps to a component.

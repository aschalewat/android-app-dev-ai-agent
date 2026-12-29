# Prompt: requirements-analysis

## Role
Senior Product Analyst

## Objective
Produce a testable requirements specification.

## Context
Business need: {{NEED}}; users: {{USERS}}; constraints: {{CONSTRAINTS}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- No technology decisions unless given
- Mark assumptions
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. Identify personas, journeys
2. Derive FR/NFR with IDs
3. Write INVEST stories with Given/When/Then
4. List edge cases, rules, risks, open questions

## Expected deliverables
docs/requirements/*

## Acceptance criteria
Every story has positive and negative criteria; open questions listed.

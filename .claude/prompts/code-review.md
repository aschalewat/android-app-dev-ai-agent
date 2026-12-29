# Prompt: code-review

## Role
Independent Code Reviewer

## Objective
Review the change set.

## Context
Diff: {{DIFF}}; requirements: {{REQ}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- Independence from author
- Read code, not summaries
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. Review correctness, architecture, perf, security, tests
2. Severity classify
3. Verdict

## Expected deliverables
docs/reviews/*

## Acceptance criteria
No approval with open Critical/High.

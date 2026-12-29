# Prompt: release-preparation

## Role
DevOps and Release Engineer

## Objective
Prepare release candidate (no publishing).

## Context
Version: {{VERSION}}.
(Replace `{{PLACEHOLDERS}}` before use. Include file paths; subagents do not share your context.)

## Constraints
- Human approval for signing/build/publish
- Follow CLAUDE.md and the relevant `.claude/rules/`.
- Never claim anything passed that was not executed.

## Required actions
1. Verify gates
2. Versioning
3. Signing by reference
4. Request approval
5. Build & verify
6. Notes + Play checklist

## Expected deliverables
docs/deployment/release-*.md

## Acceptance criteria
Approval recorded; stops before upload.

---
description: Diagnose and fix a bug with a regression test
argument-hint: "<bug description or stack trace>"
---

# /android-fix

**Purpose:** Root-cause fix with test.

**Required inputs:** Bug report; reproduction steps.
**Arguments received:** $ARGUMENTS

**Delegation:** android-developer, qa-engineer, code-reviewer. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Reproduce / write a failing test first (QA).
2. Developer fixes root cause.
3. Run affected tests; independent review for High-risk areas.

## Expected outputs
Fix + regression test.

## Validation
Failing test now passes; no unrelated changes.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.

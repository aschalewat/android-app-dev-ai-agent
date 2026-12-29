---
description: Generate and run tests for a feature or module
argument-hint: "<module/feature/path>"
---

# /android-test

**Purpose:** Increase verified coverage of acceptance criteria.

**Required inputs:** Target; acceptance criteria.
**Arguments received:** $ARGUMENTS

**Delegation:** qa-engineer. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Brief QA with target and criteria.
2. QA writes missing tests and runs `./scripts/run-tests.sh`.
3. Report real results and untested areas.

## Expected outputs
Tests, docs/testing/*, reports/test-summary.md.

## Validation
Counts of pass/fail are from the actual run.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.

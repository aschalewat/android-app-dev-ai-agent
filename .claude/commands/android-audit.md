---
description: Whole-project production-readiness audit
argument-hint: "[scope]"
---

# /android-audit

**Purpose:** Independent readiness assessment.

**Required inputs:** None.
**Arguments received:** $ARGUMENTS

**Delegation:** qa-engineer, security-engineer, code-reviewer, devops-release-engineer. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Run quality checks script.
2. Invoke the three independent agents in parallel (read-only scopes).
3. Compile docs/reports/audit-<date>.md using the 5-level status matrix.

## Expected outputs
Audit report.

## Validation
Each row states the highest evidenced level.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.

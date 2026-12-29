---
description: Independent code review of current changes
argument-hint: "[branch|diff|path]"
---

# /android-review

**Purpose:** Severity-rated independent review.

**Required inputs:** Diff target (default: working tree vs main).
**Arguments received:** $ARGUMENTS

**Delegation:** code-reviewer. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Compute changed files with git diff.
2. Invoke code-reviewer fresh with file list and requirements; do NOT pass author summaries.
3. Present verdict and findings.

## Expected outputs
docs/reviews/*.

## Validation
Verdict consistent with severities.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.

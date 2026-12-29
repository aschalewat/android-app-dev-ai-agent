---
description: Security assessment of the project or a change
argument-hint: "[scope]"
---

# /android-security

**Purpose:** MASVS-aligned security review.

**Required inputs:** Scope (default: whole repo).
**Arguments received:** $ARGUMENTS

**Delegation:** security-engineer. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Run `scripts/run-quality-checks.sh --security` if available.
2. Delegate to security-engineer.
3. Report findings with severities; list NOT CHECKED areas.

## Expected outputs
docs/security/security-review-*.md.

## Validation
Every finding has file:line evidence; secrets redacted.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.

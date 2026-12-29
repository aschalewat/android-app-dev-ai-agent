---
description: Prepare a release (never publishes)
argument-hint: "<version>"
---

# /android-release

**Purpose:** Release readiness and artifacts.

**Required inputs:** Version; evidence of upstream gates.
**Arguments received:** $ARGUMENTS

**Delegation:** devops-release-engineer, security-engineer, code-reviewer, qa-engineer. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Verify gates in reports; run `/android-audit` if stale.
2. Validate version and signing config by reference.
3. ASK THE HUMAN to approve release build, then run build-release.
4. Write release notes and Play checklist; STOP before upload/tagging until human approves.

## Expected outputs
Signed AAB/APK (if keys provided by human), docs/deployment/release-*.md.

## Validation
Artifacts verified; approval recorded.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.

---
description: Build the project and report real results
argument-hint: "[debug|release]"
---

# /android-build

**Purpose:** Build and report exactly what happened.

**Required inputs:** Variant (default debug). Release needs human approval.
**Arguments received:** $ARGUMENTS

**Delegation:** devops-release-engineer. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Run `./scripts/validate-environment.sh`.
2. Debug: `./scripts/build-debug.sh`. Release: ask the human to confirm, then `./scripts/build-release.sh`.
3. Report success/failure with the tail of output; if SDK missing say NOT RUN.

## Expected outputs
Build artifact paths; reports/build-<date>.md.

## Validation
Artifacts exist on disk; never claim success without the exit code.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.

---
description: Show project and gate status
argument-hint: ""
---

# /android-status

**Purpose:** Report progress without changing code.

**Required inputs:** None.
**Arguments received:** $ARGUMENTS

**Delegation:** none (orchestrator). Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Read docs/PROGRESS.md, .claude/state/*, latest reports.
2. Run `./scripts/validate-environment.sh` (quick).
3. Summarise: phase, open tasks, open findings, gates evidenced vs not.

## Expected outputs
Chat summary.

## Validation
Matches files; unknowns flagged.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.

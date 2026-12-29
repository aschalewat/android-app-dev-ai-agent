---
description: Create or update technical documentation
argument-hint: "<scope>"
---

# /android-document

**Purpose:** Docs consistent with code.

**Required inputs:** Scope.
**Arguments received:** $ARGUMENTS

**Delegation:** product-analyst or solution-architect as relevant; orchestrator. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Compare code with docs; list drift.
2. Update docs, diagrams, ADRs.
3. Run `scripts/validate-claude-config.sh` if framework docs changed.

## Expected outputs
Updated docs/*.

## Validation
No broken links; Mermaid blocks well-formed.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.

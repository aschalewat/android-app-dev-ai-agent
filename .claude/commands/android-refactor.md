---
description: Refactor code safely
argument-hint: "<target and goal>"
---

# /android-refactor

**Purpose:** Behaviour-preserving refactor.

**Required inputs:** Target; goal; existing tests.
**Arguments received:** $ARGUMENTS

**Delegation:** solution-architect (if structural), android-developer, qa-engineer, code-reviewer. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Ensure characterization tests exist (QA adds them first).
2. Developer refactors in small steps, running tests each step.
3. Independent review for behaviour change.

## Expected outputs
Refactored code, unchanged tests passing.

## Validation
No behaviour change; tests green before and after.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.

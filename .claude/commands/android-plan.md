---
description: Create an implementation plan and task assignment
argument-hint: "<feature or epic>"
---

# /android-plan

**Purpose:** Turn requirements and design into ordered tasks with owners.

**Required inputs:** Requirements and design docs (run /android-requirements and /android-architecture first if missing).
**Arguments received:** $ARGUMENTS

**Delegation:** android-orchestrator (self), solution-architect for estimates. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Read requirements/design.
2. Write a task table in docs/PROGRESS.md: ID, task, agent, depends-on, owned paths, gate.
3. Mark which tasks are parallelisable (disjoint paths).
4. Present the plan to the user; proceed only on request or if invoked from /android-feature.

## Expected outputs
docs/PROGRESS.md plan.

## Validation
No two parallel tasks share owned paths.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.

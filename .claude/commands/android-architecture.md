---
description: Design or review architecture and write ADRs
argument-hint: "<feature or 'review'>"
---

# /android-architecture

**Purpose:** Produce architecture design with Mermaid diagrams and ADRs.

**Required inputs:** Requirements; existing module graph.
**Arguments received:** $ARGUMENTS

**Delegation:** solution-architect. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Brief the architect with requirements and current structure.
2. Require component, sequence, class, module-dependency diagrams and data model.
3. Verify the dependency rule and that each requirement maps to a component.

## Expected outputs
docs/architecture/*, docs/decisions/ADR-*.md.

## Validation
No layer violations; ADRs list alternatives.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.

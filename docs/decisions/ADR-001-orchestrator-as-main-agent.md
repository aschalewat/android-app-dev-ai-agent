# ADR-001 Orchestrator runs as the main-thread agent
- Status: accepted
- Context: Claude Code subagents cannot spawn subagents. A subagent-orchestrator could not delegate.
- Decision: `android-orchestrator` is the session's main agent (`"agent"` in settings) and allow-lists nine specialists with `Agent(...)`.
- Alternatives: (a) orchestrator as subagent called from a command - cannot delegate further; (b) agent teams / external orchestration - extra moving parts, not needed.
- Consequences: all delegation is flat (one level); briefs are files; specialists cannot call each other.

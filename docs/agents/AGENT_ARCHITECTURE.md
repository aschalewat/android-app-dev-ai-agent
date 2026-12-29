# Agent architecture

## Delegation model (important Claude Code constraint)
Claude Code **subagents cannot spawn other subagents**. Therefore `android-orchestrator` runs as the **main-thread agent** (`"agent": "android-orchestrator"` in `.claude/settings.json`, or `claude --agent android-orchestrator`), where it may use the `Agent` tool. Its `tools:` field allow-lists exactly the nine specialists with `Agent(name, ...)`. Subagents start with a fresh context, so every delegation carries a written brief.

```mermaid
flowchart TB
  O[android-orchestrator<br/>opus - main agent]
  O --> PA[product-analyst<br/>sonnet]
  O --> SA[solution-architect<br/>opus]
  O --> UX[ui-ux-designer<br/>sonnet]
  O --> AD[android-developer<br/>sonnet]
  O --> BE[backend-integration-engineer<br/>sonnet]
  O --> QA[qa-engineer<br/>sonnet]
  O --> SE[security-engineer<br/>opus]
  O --> CR[code-reviewer<br/>opus]
  O --> DO[devops-release-engineer<br/>sonnet]
```

## Roster
| Agent | Model | Writes only under | Key tools |
|---|---|---|---|
| android-orchestrator | opus | docs/PROGRESS.md, docs/handoffs, docs/reports | Agent(...), Read/Write/Edit, Bash |
| product-analyst | sonnet | docs/requirements | Read, Write, Web* |
| solution-architect | opus | docs/architecture, docs/decisions | Read, Write, Web* |
| ui-ux-designer | sonnet | docs/design | Read, Write |
| android-developer | sonnet | source modules named in brief | Read, Write, Edit, Bash |
| backend-integration-engineer | sonnet | core/network, data remote/sync, docs/api | Read, Write, Edit, Bash |
| qa-engineer | sonnet | test source sets, docs/testing, reports | Read, Write, Bash |
| security-engineer | opus | docs/security, reports | Read, Write, Bash, Web* |
| code-reviewer | opus | docs/reviews | Read, Write, Bash |
| devops-release-engineer | sonnet | build scripts, ci-cd, scripts, docs/deployment | Read, Write, Edit, Bash |

Model choices (opus for design/security/review judgement, sonnet for volume work) are defaults; change the `model:` line per agent. Tool lists are least-privilege; `Bash` is further constrained by `permissions` and hooks.

## Each agent definition contains
Name, description, responsibility, scope of authority, tools and permissions, skills, input contract, output contract, execution workflow, quality gates, restrictions, reporting format (12 numbered sections; checked by `scripts/validate-claude-config.sh`).

## Independence rules
- Author (`android-developer`, `backend-integration-engineer`) never reviews own work.
- `code-reviewer`, `qa-engineer`, `security-engineer` receive file lists and requirements, not the author's conclusions.
- The orchestrator cannot approve; approval = reviewer verdict + evidenced gates + human approval for sensitive steps.

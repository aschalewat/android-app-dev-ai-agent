# Agent collaboration

## Lifecycle
```mermaid
flowchart LR
  P1[1 Discovery<br/>product-analyst] --> P2[2 Design<br/>architect + ui-ux in parallel]
  P2 --> P3[3 Planning<br/>orchestrator]
  P3 --> P4[4 Development<br/>backend then developer]
  P4 --> P5[5 Validation<br/>qa + security in parallel]
  P5 --> P6[6 Independent review<br/>code-reviewer]
  P6 -->|Critical/High| P7[7 Remediation<br/>developer, then re-verify]
  P7 --> P5
  P6 -->|APPROVE| P8[8 Release prep<br/>devops - human approval]
  P8 --> P9[9 Final approval<br/>orchestrator report]
```

## Communication contract
```mermaid
sequenceDiagram
  participant O as Orchestrator
  participant F as Files (docs/handoffs, docs/*)
  participant S as Specialist subagent
  O->>F: write brief NN-phase-agent.md (goal, inputs, owned paths, output contract, gates)
  O->>S: Agent(subagent_type, prompt = path to brief + essentials)
  S->>F: read brief + referenced docs
  S->>F: write deliverables inside owned paths
  S-->>O: report block (STATUS, FILES, COMMANDS RUN, FINDINGS, OPEN QUESTIONS)
  O->>F: verify files, run cheap checks, update docs/PROGRESS.md
```
- Briefs and reports are the only shared context. Do not rely on a subagent having seen the conversation.
- The standard report block is defined in every agent file (section 12).

## Parallelism rules
Parallel only if owned paths and inputs are disjoint: architect ∥ ui-ux; qa ∥ security (read-mostly). Serial: backend → developer on shared modules; developer → qa/security → reviewer; remediation → re-verification.

## Preventing overwrites
Each agent has an ownership list. The orchestrator assigns disjoint module/file lists per task in `docs/PROGRESS.md`. Agents report instead of editing outside their paths. Git branch per feature; commits small and attributable.

## Conflict resolution
Conflicting recommendations (e.g. architect vs reviewer) go to the orchestrator, who records both positions and the decision as an ADR. Security findings outrank convenience; unresolved Critical/High blocks release.

## Human approval gates
Delete project data; change production secrets/config; change signing; publish release/tag production; destructive DB operations; force-push. Enforced by `permissions.ask/deny` and the PreToolUse guard; agents must stop and ask.

## Quality gate workflow
```mermaid
flowchart TD
  C[Code complete] --> G1{ktlint + detekt + lint}
  G1 -->|fail| FIX[Remediate]
  G1 -->|pass| G2{Unit + integration tests}
  G2 -->|fail| FIX
  G2 -->|pass| G3{Security review<br/>no Critical/High}
  G3 -->|fail| FIX
  G3 -->|pass| G4{Independent review<br/>APPROVE}
  G4 -->|reject| FIX
  G4 -->|approve| G5{Release build + signing check}
  G5 -->|human approval| R[Release candidate]
  FIX --> C
```
A gate counts as passed only when the command was executed and its output recorded; otherwise it is `NOT RUN` / `NOT VERIFIED`.

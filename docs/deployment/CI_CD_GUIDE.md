# CI/CD guide

Pipelines are templates under `ci-cd/` so you enable only the platform you use: copy `ci-cd/github-actions/*.yml` to `.github/workflows/` (and `dependabot.yml` to `.github/`), or `ci-cd/gitlab/.gitlab-ci.yml` to the project root. Set `PROJECT_DIR` to the Android project path. The repository's own `.github/workflows/framework-validation.yml` is active and checks this framework.

```mermaid
flowchart LR
  PR[Pull request] --> A[checkout + JDK 17 + Gradle cache]
  A --> B[dependencies resolve]
  B --> C[ktlint + detekt + lint]
  B --> D[assembleDebug + unit tests]
  A --> E[dependency review + gitleaks]
  A -.optional KVM.-> F[instrumented tests on emulator]
  C & D & E --> G{All green?}
  G -->|merge| M[main]
  M -.workflow_dispatch / protected tag.-> V[verify again]
  V --> H[[Manual approval: release environment]]
  H --> R[bundleProdRelease + assembleProdRelease<br/>signed from CI secrets]
  R --> ART[(Artifacts: AAB, APK, mapping.txt)]
  ART -.manual.-> PLAY[Google Play Console upload]
```

## Stages covered
Checkout; Java/SDK setup; dependency resolution; compile; ktlint; detekt/lint; unit tests; optional instrumented tests; dependency vulnerability check (dependency-review on PR, OSV scheduled / GitLab job); secret scan; artifact generation; release packaging; artifact publishing (as CI artifacts).

## Secrets
GitHub: `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD` as **environment** secrets on `release` (required reviewers). GitLab: masked + protected variables, protected tags. The keystore is decoded to runner temp and deleted; secrets are never echoed.

## Separation
PR workflows have `contents: read` and no secrets. Release is manual (`workflow_dispatch` / protected tag), gated by environment approval. **No Google Play upload is automated.**

## Hardening to do before production
Pin third-party actions to commit SHAs; pin Android cmdline-tools by checksum in GitLab; enable branch protection requiring PR validation + CODEOWNERS review; use OIDC/Workload Identity if you later add Play publishing.

## Status
Workflow YAML parses (checked); `framework-validation` logic was run locally step by step; the Android pipelines have **not** been executed on GitHub/GitLab.

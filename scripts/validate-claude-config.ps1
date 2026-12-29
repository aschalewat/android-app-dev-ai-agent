. "$PSScriptRoot/_common.ps1"
Set-Location $Root
$errs = 0
function E($m) { Fail $m; $script:errs++ }
function Frontmatter($f) { $t = Get-Content $f -Raw; if ($t -match '(?s)^---\r?\n(.*?)\r?\n---') { $Matches[1] } else { '' } }
foreach ($f in '.claude/settings.json', '.claude/settings.local.json.example', '.mcp.json', 'config/mcp/optional-servers.json') {
  if (-not (Test-Path $f)) { E "missing: $f"; continue }
  try { Get-Content $f -Raw | ConvertFrom-Json | Out-Null; Ok "valid JSON: $f" } catch { E "invalid JSON: $f" }
}
$agents = 'android-orchestrator product-analyst solution-architect ui-ux-designer android-developer backend-integration-engineer qa-engineer security-engineer code-reviewer devops-release-engineer' -split ' '
foreach ($a in $agents) {
  $f = ".claude/agents/$a.md"; if (-not (Test-Path $f)) { E "missing agent $f"; continue }
  $h = Frontmatter $f
  if ($h -notmatch "(?m)^name: $a\s*$") { E "$f: name must equal $a" }
  if ($h -notmatch '(?m)^description: .+') { E "$f: description missing" }
  if ($h -notmatch '(?m)^tools: .+') { E "$f: tools missing" }
  if ($h -notmatch '(?m)^model: (opus|sonnet|haiku|inherit)\s*$') { E "$f: invalid model" }
  $body = Get-Content $f -Raw
  1..12 | ForEach-Object { if ($body -notmatch "(?m)^## $_\. ") { E "$f: section $_ missing" } }
  if ($h -match '(?m)^skills: \[(.*)\]') { foreach ($s in ($Matches[1] -split ',\s*')) { if ($s -and -not (Test-Path ".claude/skills/$s/SKILL.md")) { E "$f: unknown skill $s" } } }
}
$rules = 'android-architecture kotlin-coding-standards jetpack-compose mvvm-patterns clean-architecture dependency-injection database-and-persistence api-integration error-handling security testing performance accessibility git-conventions documentation code-review release-management' -split ' '
foreach ($r in $rules) { if (-not (Test-Path ".claude/rules/$r.md")) { E "missing rule $r" } }
$cmds = 'android-init android-requirements android-plan android-architecture android-ui-design android-build android-feature android-api android-database android-test android-review android-security android-refactor android-performance android-document android-release android-audit android-status android-fix' -split ' '
foreach ($c in $cmds) { $f = ".claude/commands/$c.md"; if (-not (Test-Path $f)) { E "missing command $c"; continue }; if ((Frontmatter $f) -notmatch 'description: ') { E "$f: description" }; if ((Get-Content $f -Raw) -notmatch '\$ARGUMENTS') { E "$f: no `$ARGUMENTS" } }
$skills = Get-ChildItem .claude/skills -Directory | ForEach-Object Name
if ($skills.Count -ne 22) { E "expected 22 skills, found $($skills.Count)" }
foreach ($s in $skills) { $f = ".claude/skills/$s/SKILL.md"; if (-not (Test-Path $f)) { E "missing $f"; continue }; if ((Frontmatter $f) -notmatch "(?m)^name: $s\s*$") { E "$f: name" } }
if ((Get-ChildItem .claude/prompts -Filter *.md).Count -ne 17) { E 'expected 17 prompts' }
foreach ($h in (Select-String -Path .claude/settings.json -Pattern '\.claude/hooks/[a-z-]+\.sh' -AllMatches | ForEach-Object { $_.Matches.Value } | Sort-Object -Unique)) { if (Test-Path $h) { Ok "hook present: $h" } else { E "hook missing: $h" } }
if ($errs -eq 0) { Ok 'Claude configuration valid' } else { Fail "$errs error(s)"; exit 1 }

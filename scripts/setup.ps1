. "$PSScriptRoot/_common.ps1"
$local = Join-Path $Root '.claude/settings.local.json'
if (-not (Test-Path $local)) { Copy-Item (Join-Path $Root '.claude/settings.local.json.example') $local; Ok 'created .claude/settings.local.json (git-ignored); edit ANDROID_HOME' }
New-Item -ItemType Directory -Force (Join-Path $Root 'reports'), (Join-Path $Root '.claude/state') | Out-Null
& "$PSScriptRoot/validate-environment.ps1"; if ($LASTEXITCODE) { exit $LASTEXITCODE }
& "$PSScriptRoot/validate-claude-config.ps1"; if ($LASTEXITCODE) { exit $LASTEXITCODE }
Ok 'setup complete. Start with: claude (main agent: android-orchestrator)'

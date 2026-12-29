param([string]$Project = '')
. "$PSScriptRoot/_common.ps1"
Need java; Need-Sdk; $proj = Find-Project $Project
New-Item -ItemType Directory -Force (Join-Path $Root 'reports'), (Join-Path $Root '.claude/state') | Out-Null
$overall = 0; $res = [ordered]@{}
foreach ($g in @(@('ktlint', 'ktlintCheck'), @('detekt', 'detekt'), @('lint', 'lintDebug'))) {
  Gradle $proj @($g[1]) *> (Join-Path $Root "reports/$($g[0]).log"); $rc = $LASTEXITCODE
  if ($rc -eq 0) { Ok $g[0]; $res[$g[0]] = 'passed' } else { Fail "$($g[0]) (see reports/$($g[0]).log)"; $res[$g[0]] = 'failed'; $overall = 1 }
}
$res['generatedAt'] = (Get-Date).ToUniversalTime().ToString('o')
$json = $res | ConvertTo-Json
Set-Content (Join-Path $Root 'reports/quality-gates.json') $json
Set-Content (Join-Path $Root '.claude/state/quality-gates.json') $json
exit $overall

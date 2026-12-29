param([string]$Project = '')
. "$PSScriptRoot/_common.ps1"
$proj = Find-Project $Project
New-Item -ItemType Directory -Force (Join-Path $Root 'reports') | Out-Null
$lines = @("# Report summary ($((Get-Date).ToUniversalTime().ToString('o')))", '', '## Quality gates')
$q = Join-Path $Root 'reports/quality-gates.json'
$lines += if (Test-Path $q) { Get-Content $q -Raw } else { 'NOT RUN' }
$lines += @('', '## Unit tests')
$xml = Get-ChildItem $proj -Recurse -Filter *.xml -ErrorAction SilentlyContinue | Where-Object { $_.FullName -match 'test-results[\\/][^\\/]+[\\/]TEST-' }
if ($xml) { $t = 0; $f = 0; foreach ($x in $xml) { $d = ([xml](Get-Content $x.FullName)).testsuite; $t += [int]$d.tests; $f += [int]$d.failures }; $lines += "files: $($xml.Count), tests: $t, failures: $f" } else { $lines += 'NOT RUN (no result XML found)' }
Set-Content (Join-Path $Root 'reports/summary.md') $lines; Ok 'wrote reports/summary.md'

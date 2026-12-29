param([switch]$Yes)
. "$PSScriptRoot/_common.ps1"
if (-not $Yes) { Warn 'dry run; pass -Yes to execute' }
function Run($cmd) { Write-Host "+ $cmd"; if ($Yes) { Invoke-Expression $cmd } }
if (-not (Get-Command java -ErrorAction SilentlyContinue)) { Run 'winget install --id EclipseAdoptium.Temurin.17.JDK -e' }
if (-not (Get-Command git -ErrorAction SilentlyContinue)) { Run 'winget install --id Git.Git -e' }
if (-not (Get-Command jq -ErrorAction SilentlyContinue)) { Run 'winget install --id jqlang.jq -e' }
Write-Host 'Claude Code: see https://docs.claude.com/en/docs/claude-code/setup'
Write-Host 'Android SDK: install Android Studio or cmdline-tools, set ANDROID_HOME, accept licences yourself.'
exit 0

# HUMAN-RUN. Signing secrets must come from environment variables.
param([string]$Project = '')
. "$PSScriptRoot/_common.ps1"
Need java; Need-Sdk; $proj = Find-Project $Project
foreach ($v in 'KEYSTORE_PATH', 'KEYSTORE_PASSWORD', 'KEY_ALIAS', 'KEY_PASSWORD') { if (-not (Get-Item "env:$v" -ErrorAction SilentlyContinue)) { Fail "$v not set; refusing to build release"; exit 3 } }
if (-not (Test-Path $env:KEYSTORE_PATH)) { Fail 'KEYSTORE_PATH does not exist'; exit 3 }
if ($env:CONFIRM_RELEASE -ne 'yes') { $a = Read-Host "Build SIGNED RELEASE artifacts? (type 'release')"; if ($a -ne 'release') { Fail 'not confirmed'; exit 3 } }
Gradle $proj @('bundleRelease', 'assembleRelease') | Out-Host; if ($LASTEXITCODE -ne 0) { Fail 'release build failed'; exit 1 }
Ok 'release build finished. This script does NOT upload anything.'

param([string]$Project = '')
. "$PSScriptRoot/_common.ps1"
Need java; Need-Sdk; $proj = Find-Project $Project
Gradle $proj @('assembleDebug') | Out-Host; if ($LASTEXITCODE -ne 0) { Fail 'debug build failed'; exit 1 }
Ok 'debug build succeeded'

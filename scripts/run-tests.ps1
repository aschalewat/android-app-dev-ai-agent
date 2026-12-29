param([string]$Project = '', [switch]$Instrumented)
. "$PSScriptRoot/_common.ps1"
Need java; Need-Sdk; $proj = Find-Project $Project
$task = 'testDebugUnitTest'
if ($Instrumented) { Need adb; if (-not ((& adb devices) -match 'device$')) { Fail 'no device/emulator'; exit 2 }; $task = 'connectedDebugAndroidTest' }
$rc = Gradle $proj @($task); if ($LASTEXITCODE -ne 0) { Fail "$task failed"; exit 1 }; Ok "$task passed"

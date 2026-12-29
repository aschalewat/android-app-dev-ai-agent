. "$PSScriptRoot/_common.ps1"
$missing = $false
function Req($t, $hint) { $c = Get-Command $t -ErrorAction SilentlyContinue; if ($c) { Ok "$t found: $($c.Source)" } else { Fail "$t missing. $hint"; $script:missing = $true } }
Req git 'Install Git for Windows (also provides Git Bash, required by Claude Code on Windows).'
Req java 'Install JDK 17+ (Temurin).'
if (Get-Command claude -ErrorAction SilentlyContinue) { Ok 'claude CLI found' } else { Warn 'claude CLI not on PATH' }
if ((Get-Command jq -ErrorAction SilentlyContinue) -or (Get-Command python3 -ErrorAction SilentlyContinue) -or (Get-Command python -ErrorAction SilentlyContinue)) { Ok 'jq or python available (hooks need one in Git Bash)' } else { Fail 'install jq or python (hooks cannot parse JSON)'; $missing = $true }
if (Get-Command node -ErrorAction SilentlyContinue) { Ok 'node found' } else { Warn 'node missing (only for npx-based MCP servers)' }
$sdk = Get-SdkPath
if ($sdk) { if (Test-Path (Join-Path $sdk 'platform-tools')) { Ok "Android SDK: $sdk" } else { Warn "SDK dir $sdk lacks platform-tools" } } else { Warn 'ANDROID_HOME not set (Android builds/tests will not run)' }
if (Get-Command adb -ErrorAction SilentlyContinue) { Ok 'adb present' } else { Warn 'adb not on PATH' }
if ($missing) { exit 2 } else { Ok 'required prerequisites satisfied' }

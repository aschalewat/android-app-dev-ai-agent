# Shared helpers. Exit codes: 0 ok, 1 check failed, 2 missing prerequisite, 3 usage/refused.
$script:Root = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
function Ok($m)   { Write-Host "[ OK ] $m" -ForegroundColor Green }
function Warn($m) { Write-Host "[WARN] $m" -ForegroundColor Yellow }
function Fail($m) { Write-Host "[FAIL] $m" -ForegroundColor Red }
function Need($tool, $hint = '') { if (-not (Get-Command $tool -ErrorAction SilentlyContinue)) { Fail "required tool missing: $tool $hint"; exit 2 } }
function Get-SdkPath { if ($env:ANDROID_HOME) { $env:ANDROID_HOME } elseif ($env:ANDROID_SDK_ROOT) { $env:ANDROID_SDK_ROOT } else { $null } }
function Need-Sdk { if (-not (Get-SdkPath)) { Fail 'ANDROID_HOME/ANDROID_SDK_ROOT not set; Android Gradle tasks cannot run'; exit 2 } }
function Find-Project([string]$Path) {
  if (-not $Path) { $Path = $env:ANDROID_PROJECT_DIR }
  $wrapper = if ($IsWindows -or $env:OS -eq 'Windows_NT') { 'gradlew.bat' } else { 'gradlew' }
  if ($Path) { if (Test-Path (Join-Path $Path $wrapper)) { return (Resolve-Path $Path).Path }; Fail "no $wrapper in $Path"; exit 2 }
  $cands = @($script:Root) + @(Get-ChildItem (Join-Path $script:Root 'examples'), (Join-Path $script:Root 'templates') -Directory -ErrorAction SilentlyContinue | ForEach-Object FullName)
  foreach ($c in $cands) { if (Test-Path (Join-Path $c $wrapper)) { return $c } }
  Fail 'no Android project with a Gradle wrapper found. Pass a path or set ANDROID_PROJECT_DIR.'; exit 2
}
function Gradle([string]$Proj, [string[]]$GradleArgs) {
  Push-Location $Proj
  try { if ($IsWindows -or $env:OS -eq 'Windows_NT') { & .\gradlew.bat @GradleArgs --console=plain } else { & ./gradlew @GradleArgs --console=plain }; return $LASTEXITCODE } finally { Pop-Location }
}

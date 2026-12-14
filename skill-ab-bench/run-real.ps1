#requires -Version 7
# run-real.ps1 — 真执行效果评测样板 runner（harness 在 verify/harness_real.py）
# 用法:
#   pwsh run-real.ps1 -DryRun              # 只打印组合数
#   pwsh run-real.ps1 -Smoke               # 6 卡 × 4 臂 × 1 seed = 24 调用
#   pwsh run-real.ps1 -Pilot               # 6 卡 × 4 臂 × 3 seed = 72 调用
#   pwsh run-real.ps1 -Pilot -Arms A,D     # 只跑指定臂
param(
  [switch]$DryRun,
  [switch]$Smoke,
  [switch]$Pilot,
  [string]$Arms = '',
  [int]$Limit = 0
)
$ErrorActionPreference = 'Stop'
$dir = Split-Path -Parent $MyInvocation.MyCommand.Path
$py = Join-Path $dir 'verify\harness_real.py'
$a = @()
if ($DryRun) { $a += '--dryrun' }
if ($Smoke)  { $a += '--smoke' }
if ($Pilot)  { $a += '--pilot' }
if ($Arms)   { $a += @('--arms', $Arms) }
if ($Limit -gt 0) { $a += @('--limit', $Limit) }
python $py @a
if ($LASTEXITCODE -ne 0) { Write-Error 'harness_real failed'; exit 1 }

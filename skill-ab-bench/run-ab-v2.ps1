#requires -Version 7
# run-ab-v2.ps1 — agentic harness 四臂 runner 封装（判据/循环在 verify/harness_v2.py）
# 用法:
#   pwsh run-ab-v2.ps1 -DryRun
#   pwsh run-ab-v2.ps1 -Smoke                 # 5 skill × 1 卡 × 4 臂 × 1 seed = 20 调用
#   pwsh run-ab-v2.ps1 -Pilot                 # 5 skill × 6 卡 × 4 臂 × 3 seed
#   pwsh run-ab-v2.ps1 -Pilot -Limit 8         # 调试截断
param(
  [switch]$DryRun,
  [switch]$Smoke,
  [switch]$Pilot,
  [int]$Limit = 0
)
$ErrorActionPreference = 'Stop'
$dir = Split-Path -Parent $MyInvocation.MyCommand.Path
$py = Join-Path $dir 'verify\harness_v2.py'
$a = @()
if ($DryRun) { $a += '--dryrun' }
if ($Smoke)  { $a += '--smoke' }
if ($Pilot)  { $a += '--pilot' }
if ($Limit -gt 0) { $a += @('--limit', $Limit) }
python $py @a
if ($LASTEXITCODE -ne 0) { Write-Error 'harness_v2 failed'; exit 1 }

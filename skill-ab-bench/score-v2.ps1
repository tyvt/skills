# score-v2.ps1 — 四臂成功率聚合封装（判据逻辑在 verify/score_v2.py，经 verify.py 单一来源）
# 用法:
#   pwsh score-v2.ps1 -Golden                      # golden 回归自检
#   pwsh score-v2.ps1 -Results results\ab-v2.json -Out results\ab-v2-score.json
param(
  [switch]$Golden,
  [string]$Cards = 'cards-v2.json',
  [string]$Results = 'results\ab-v2.json',
  [string]$Out = 'results\ab-v2-score.json'
)
$ErrorActionPreference = 'Stop'
$dir = Split-Path -Parent $MyInvocation.MyCommand.Path
$py = Join-Path $dir 'verify\score_v2.py'
$cardsPath = if ([IO.Path]::IsPathRooted($Cards)) { $Cards } else { Join-Path $dir $Cards }
$scorer = 'python'

if ($Golden) {
  & $scorer $py --golden
  if ($LASTEXITCODE -ne 0) { Write-Error 'GOLDEN REGRESSION FAILED'; exit 1 }
  exit 0
}

$resPath = if ([IO.Path]::IsPathRooted($Results)) { $Results } else { Join-Path $dir $Results }
$outPath = if ([IO.Path]::IsPathRooted($Out)) { $Out } else { Join-Path $dir $Out }
if (-not (Test-Path $resPath)) { Write-Error "results not found: $resPath"; exit 2 }
$outDir = Split-Path -Parent $outPath
if (-not (Test-Path $outDir)) { New-Item -ItemType Directory -Path $outDir -Force | Out-Null }
& $scorer $py $resPath $cardsPath $outPath
if ($LASTEXITCODE -ne 0) { Write-Error 'score_v2 failed'; exit 1 }
Get-Content $outPath -Encoding UTF8

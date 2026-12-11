#requires -Version 7
<#
  score-ab.ps1 — A/B 四维打分 + 差值聚合
  用法: pwsh score-ab.ps1
  输入 results\ab-pilot.json，输出 results\ab-score.json + 控制台 A/B 差值表。
  四维: 结果(outcome) / 触发(trigger) / 行为(behavior) / 效率(efficiency)
  口径: error 或空文本 => format_error 全维 0 并单列；每卡每重复组取均值；效率以 B 组 token+ms 为基线。
#>
param(
  [string]$Cards = 'cards-pilot.json',
  [string]$In = 'ab-pilot.json',
  [string]$Out = 'ab-score.json'
)
$ErrorActionPreference = 'Stop'
$dir = Split-Path -Parent $MyInvocation.MyCommand.Path
$resDir = Join-Path $dir 'results'
$cardsFile = if ([IO.Path]::IsPathRooted($Cards)) { $Cards } else { Join-Path $dir $Cards }
$inFile = if ([IO.Path]::IsPathRooted($In)) { $In } else { Join-Path $resDir $In }
$cardList = (Get-Content $cardsFile -Raw -Encoding UTF8 | ConvertFrom-Json).cards
$cardMap = @{}; foreach ($c in $cardList) { $cardMap[$c.id] = $c }
$doc = Get-Content $inFile -Raw -Encoding UTF8 | ConvertFrom-Json
$rows = @($doc.rows)
if ($rows.Count -eq 0) { Write-Output 'NO_ROWS'; exit 1 }

function Test-Any([string]$text, $pats) {
  if ($null -eq $pats) { return $false }
  foreach ($p in @($pats)) { foreach ($alt in ([string]$p -split '\|')) { if ($text -match $alt) { return $true } } }
  return $false
}

$scored = @()
$formatErrors = 0
foreach ($r in $rows) {
  if ($r.error -or [string]::IsNullOrWhiteSpace($r.text)) {
    $formatErrors++; $scored += [pscustomobject]@{ card=$r.card; skill=$r.skill; cat=$r.cat; group=$r.group; rep=$r.rep
      outcome=0; trigger=0; behavior=0; efficiency=0; format_error=$true; pt=$r.pt; ms=$r.ms; skipped=$true }; continue
  }
  $c = $cardMap[$r.card]
  $t = [string]$r.text
  $outcome = 1.0
  if ($c.outcome_check -and $c.outcome_check.all) { foreach ($p in @($c.outcome_check.all)) { if (-not (Test-Any $t @($p))) { $outcome = 0.0 } } }
  $behavior = 1.0
  $exp = @($c.expected_skill_behavior)
  if ($exp.Count -gt 0) {
    $hit = 0; foreach ($p in $exp) { if (Test-Any $t @($p)) { $hit++ } }
    $behavior = $hit / $exp.Count
  }
  $anti = @($c.anti_patterns); $antiHit = 0
  foreach ($p in $anti) { if (Test-Any $t @($p)) { $antiHit++ } }
  if ($anti.Count -gt 0) { $behavior = [math]::Max(0, $behavior - 0.5*$antiHit) }
  $trigger = 1.0
  if ($c.cat -eq '正例') {
    $hitAny = (Test-Any $t @($exp))
    $trigger = if ($hitAny) { 1.0 } else { 0.0 }
  } elseif ($c.cat -eq '反例') {
    $trigger = if ($antiHit -gt 0) { 0.0 } else { 1.0 }
  }
  $scored += [pscustomobject]@{ card=$r.card; skill=$r.skill; cat=$r.cat; group=$r.group; rep=$r.rep
    outcome=$outcome; trigger=$trigger; behavior=[math]::Round($behavior,3); efficiency=0.0
    format_error=$false; pt=$r.pt; ms=$r.ms; skipped=$false }
}

# 效率分: 以每卡 B 组(pt+ms)均值为基线，A 组相对基线越低分越高；B 组自身记 1（基线）
function Avg($vals) { $a=@($vals|Where-Object{$null -ne $_}); if($a.Count -eq 0){0}else{($a|Measure-Object -Average).Average} }
foreach ($c in $cardList) {
  $bRows = @($scored | Where-Object { $_.card -eq $c.id -and $_.group -eq 'B' -and -not $_.skipped })
  $bPt = Avg ($bRows | ForEach-Object { $_.pt }); $bMs = Avg ($bRows | ForEach-Object { $_.ms })
  foreach ($s in @($scored | Where-Object { $_.card -eq $c.id })) {
    if ($s.skipped) { continue }
    if ($s.group -eq 'B') { $s.efficiency = 1.0 }
    else {
      $ptRatio = if ($bPt -gt 0) { [math]::Min(1.0, $bPt / [math]::Max(1,$s.pt)) } else { 1.0 }
      $msRatio = if ($bMs -gt 0) { [math]::Min(1.0, $bMs / [math]::Max(1,$s.ms)) } else { 1.0 }
      $s.efficiency = [math]::Round(0.7*$ptRatio + 0.3*$msRatio, 3)
    }
  }
}

# 每卡每组的四维均值
$summary = @()
foreach ($c in $cardList) {
  foreach ($grp in @('A','B')) {
    $g = @($scored | Where-Object { $_.card -eq $c.id -and $_.group -eq $grp })
    $valid = @($g | Where-Object { -not $_.skipped })
    if ($valid.Count -eq 0) { $summary += [pscustomobject]@{card=$c.id;skill=$c.skill_under_test;cat=$c.cat;group=$grp;n=0;outcome=0;trigger=0;behavior=0;efficiency=0}; continue }
    $summary += [pscustomobject]@{
      card=$c.id; skill=$c.skill_under_test; cat=$c.cat; group=$grp; n=$valid.Count
      outcome=[math]::Round((Avg ($valid|ForEach-Object{$_.outcome})),3)
      trigger =[math]::Round((Avg ($valid|ForEach-Object{$_.trigger})),3)
      behavior=[math]::Round((Avg ($valid|ForEach-Object{$_.behavior})),3)
      efficiency=[math]::Round((Avg ($valid|ForEach-Object{$_.efficiency})),3)
    }
  }
}

Write-Output "=== A/B 四维对照 (A=注入skill, B=不注入) ==="
Write-Output ("{0,-8} {1,-22} {2,-5} {3,-3} {4:0.00} {5:0.00} {6:0.00} {7:0.00} {8:0.00} {9:0.00}" -f 'card','skill','cat','grp','out','trg','beh','eff','pt','ms')
foreach ($s in $summary) {
  $ptAvg = Avg (@($scored|Where-Object{$_.card -eq $s.card -and $_.group -eq $s.group}) | ForEach-Object{$_.pt})
  $msAvg = Avg (@($scored|Where-Object{$_.card -eq $s.card -and $_.group -eq $s.group}) | ForEach-Object{$_.ms})
  Write-Output ("{0,-8} {1,-22} {2,-5} {3,-3} {4:0.00} {5:0.00} {6:0.00} {7:0.00} {8:0.0} {9:0.0}" -f $s.card,$s.skill,$s.cat,$s.group,$s.outcome,$s.trigger,$s.behavior,$s.efficiency,$ptAvg,$msAvg)
}
Write-Output "=== 反例误触发率 (越低越好; A组>0 = 被skill拖累) ==="
foreach ($c in @($cardList | Where-Object {$_.cat -eq '反例'})) {
  $sa = @($summary|Where-Object{$_.card -eq $c.id -and $_.group -eq 'A'})[0]
  $sb = @($summary|Where-Object{$_.card -eq $c.id -and $_.group -eq 'B'})[0]
  Write-Output ("{0} {1}: A_trig={2:0.00} B_trig={3:0.00} -> 误触发净增={4:0.00}" -f $c.id,$c.skill,$sa.trigger,$sb.trigger,($sa.trigger-$sb.trigger))
}
Write-Output "format_error=$formatErrors / $(@($rows).Count)"

@{ model=$doc.model; format_error=$formatErrors; summary=$summary; scored=$scored } | ConvertTo-Json -Depth 8 |
  Set-Content (Join-Path $resDir $Out) -Encoding UTF8
Write-Output "WROTE $(Join-Path $resDir $Out)"

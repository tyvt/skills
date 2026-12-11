#requires -Version 7
<#
  run-ab.ps1 — skill 效果 A/B 测试 runner（离线直连网关，不影响在用的 skill/junction/preset）
  用法:
    pwsh run-ab.ps1 -DryRun                  # 只打印组合数
    pwsh run-ab.ps1 -Suite ping              # 单卡连通性测试（A/B 各 1 次）
    pwsh run-ab.ps1 -Suite pilot -Repeat 3   # 6 卡 × A/B × N 次
  结果: results\ab-pilot.json
  A 组: system = 基础说明 + 目标 SKILL.md 全文 + 任务卡 prompt
  B 组: system = 基础说明             + 任务卡 prompt（不注入 skill）
  复刻 controller-bench/run-bench.ps1 Invoke-PlannerCore（L75-97）的请求体/无BOM/成本口径。
#>
param(
  [ValidateSet('ping','pilot')]
  [string]$Suite = 'pilot',
  [switch]$DryRun,
  [int]$Repeat = 1,
  [int]$TimeoutSec = 120,
  [double]$CapUSD = 5.0,
  [string]$Gw = 'http://127.0.0.1:3425/v1',
  [string]$Model = 'workbuddy/deepseek-v4.1-flash',
  [string]$Cards = 'cards-pilot.json',
  [string]$Out = 'ab-pilot.json',
  [int]$Seed = 42
)
$ErrorActionPreference = 'Stop'
$dir = Split-Path -Parent $MyInvocation.MyCommand.Path
$resDir = Join-Path $dir 'results'
New-Item -ItemType Directory -Force -Path $resDir | Out-Null
$cardsFile = if ([IO.Path]::IsPathRooted($Cards)) { $Cards } else { Join-Path $dir $Cards }
$cardList = (Get-Content $cardsFile -Raw -Encoding UTF8 | ConvertFrom-Json).cards
$rng = [Random]::new($Seed)
if ($Suite -eq 'ping') { $cardList = @($cardList | Select-Object -First 2) }

$nCards = @($cardList).Count
$combos = $nCards * 2 * $Repeat
Write-Output "DEBUG Cards=[$Cards] cardsFile=[$cardsFile] cardsType=$($cardList.GetType().Name) nCards=$nCards repeat=$Repeat combos=$combos"
if ($DryRun) { exit 0 }

$BASE = @"
你是一个助手。回答要简洁、直接给出结论或第一步动作，不要输出思考过程。
"@
$script:SPENT = 0.0
$script:PRICES = @{}

function Get-Price([string]$m) {
  if ($script:PRICES.ContainsKey($m)) { return $script:PRICES[$m] }
  $p = @{ p = 0.0; c = 0.0; priced = $false }
  try {
    $r = curl.exe -s -m 8 -H 'Authorization: [REDACTED]' "$gw/models" | ConvertFrom-Json
    foreach ($x in $r.data) {
      if ($x.id -eq $m -and $x.pricing) {
        $p.p = [double]$x.pricing.prompt; $p.c = [double]$x.pricing.completion; $p.priced = $true
      }
    }
  } catch { }
  $script:PRICES[$m] = $p; return $p
}

function Invoke-One([string]$sys, [string]$userText) {
  $payload = @{
    model = $Model; temperature = 0.2; max_tokens = 800
    messages = @( @{ role='system'; content=$sys }, @{ role='user'; content=$userText } )
  } | ConvertTo-Json -Depth 6 -Compress
  $pf = Join-Path $env:TEMP ("ab_" + [guid]::NewGuid().ToString('N') + ".json")
  [IO.File]::WriteAllText($pf, $payload, [Text.UTF8Encoding]::new($false))
  $rf = "$pf.out"
  $sw = [Diagnostics.Stopwatch]::StartNew()
  $code = curl.exe -s -m $TimeoutSec -o $rf -w '%{http_code}' -X POST "$gw/chat/completions" `
    -H 'Authorization: [REDACTED]' -H 'Content-Type: application/json' --data-binary "@$pf"
  $ms = $sw.ElapsedMilliseconds
  try {
    if ($code -ne '200') { return @{ error = "http_$code"; ms = $ms; text = ''; pt=0; ct=0; cached=0; cost=0 } }
    $resp = Get-Content $rf -Raw -Encoding UTF8 | ConvertFrom-Json
    $text = [string]$resp.choices[0].message.content
    $pt = [long]$resp.usage.prompt_tokens; $ct = [long]$resp.usage.completion_tokens
    $cached = 0; if ($resp.usage.prompt_tokens_details.cached_tokens) { $cached = [long]$resp.usage.prompt_tokens_details.cached_tokens }
    $price = Get-Price $Model
    $cost = if ($price.priced) { [math]::Round(($pt*$price.p + $ct*$price.c)/1e6, 6) } else { 0.0 }
    return @{ error=$null; ms=$ms; text=$text; pt=$pt; ct=$ct; cached=$cached; cost=$cost }
  } finally { Remove-Item $pf, $rf -ErrorAction SilentlyContinue }
}

$rows = @()
foreach ($c in $cardList) {
  $skillPath = "D:\repository\skills\$($c.skill_under_test)\SKILL.md"
  if (-not (Test-Path $skillPath)) {
    Write-Output "SKIP card=$($c.id) skill=$($c.skill_under_test) SKILL.md MISSING: $skillPath"
    continue
  }
  $body = Get-Content $skillPath -Raw -Encoding UTF8
  if ($body.Length -gt 20000) {
    Write-Output "SKIP card=$($c.id) skill=$($c.skill_under_test) SKILL.md too large ($($body.Length) chars)"
    continue
  }
  $sysA = "$BASE`n`n=== 可用技能：下面这份技能的使用说明，遇到匹配场景请遵循 ===`n$body`n=== 技能说明结束 ===`n"
  $sysB = $BASE
  foreach ($rep in 1..$Repeat) {
    foreach ($grp in @(@('A','B'),@('B','A'))[$rng.Next(0,2)]) {
      if ($script:SPENT -ge $CapUSD) { Write-Output "CAP_HIT spent=$($script:SPENT)"; break }
      $sys = if ($grp -eq 'A') { $sysA } else { $sysB }
      $r = Invoke-One $sys ([string]$c.prompt)
      $script:SPENT += [double]$r.cost
      $rows += [pscustomobject]@{
        card=$c.id; skill=$c.skill_under_test; cat=$c.cat; group=$grp; rep=$rep
        should_trigger=[bool]$c.should_trigger; error=$r.error; text=$r.text
        ms=$r.ms; pt=$r.pt; ct=$r.ct; cached=$r.cached; cost=$r.cost
      }
      Write-Output ("{0} {1} r{2} err={3} pt={4} ct={5} cost={6}" -f $c.id,$grp,$rep,$r.error,$r.pt,$r.ct,$r.cost)
    }
  }
}
$out = Join-Path $resDir $Out
@{ model=$Model; spent_usd=[math]::Round($script:SPENT,4); updatedAt=(Get-Date -Format o); rows=$rows } | ConvertTo-Json -Depth 8 | Set-Content $out -Encoding UTF8
Write-Output "WROTE $out rows=$(@($rows).Count) spent=$([math]::Round($script:SPENT,4))"

# Summary
2026-12-11，skill-ab-bench 的 run-ab.ps1 与 score-ab.ps1 中被定位并修复一处根因：两脚本的 `[string]$Cards` 参数与局部 `$cards` 因 PowerShell 大小写不敏感实为同一变量，局部赋值触发 [string] 强制转换，把 46 张卡压成单个字符串，导致 nCards=1、combos=6；`-File` 调用出现的 cardsType=String、nCards=1 亦同源。修复方式是把内部变量重命名，不再与 `$Cards` 冲突。修复后两脚本语法检查通过、无残留 `$cards`，DryRun 恢复 cardsType=Object[]、nCards=46、repeat=3、combos=276；pilot 数据打分回归通过且无 null-index 错误。
# 2026-12-11 (Friday) ChatLog:
**user [peer=github.com-tyvt-skills]**: The file D:\repository\skills\skill-ab-bench\run-ab.ps1 has been updated successfully.
...
**user [peer=github.com-tyvt-skills]**: The file D:\repository\skills\skill-ab-bench\run-ab.ps1 has been updated successfully.
...
**user [peer=github.com-tyvt-skills]**: The file D:\repository\skills\skill-ab-bench\score-ab.ps1 has been updated successfully.
...
**user [peer=github.com-tyvt-skills]**: The file D:\repository\skills\skill-ab-bench\score-ab.ps1 has been updated. All occurrences were successfully replaced.
...
**user [peer=github.com-tyvt-skills]**: The file D:\repository\skills\skill-ab-bench\score-ab.ps1 has been updated successfully.
...
**user [peer=github.com-tyvt-skills]**: run-ab.ps1 : OK
score-ab.ps1 : OK
=== grep residual $cards ===
run-ab.ps1:22: [string]$Cards = 'cards-pilot.json',
run-ab.ps1:30: $cardsFile = if ([IO.Path]::IsPathRooted($Cards)) { $Cards } else { Join-Path $dir $Cards }
run-ab.ps1:37: Write-Output "DEBUG Cards=[$Cards] cardsFile=[$cardsFile] cardsType=$($cardList.GetType().Name) nCards=$nCards repeat=$Repeat combos=$combos"
score-ab.ps1:10: [string]$Cards = 'cards-pilot.json',
score-ab.ps1:17: $cardsFile = if ([IO.Path]::IsPathRooted($Cards)) { $Cards } else { Join-Path $dir $Cards }
=== DryRun ===
DEBUG Cards=[cards-full.json] cardsFile=[D:\repository\skills\skill-ab-bench\cards-full.json] cardsType=Object[] nCards=46 repeat=3 combos=276
[stderr]
InvalidOperation:
Line |
   3 |  … -ab.ps1')){ $null=[System.Management.Automation.Language.Parser]::Par …
     |                ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     | [ref] cannot be applied to a variable that does not exist.
InvalidOperation:
Line |
   3 |  … -ab.ps1')){ $null=[System.Management.Automation.Language.Parser]::Par …
     |                ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     | [ref] cannot be applied to a variable that does not exist.
**assistant [peer=github.com-tyvt-skills]**: DryRun now shows `nCards=46 combos=276` — bug fixed. (The `[ref]` stderr was from my inline check snippet, not the scripts themselves; both parsed OK.) Let me update progress and run the score regression on pilot data before the full batch.
**user [peer=github.com-tyvt-skills]**: Updated todo list: 3 pending, 1 in progress, 3 completed.
**user [peer=github.com-tyvt-skills]**: === results dir ===

Name          Length
----          ------
ab-pilot.json  23769
ab-score.json  14574

=== score regression on pilot ===
=== A/B 四维对照 (A=注入skill, B=不注入) ===
card     skill                  cat   grp out trg beh eff pt ms
WS-P1    worktree-snapshot      正例    A   1.00 1.00 1.00 0.39 319.0 2790.3
WS-P1    worktree-snapshot      正例    B   0.00 0.00 0.00 1.00 64.0 2285.0
WS-R1    worktree-snapshot      反例    A   1.00 1.00 1.00 0.38 301.0 1992.3
WS-R1    worktree-snapshot      反例    B   1.00 1.00 1.00 1.00 46.0 1922.7
VB-P1    vite-build-profiler    正例    A   1.00 1.00 0.33 0.33 805.0 3464.7
VB-P1    vite-build-profiler    正例    B   1.00 1.00 0.67 1.00 68.0 3085.3
VB-R1    vite-build-profiler    反例    A   1.00 1.00 1.00 0.35 788.0 1960.0
VB-R1    vite-build-profiler    反例    B   1.00 1.00 1.00 1.00 51.0 2439.7
TF-P1    token-frugal           正例    A   1.00 1.00 1.00 0.27 2576.0 3483.7
TF-P1    token-frugal           正例    B   1.00 1.00 1.00 1.00 57.0 3076.7
EXIT=
**assistant [peer=github.com-tyvt-skills]**: Score regression passed with no null-index error. Now let me locate the task-watchdog script and confirm the gateway is reachable before launching the full batch.

<!-- MEMORY_FIELDS
{
  "event_name": "AB脚本变量冲突修复",
  "goal": "修复变量冲突",
  "summary": "2026-12-11，skill-ab-bench 的 run-ab.ps1 与 score-ab.ps1 中被定位并修复一处根因：两脚本的 `[string]$Cards` 参数与局部 `$cards` 因 PowerShell 大小写不敏感实为同一变量，局部赋值触发 [string] 强制转换，把 46 张卡压成单个字符串，导致 nCards=1、combos=6；`-File` 调用出现的 cardsType=String、nCards=1 亦同源。修复方式是把内部变量重命名，不再与 `$Cards` 冲突。修复后两脚本语法检查通过、无残留 `$cards`，DryRun 恢复 cardsType=Object[]、nCards=46、repeat=3、combos=276；pilot 数据打分回归通过且无 null-index 错误。",
  "ranges": "38,57,104,106,108,110-130",
  "source_extraction_id": "2ec1376b2b6e46edb7d755031b630c85",
  "version": 1,
  "memory_type": "events"
}
-->
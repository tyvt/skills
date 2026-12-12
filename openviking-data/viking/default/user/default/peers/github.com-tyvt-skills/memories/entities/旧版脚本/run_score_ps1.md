# run-ab.ps1 与 score-ab.ps1（旧版 PowerShell 脚本）
run-ab.ps1 和 score-ab.ps1 是 skill-ab-bench 旧版 runner/score 脚本，曾因 PowerShell 变量名大小写不敏感产生卡片参数覆盖问题。

## 已修复问题
- PowerShell 变量名大小写不敏感使 [string]$Cards 与 $cards 实为同一变量，覆盖参数把 46 卡压成单字符串，导致 DryRun cards=1/combos=6。
- 修复采用重命名变量；DryRun 恢复 cardsType=Object[]/nCards=46/repeat=3/combos=276，pilot 打分回归无 null-index 错。

## 角色
- run-ab.ps1 负责 runner，score-ab.ps1 负责旧版打分。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "旧版脚本",
  "name": "run_score_ps1",
  "source_extraction_id": "4b8672054dd644a2acd7a5b7d8224665",
  "version": 1,
  "memory_type": "entities"
}
-->
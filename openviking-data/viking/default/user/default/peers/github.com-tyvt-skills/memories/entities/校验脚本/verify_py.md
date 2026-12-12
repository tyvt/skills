# verify.py（v2 判据校验脚本）
verify.py 保存 skill-ab-bench v2 判据的修复与回归记录。

## 已修复问题
- 2026-12-11 修复 json_type 判据冲突：原把判别键 type 当期望值，导致 CR-P1/CR-P2 必失败；改用独立 want 键并更新文档与两卡后 selftest 14/14。
- PowerShell 变量名大小写不敏感使 run-ab.ps1/score-ab.ps1 的 [string]$Cards 与 $cards 实为同一变量，覆盖参数把 46 卡压成单字符串，导致 DryRun cards=1/combos=6；重命名修复后 DryRun 恢复 cardsType=Object[]/nCards=46/repeat=3/combos=276，pilot 打分回归无 null-index 错。

## 回归状态
- 2026-12-12 基线 selftest 14/14；golden 回归扩展前 16/16、扩展后 20/20。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "校验脚本",
  "name": "verify_py",
  "source_extraction_id": "4b8672054dd644a2acd7a5b7d8224665",
  "version": 1,
  "memory_type": "entities"
}
-->
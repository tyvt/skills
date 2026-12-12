# skill-ab-bench 代码仓库
skill-ab-bench 是 D:\repository\skills\skill-ab-bench\ 下承载 skill A/B 评测脚本、卡集与阶段报告的工作区。

## Artifacts
- 现有脚本/产物：run-ab.ps1(31/60-82)、score-ab.ps1(19-20/31-61)、cards-full.json、REPORT-full.md、results/ab-full.json。
- 2026-12-11 阶段报告为 REPORT-v2.md；cards-v2.json、arms-v2.json、verify/golden.json、verify/score_v2.py、score-v2.ps1、verify/harness_v2.py、run-ab-v2.ps1、verify/rubric_score.py 在该轮报告中被记录为已建或已验证。
- 旧 REPORT-full/ab-full（276 调用、format_error=0）判据失真，仅作措辞影响基线。

## Root Causes
- run-ab.ps1:60-82 纯文本无工具执行、cards-full.json outcome_check 单通用词、原仓库无 agentic runner；不重跑旧 276 全量。
- $Cards/$cards 大小写撞名 bug 已在 run-ab.ps1:31 / score-ab.ps1:19 修为 $cardList，勿回退。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "代码仓库",
  "name": "skill_ab_bench",
  "source_extraction_id": "d539205636ba4c42805dc4e0ab6754f7",
  "version": 1,
  "memory_type": "entities"
}
-->
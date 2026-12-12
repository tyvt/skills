# rubric_score.py（主观补分脚本）
rubric_score.py 读取 ab-v2.json 的 A 臂 answer/trace，为 skill A/B 实验提供主观交叉信号。

## 运行流程
- rubric_score.py 须先有 ab-v2-score.json，顺序为 score → rubric。
- 经 http://127.0.0.1:3425/v1 用 cursor/grok-4.7 对 90 行逐行打 1-5 分和一句理由，每次 timeout=90，结果写 results\rubric-v2.json。
- 输出行含 card/arm/seed/score/reason/verify_rate_pilot（字段名以代码为准，非 handoff 所说 verify_pass），不替代 verify 成败判据；verify_rate_pilot 为该 skill A 臂在 pilot 中的 verify 通过率，仅参考值、非逐行判据。

## 运行限制
- 网关对 cursor/grok-4.7 快速连发会拒连（WinError 10061），rubric 需增量断点补分 + 自适应冷却（8–120s），8 分钟窗口内推进缓慢属硬限制。
- rubric_score.py 的 PROMPT 中 JSON 示例曾因未转义花括号使 PROMPT.format() 抛 KeyError: '"score"'，已修复。

<!-- MEMORY_FIELDS
{
  "category": "评分脚本",
  "name": "rubric_score_py",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_id": "4f1c1affe06447d594845e8fb840a8a0",
  "version": 2,
  "memory_type": "entities"
}
-->
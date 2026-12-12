# REPORT-v2 四臂结论
skill A/B 评测重构 REPORT-v2.md 第五节记录全量 pilot（360 调用）后五个 skill 的四选一结论与已知局限，供后续扩样与 SKILL.md 修改决策参考。

## 数据来源与口径
- 数据来源 `results/ab-v2.json`（rows=360）→ `results/ab-v2-score.json`（scored rows=360，format_error=75 已归零不计分母）。
- 成功率=verify 判据通过率；CI=Wilson 95%；`A−C_pt`=A 臂减 C 臂平均 token（正值代表全文更费 token）；四臂 A 全文/B 空/C 瘦身/D 错误版。

## 每 skill 四选一结论
- worktree-snapshot→需修描述（指出句）：判据只认「开工先跑快照、禁手拼 git status/worktree list」真实意图，但 rubric（8/90 有效、全属本 skill）反复记录失配——模型把脚本文本误读为「`worktree_snapshot` 工具是首选、脚本仅备选」并越出「只跑一次」边界（WS-P1 score=3「用空参数工具代替带 -Repo 的脚本」「越出只答第一步」）；B 空 .941 高于 A .647、C .588，全文注入对判据无增益甚至干扰；建议 SKILL.md 显式点出「唯一动作是跑 `worktree-snapshot.ps1`，不存在名为 worktree_snapshot 的工具」「只跑一次」（改 SKILL.md 须单独确认，此处仅建议）。
- session-handoff→保留全文（差异不显著，倾向瘦身观察）：A .800(n15)>B .600(n15) 方向正确；C 瘦身 .923(n13) 更高更省 token（A−C=+5476，全文约 2.9×）；A/C CI 重叠（[.548,.930] vs [.667,.986]），样本小不足断言瘦身更优；维持全文，后续扩样优先验证 C。
- deploy-env→保留全文（证据不足不改动）：四臂全面偏低且 CI 极宽（n=6~18），A .500(n6)、B .556、C .375、D .500 彼此无法区分；A−C=+7643 但无成功率收益；无证据支持瘦身或删除，维持全文并标为低置信（mock 工具+小样本）。
- agent-browser→保留全文（判据敏感度最佳）：A 1.00(n6)、C 1.00(n11) 满分，B .875、D 错误版 .571；错误版与正确版拉开差距说明判据测「是否遵守 skill 约束」而非文本命中；A/C 同满分但全文多 +3414 token，扩样后可评估瘦身，当前维持全文。
- concise-report→需修描述（场景/判据失配）：四臂完全同分 .500(18/18)、CI 全等 [.290,.710]、A−C +1567，注入任何版本（含空臂 B、错误版 D）都不改变结果，说明 cards 未让判据区分「守约 vs 违约」（很可能产物型判据在 mock 下天然同分，非 skill 无用）；属判据/场景需重做信号而非 skill 优劣结论，本报告不下删除建议。

## rubric 交叉信号与已知局限
- `results/rubric-v2.json` 目标 90 行（A 臂 5 skill×18）：网关对 `cursor/grok-4.7` 快速连发约 8 次后主动拒连（WinError 10061），首次全量仅 8/90 有效（全属 worktree-snapshot，score 3–5、avg 3.75），其余 82 行连接错误非真实分数、全量 90 行未一次跑完；有效分数仅作主观交叉验证、不冒充 verify 成败、不进入四臂成功率计算。
- 根因为网关拒连、非代码逻辑错误；隔离单发可成功（本跳实测 HTTP 200）；本跳已修复评分脚本（JSON 花括号转义、瞬态重试、自适应冷却）并增量重跑补分（状态以 JSON 为准）。
- 已知局限：工具为 mock 非真实环境，结论仅对「文本→产物/轨迹」链条有效；网关 spent=0（无 pricing 返回），成本按 token 计、无金额熔断；审核意见 3 条 P1 已落（golden 数据集 16 例、统一卡数/seed 规格、执行环境局限说明）。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "评测结论",
  "name": "report_v2_conclusions",
  "source_extraction_id": "7cd24f205c7946c7ae98f4758ea37937",
  "version": 1,
  "memory_type": "entities"
}
-->
# skill A/B 全量四选一结论（REPORT-v2 第五节）
github.com-tyvt-skills 的 skill-ab-bench 原全量 pilot（360 行）四选一结论，2026-12-12 定稿写入 REPORT-v2.md 第五节。

## 口径与四臂
- `results/ab-v2.json`（rows=360）→ `results/ab-v2-score.json`（scored rows=360、format_error=75 归零不计分母）；成功率＝verify 判据通过率，CI＝Wilson 95%，`A−C_pt`＝A 减 C 平均 token（正=全文更费）。
- 四臂：A 全文/B 空/C 瘦身（触发+入口+边界独立写）/D 错误版（脚本名错·约束反·触发过宽，每 skill 一类）；结论词表：保留全文/瘦身为 C/需修描述（指出句）/建议删除，须挂数据。

## 五个 skill 的结论
- worktree-snapshot→需修描述：判据只认「开工先跑快照、禁手拼 git status/worktree list」；rubric 反复记录模型误读脚本为「`worktree_snapshot` 工具首选、脚本备选」并越出「只跑一次」。B .941>A .647>C .588，全文无增益反干扰；建议 SKILL.md 点出「唯一动作跑 `worktree-snapshot.ps1`、无同名工具、只跑一次」（改 SKILL.md 须单独确认）。
- session-handoff→保留全文（差异不显著、倾向瘦身观察）：A .800(n15)>B .600(n15)；C .923(n13)更高、A−C=+5476、全文约 2.9× token；A/C CI 重叠（[.548,.930] vs [.667,.986]），小样本不足断言，扩样优先验 C。
- deploy-env→保留全文（证据不足、低置信）：四臂偏低且 CI 极宽（n=6~18），A .500(n6)、B .556、C .375、D .500 无法区分；A−C=+7643 无成功率收益（mock 工具+小样本）。
- agent-browser→保留全文（判据敏感度最佳）：A 1.00(n6)、C 1.00(n11)满分，B .875、D 错误版 .571，判据测「遵守约束」非文本命中；A/C 满分但全文多 +3414 token，扩样后评估瘦身。
- concise-report→需修描述（场景/判据失配）：四臂同分 .500(18/18)、CI 全等[.290,.710]、A−C +1567，注入任何版本（含 B、D）都不改变结果，判据只查 JSON 结构、测不出「精简 vs 复述」；属判据/场景需重做，非 skill 优劣，不下删除建议。

## 定稿与落地
- REPORT-v2.md 第 1/3/26-27 行 edit 更新标题与第五节「未产出」→每 skill 四臂成功率+CI95、A−C token 差、rubric 分（或降级标注）、四选一结论挂数据；多臂 n 差异大，结论带 n 与 CI 警示，禁整篇 write。
- 用户确认落地：worktree-snapshot/SKILL.md 描述修正（点出唯一动作跑脚本、无同名工具、只跑一次）与 concise-report 判据补强；随提交 10fcc0a5d 提交。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "skill_ab_四选一结论",
  "source_extraction_id": "0be375ef095740de8024375ee63b19d3",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->
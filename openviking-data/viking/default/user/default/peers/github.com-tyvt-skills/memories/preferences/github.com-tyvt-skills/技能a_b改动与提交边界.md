- 提交仅本地 commit 不推送；完成判定为产出 5 skill pilot 的 REPORT-v2（四臂成功率+CI+每 skill 四选一结论挂数据）并仅提交完成，或用户明示叫停。
- 不改在用 23 个 SKILL.md/junction/preset；迭代阶段「需修描述」改 SKILL.md 须单独确认后才动；不重启 DSH。
- 现行 P0/AGENTS.md 交接规则优先：禁写 maxHops、只看第 4 节是否清空与第 9 节目标是否达成；旧「上限 10 / hop≥10 终止」口径已作废。
- 若触顶且未完成项非空，写 HANDOFF-CHAIN-skill-ab-redesign-hop<当前跳>-<时间>.md 并 schedule_create 下一跳：DTSTART 当前本地 +10~20 秒（Asia/Shanghai，Get-Date 现算现用，≤30 秒）、RRULE:FREQ=DAILY;COUNT=1、target=new_once、prompt 四项（文档路径+读第 9 节+chain meta chain_id=skill-ab-redesign/hop=当前跳/一句目标，禁带 maxHops），排完确认新会话在列表最顶部再停手；未完成项清空则回报链路终止、不排程。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "技能A/B改动与提交边界",
  "source_extraction_id": "11e911cf18004123bc2b813d44c7b7a5",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->
# AGENTS.md P0（记录）
AGENTS.md 中的 P0 强制规则，规定交接链路的跳数与终止条件。

## 规则要点
- 规则日期为 2026-11-23，且为强制规则。
- 交接链路不设最大跳数。
- schedule prompt 禁带 maxHops。
- 终止只看第 4 节未完成项是否清空以及第 9 节目标是否达成。

## 冲突处理
- 当 reminder prompt 带有“上限 10 / hop≥10 终止”时，以 AGENTS.md P0 为准。
- 文档与规则为准时，在回报中说明该冲突及处理依据。
- 交接文档照常排定 hop，不标记为“最后一跳”，不写 maxHops。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "项目规则",
  "name": "agents_md_p0",
  "source_extraction_id": "42a75e9a68cf4abcab9c0ef230cfe6ec",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "项目规则",
  "name": "agents_md_p0",
  "source_extraction_id": "42a75e9a68cf4abcab9c0ef230cfe6ec",
  "version": 1,
  "memory_type": "entities"
}
-->
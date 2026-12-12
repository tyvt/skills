# P0-2 探索门禁
DSH 代理在查找未知位置或批量探索时的只读子代理优先规则。

## 探索分派
- 2026-12-11 [P0-2 探索门禁]：找东西的探索须先派 dsh-explore 只读子代理（未知根/跨模块/批量≥3 一律先派）。

## 主控读取边界
- 2026-12-11 主控只收 ≤30 行结论并带 offset/limit 局部读。
- 2026-12-11 确需主控直探的精确 read/pwsh 已豁免，无界整读会被判为探索而拦截。


<!-- MEMORY_FIELDS
{
  "category": "工作流与执行环境",
  "name": "p0_2_exploration_gate",
  "source_extraction_id": "f6bbcc27ec674959bc8dc45e4232e112",
  "version": 1,
  "memory_type": "entities"
}
-->
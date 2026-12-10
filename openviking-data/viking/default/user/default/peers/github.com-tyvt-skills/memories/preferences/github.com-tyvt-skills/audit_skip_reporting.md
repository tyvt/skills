
- 对因 URI slug 规范化（空格转下划线）而被标记有效但跳过的条目，注明原始 frontmatter 未被更新，并把任何数量增加解释为规范化产生的重复文件。
- 对于 URI 含空格的偏好类记忆，预期写回会规范化为下划线；在规则要求时跳过候选，并以 `valid(skip)` 或 `invalid(skip)` 附原因上报。
- 当审计规则要求跳过该写回时，把 URI 规范化后的回读未命中按指示视为跳过而非失败。
- 如果在下划线规范化 URI 处的回读确认 frontmatter 已落盘，则把该项计为实际已应用，并说明没有遗漏。
- 当 CLI 不支持内容读取选项时，用 MCP read 工具核验被跳过记忆的状态。
- 在无删除审计规则下，不要自动删除规范化重复文件或执行第二次写回；把原始 URI 标记为未审计并留待人工处理。
- 在把下划线 URI 的 frontmatter 命中计为实际已应用且无遗漏之前，先确认 `select.json` 实际审计的是哪一种 URI 形式；带 frontmatter 的下划线节点可能只是副本，而被审计的空格 URI 记忆本身仍未标记。


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_skip_reporting",
  "source_extraction_id": "ceed5ef500544edf8e72cd9631fce70f",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->
# OpenViking（实体记录）
一个用于 AI 代理的记忆与资源管理 MCP 工具平台，是多仓库分层记忆提取管道计划依赖的写入与资源导入后端。

## 写入工具
- 当前 OpenViking MCP 工具集中无 `memory_store`；可控写入是 `mcp__openviking__write` 写 `viking://user/default/memories/...`，需带 frontmatter 才可检索。来源：本会话工具清单、skill `openviking-memory`。
- `memory_store` 语义为「写会话→触发抽取」，复用会走 VLM 常驻抽取链路（历史确认占账单 92%）。来源：记忆 `OpenViking优化建议提出.md`、skillsmd.top `openviking-memory` 说明。

## 资源导入
- `add_resource` 支持 Git 仓库导入并遵循 `.gitignore`；`to` 精确 URI 为覆盖式同步，`watch_interval` 建议 ≥1440min。来源：火山引擎 `上传代码仓库` 文档、docs.openviking.ai `06-extraction`。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "工具平台",
  "name": "openviking",
  "source_extraction_id": "c1aa77ec8fa34027a472374ba7104a86",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "工具平台",
  "name": "openviking",
  "source_extraction_id": "c1aa77ec8fa34027a472374ba7104a86",
  "version": 1,
  "memory_type": "entities"
}
-->
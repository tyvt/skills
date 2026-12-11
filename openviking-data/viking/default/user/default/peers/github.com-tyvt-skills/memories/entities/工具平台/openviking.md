# OpenViking（实体记录）
一个用于 AI 代理的记忆与资源管理 MCP 工具平台，是多仓库分层记忆提取管道计划依赖的写入与资源导入后端。

## 写入工具
- 当前 OpenViking MCP 工具集中无 `memory_store`；可控写入是 `mcp__openviking__write` 写 `viking://user/default/memories/...`，需带 frontmatter 才可检索。来源：本会话工具清单、skill `openviking-memory`。
- `memory_store` 语义为「写会话→触发抽取」，复用会走 VLM 常驻抽取链路（历史确认占账单 92%）。来源：记忆 `OpenViking优化建议提出.md`、skillsmd.top `openviking-memory` 说明。

## 资源导入
- `add_resource` 支持 Git 仓库导入并遵循 `.gitignore`；`to` 精确 URI 为覆盖式同步，`watch_interval` 建议 ≥1440min。来源：火山引擎 `上传代码仓库` 文档、docs.openviking.ai `06-extraction`。

## 检索与一致性
- OpenViking 保存三类长期上下文：memories（事实、偏好、决策）、resources（导入文档、站点、仓库）和 skills；会话开始时通常已注入 `<openviking-context>` 块，若已回答问题则无需检索，结束时插件自动提交并在后台抽取长期记忆。
- 检索时优先用 `search` 的 `mode="context"` 获取带 URI 的压缩摘要；`find` 用于原始排序结果，`search` 默认列表模式用于 `find` 结果太薄或偏题，`grep`/`glob` 用于精确文本或文件名，`read`/`list` 用 URI 展开。
- 写入与检索之间可能存在 gap；不要假设写入成功就能检索到，写入前应审慎避免噪声，扩量写入后需用消费层工具验证召回。
- 截至 2026-12-11，`ov_find_cli` 已切到 `-o json`，但当时尚未在新提炼记忆上验证 JSON find 召回。

<!-- MEMORY_FIELDS
{
  "category": "工具平台",
  "name": "openviking",
  "source_extraction_id": "e6270a059f424e079497ec362ed58053",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->
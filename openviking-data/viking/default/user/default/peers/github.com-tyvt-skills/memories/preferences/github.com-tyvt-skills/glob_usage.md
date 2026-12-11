（技术记忆摘要。）

- Agent-guard 拒绝在 `D:/repository/skills` 工作区内使用 `grep` 扫描工作区根或其上层（受保护容器本身或其上层）；应把 `path` 收窄到具体子目录（如 `src/views/<模块>`）。
- `grep` 的 `include` 只能写一个 glob（如 `*.{ts,vue}`），不要写多个 include。
- 目标目录未知时，先用 `mcp__openviking__search`（`mode=context`、`detail=abstract`）定位文件，不要全仓 grep。
- `glob` 也拒绝工作区根或上层路径；path 填具体子目录，pattern 填扩展名（如 `**/*.vue`），目录未定时先用 `mcp__openviking__search` 定位文件。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "glob_usage",
  "source_extraction_id": "a8a785b0fd034538a6fec8b101a16592",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->
# OpenViking
OpenViking v0.5.5 提供 `ov` CLI，用于 `viking://` 记忆存储、检索与异步处理；截至 2026-12-11 CLI 与 Server 均为 0.5.5。

## 当前状态
- 2026-12-11 本机 `ov` 路径为 `C:\Program Files\Python310\Scripts\ov.exe`。
- 2026-12-11 MCP 服务正常，`ov health` 显示服务健康，存储为 VikingFS。
- 写入会后台更新检索索引：semantic=skipped，vector=queued，overview=queued；若后续搜索必须立即看到变化，传 `wait=true`。

## 主要命令
- `ov add-resource` 添加资源，`ov add-skill` 从来源添加技能（与 `skills add` 相同），`ov skills` 管理已安装技能。
- `ov mcps` 管理远程 MCP 服务与工具，`ov add-memory` 可一次性添加记忆（实验性），`ov set-tags` 更新文件的显式检索标签元数据。
- `ov config` 管理配置；无子命令时进入添加、编辑、删除配置流程。
- `ov health` 快速健康检查，`ov status` 显示所有服务端组件状态，`ov tui` 是交互式 TUI 文件浏览器。

<!-- MEMORY_FIELDS
{
  "category": "工具",
  "name": "openviking",
  "source_extraction_id": "c6d962f3ab2c47b094defedfd3afcb9b",
  "peer_id": "github.com-tyvt-skills",
  "version": 7,
  "memory_type": "entities"
}
-->
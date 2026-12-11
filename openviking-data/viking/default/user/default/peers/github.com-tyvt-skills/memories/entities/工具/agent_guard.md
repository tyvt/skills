# agent-guard 工具安全限制
agent-guard 是 DSH 环境中拦截过宽文件操作并给出收窄建议的保护机制。

## glob 限制
- 当 `C:\Users\Administrator\.openviking` 是 git 仓库根时，glob 拒绝在该根下扫描并提示改窄：把 path 设为具体子目录、pattern 设为扩展名（如 `**/*.vue`）；未定目录时先用 `mcp__openviking__search` 定位文件，不要扫工作区根。

## 命令限制
- pwsh 拒绝 `Get-ChildItem ... -Recurse -Force` 这类裸递归列举；改用单层 `-Path ... -Filter *.<扩展名>`，或带 `-Recurse -Filter *.<扩展名>` 的窄查询，或用 `glob{ path: ..., pattern: "**/*.<扩展名>" }`，不要用裸 -Recurse / -r / /s 全树扫。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "工具",
  "name": "agent_guard",
  "source_extraction_id": "97b3526e7fb646cc8b0e9c5fefb67b87",
  "version": 1,
  "memory_type": "entities"
}
-->
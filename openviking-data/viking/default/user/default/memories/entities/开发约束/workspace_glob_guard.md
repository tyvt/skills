# 工作区 glob 防护
agent-guard 限制直接扫描 `D:\` 工作区根或受保护容器上层。

## 规则
- 2026-12-12 glob 拒绝：`D:\` 是受保护容器 `D:/repository` 本身或其上层。
- 需要查找文件时直接复制并改窄 glob：`glob{ path: "D:", pattern: "**/*.vue" }`，path 填具体子目录，pattern 填扩展名。
- 还没定目录时先用 `mcp__openviking__search` 定位文件。
- 不要扫工作区根。


<!-- MEMORY_FIELDS
{
  "category": "开发约束",
  "name": "workspace_glob_guard",
  "source_extraction_id": "f45031adcbb34bda9f57a06e11abd3b7",
  "version": 1,
  "memory_type": "entities"
}
-->
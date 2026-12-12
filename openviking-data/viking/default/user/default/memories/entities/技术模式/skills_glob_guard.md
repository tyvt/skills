# DSH skills 目录 glob 守卫
在 `D:\repository\skills` 中定位文件时，需要避开 agent-guard 对受保护容器根目录扫描的限制。

## 守卫规则
- `D:\repository\skills` 是受保护容器，直接 glob 该路径会被 agent-guard 拒绝。
- 需把 glob 的 path 改窄到具体子目录并配 `pattern: "**/*.vue"` 等扩展名。
- 未定目录时先用 `mcp__openviking__search` 定位文件，再根据返回路径收窄 glob。

## 定位流程
- 不要扫工作区根或直接在 `D:\repository\skills` 根上做宽泛 glob。
- 在 skills 目录中按扩展名查找 `.vue` 等文件时，优先按具体子目录执行 glob。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "skills_glob_guard",
  "source_extraction_id": "6a63ab41f347458383f177f04ce075e9",
  "version": 1,
  "memory_type": "entities"
}
-->
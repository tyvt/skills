# explore outsource policy（记录）
DSH P0-2 探索策略要求：未知根、跨模块或批量至少三个对象时，首次探索前先派 dsh-explore 只读子代理。

## 外包规则
- 2026-12-10 的 `[explore-outsource]` 错误提示，本会话首次探索前未派只读子代理，并引用 P0-2。
- 未知根、跨模块或批量至少三个目标时，先派 `dsh-explore` 只读子代理。
- 主控只接收不超过 30 行的结论，需要细节时用 offset/limit 局部读取。
- 单文件或单模块的精确 read/PowerShell 探测可豁免；若已派子代理则忽略提醒。

## 检索守卫
- `[agent-guard]` 拒绝对 `D:\repository\skills` 执行 grep，因为该路径是受保护容器根或其祖先。
- 应立即把 grep 缩到具体子目录、模式和单个 include glob；目标目录不确定时先用 `mcp__openviking__search(mode=context, detail=abstract)` 定位文件。
- 不要运行仓库根 grep。
- `[agent-guard]` 因同一受保护根原因拒绝对 `D:\repository\skills` 执行 glob；应改用具体子目录加扩展名模式，例如 `glob{ path: "D:\repository\skills\subdir", pattern: "**/*.vue" }`，不确定目录时先搜索。
- 不要扫描工作区根。

<!-- MEMORY_FIELDS
{
  "category": "dsh_workflow",
  "name": "explore_outsource_policy",
  "source_extraction_id": "e2967f39cb7946e98cb6e6d7c03f41db",
  "version": 2,
  "memory_type": "entities"
}
-->
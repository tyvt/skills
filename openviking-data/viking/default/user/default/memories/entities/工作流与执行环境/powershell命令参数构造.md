# PowerShell 命令参数构造
DSH 代理在 pwsh 中构造命令、JSON body 和 JS 片段时的转义规则。

## 引号与转义
- 2026-12-11 pwsh 中反斜杠不是引号转义符（用反引号）。
- 2026-12-11 构造 JS 避免按双引号习惯转义。

## JSON 参数
- 2026-12-11 构造 JSON body 用单引号字符串拼接如 `'{"id":"'+$id+'"}'`。


<!-- MEMORY_FIELDS
{
  "category": "工作流与执行环境",
  "name": "PowerShell命令参数构造",
  "source_extraction_id": "f6bbcc27ec674959bc8dc45e4232e112",
  "version": 1,
  "memory_type": "entities"
}
-->
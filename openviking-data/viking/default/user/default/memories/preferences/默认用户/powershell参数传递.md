- agent-browser 的 click 参数 `@e1` 要加引号写成 `'@e1'`。
- 含 `$pinia` 的 JS 用 here-string `@' ... '@` 传 eval，避免 PowerShell 把 `$` 吞掉。

<!-- MEMORY_FIELDS
{
  "user": "默认用户",
  "topic": "PowerShell参数传递",
  "source_extraction_id": "95a747ea43b1448f92fb34fdb7e4e22a",
  "version": 1,
  "memory_type": "preferences"
}
-->
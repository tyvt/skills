# zentao-resolve.mjs
zentao-resolve.mjs 是禅道 bug 回写脚本，生成 mcp_gateway 序列并约束 DB 写入目标与复核字段。

## 用法
- `node D:\repository\skills\zentao-analyzer\zentao-resolve.mjs <bugId> [--comment-file <path> | --comment-b64 <base64> | <commentHTML>] [--attach <fileID:ext,...>]`；bugId 必须正整数。
- bug6402：comment 含单引号/换行/HTML 时禁止位置参数（PowerShell ParserError），优先 `--comment-file`（UTF-8 文件）或 `--comment-b64`（用 `[Convert]::ToBase64String([Text.Encoding]::UTF8.GetBytes($html))`）；脚本内部把 `'` 转义为 `''`，文件/base64 末尾换行自动去除。
- 脚本只打印 mcp_gateway 序列、不代执行；照抄执行且每步必带 `connection_name`（新禅道）；禁止手工拼 INSERT，只允许写新禅道、老禅道库禁写；回写后复核 resolvedBy/resolvedDate/resolution 已落库。

## mcp_gateway契约
- 调用需 `server:"dbx"` + `tool` + `arguments`，SQL 参数名为 `sql`。
- 每次 `dbx_execute_query` 都要带 `connection_name`（或 connection_id），只给 session_id 会 CONNECTION_NOT_FOUND；`tool:"query"` 会 tool not found。

## 范围
- zentao-resolve.mjs 全程 `zt_bug`/`objectType='bug'`，只支持 bug、不能回写 task。

<!-- MEMORY_FIELDS
{
  "category": "脚本",
  "name": "zentao_resolve_mjs",
  "source_extraction_id": "6f199277f1164dcaa3e80cbd77a4db83",
  "version": 1,
  "memory_type": "entities"
}
-->
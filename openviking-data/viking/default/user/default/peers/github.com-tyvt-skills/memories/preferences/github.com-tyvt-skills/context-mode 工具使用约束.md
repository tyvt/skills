- context-mode 没有 session_search：调用 context-mode/session_search 报 MCP error -32602 Tool session_search not found，检索改用 ctx_search。
- context-mode 有 11 个工具：ctx_execute、ctx_execute_file、ctx_index、ctx_search、ctx_fetch_and_index、ctx_batch_execute、ctx_stats、ctx_doctor、ctx_upgrade、ctx_purge、ctx_insight；调用时传 tool=<工具名> 与 arguments=<参数对象>，省略 tool 则列出工具清单。
- ctx_execute_file 只能读工作区内文件（工作区根 D:\nvm\nodejs\node_modules\@deepseek-ai\dsh\lib），工作区外文件被拒，需处理时在设置加 permissions.allow 的 Read(...) 白名单。
- 当前 context-mode 版本 v1.0.169 已过时，可升级到 v2.2.14。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "context-mode 工具使用约束",
  "source_extraction_id": "d2e9b8d8916c4ac58b5d519e47180c0e",
  "version": 1,
  "memory_type": "preferences"
}
-->
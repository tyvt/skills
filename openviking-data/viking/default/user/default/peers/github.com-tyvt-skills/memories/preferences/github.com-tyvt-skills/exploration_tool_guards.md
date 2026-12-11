（技术记忆摘要。）

- For finding files, dispatch a `dsh-explore` read-only sub-agent first when the root is unknown, exploration spans modules, or the batch is at least 3 items; main control receives only conclusions within 30 lines and reads locally with offset/limit, while precise read/pwsh probes are exempt.
- `glob` refuses paths at or above the protected container root `D:/repository/skills`; pass a concrete subdirectory with an extension pattern (for example path `D:/repository/skills/<subdir>` and pattern `**/*.vue`), and use `mcp__openviking__search` to locate files when the directory is unknown.
- `token-guard` truncates skill bodies to the first 2500 characters and tool results to narrow reads; use `p0_log_read` with about 1425 characters or 40 lines per read to inspect truncated output.
- 全仓或大目录检索时，orchestrator-gate 禁止宿主直接执行 grep/search；必须用 `orchestrate` 的 `op:"full"`，它会生成命令、经 security_guard 后真正执行 pwsh（Select-String/rg）并回传 exit/stdout/stderr；`op:"tool"` 只做纯文本加工，不会执行命令。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "exploration_tool_guards",
  "source_extraction_id": "a8a785b0fd034538a6fec8b101a16592",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "preferences"
}
-->
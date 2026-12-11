# agent-guard 检索执行约束
DSH 宿主对 grep 与 orchestrate 的本地检索执行设有限制，长路径或全仓操作必须改走编排器。

## grep 约束
- `grep` 的 `path` 不能未指定，也不能指向工作区根或 git 仓库根；需缩到 `src/views/<模块>` 等具体目录。
- `include` 只写一个 glob，例如 `*.{ts,vue}`；连目标目录都定不了时先用 `mcp__openviking__search(mode=context, detail=abstract)` 定位文件。
- 对 `D:\repository\太仓G\dist` 等大目录或 `D:\repository\太仓G\zhi1-web-admin` 仓库根直跑 grep 会被拒绝。

## orchestrate 约束
- 全仓/大目录检索返回 `ORCHESTRATION_REQUIRED` 时，改用 `orchestrate {op:"full", request:"..."}`，由它真实执行 pwsh `Select-String`/`rg` 并返回命中文件和行号。
- 真正执行命令、构建或本地文件检索必须用 `op:"full"`；它会 `generate_command` → `security_guard` → `_run_pwsh` 并回传 exit/stdout/stderr。
- `op:"tool"` 只做纯文本加工，不会执行 pwsh；若确需直跑窄命令，必须先缩到单文件或单模块。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "agent_guard_orchestration",
  "source_extraction_id": "8b6e010b742341afbd2e7e365864bfc7",
  "version": 1,
  "memory_type": "entities"
}
-->
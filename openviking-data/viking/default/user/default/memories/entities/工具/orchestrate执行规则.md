# orchestrate 编排器执行规则
DSH 环境中执行命令、构建、检索本地文件必须经 orchestrate 编排器，宿主禁止直跑。

## 操作模式
- `op:"full"`：真实执行，走 generate_command→security_guard→_run_pwsh 并回传 exit/stdout/stderr；用于命令、构建、检索、读盘。
- `op:"tool"`：仅纯文本加工，不执行 pwsh（模型只会回「我没有执行能力」），不可用于构建/命令/读盘。
- 规则全局强制；确需直跑窄命令时先缩到单文件/单模块。

## 触发与用法
- 大目录/全仓 grep 会触发 ORCHESTRATION_REQUIRED 错误，需改用 `orchestrate {op:"full", request:"..."}`。
- request 写明检索意图与返回格式，例如「在全仓/大目录内检索该模式并返回命中文件与行号（op:full 会真实执行 pwsh Select-String/rg）」。

<!-- MEMORY_FIELDS
{
  "category": "工具",
  "name": "orchestrate执行规则",
  "source_extraction_id": "1ffd45a38ba94a1683b72822c5906505",
  "version": 1,
  "memory_type": "entities"
}
-->
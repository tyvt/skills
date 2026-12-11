# orchestrator 命令执行规则（orchestrator_full_rule）
当前环境中执行本地命令、构建、检索必须经 orchestrate 编排器，禁止宿主直跑。

## 强制执行方式
- 真正执行 pwsh、命令、构建、读盘或从文件读取内容，必须用 `orchestrate {op:"full", ...}`；它会 generate_command→security_guard→_run_pwsh 真实执行并回传 exit/stdout/stderr。
- `op:"tool"` 只做纯文本加工，不会执行 pwsh，不能用于构建、命令或读盘。
- 若确需直跑窄命令，先缩到单文件/单模块范围。

## 检索与拦截约定
- 全仓/大目录检索必须走编排器，由 op:full 真实执行 pwsh Select-String/rg 并返回命中文件与行号；request 可写为“在全仓/大目录内检索该模式并返回命中文件与行号”。
- 宿主直接 grep 或 pwsh 会被 orchestrator-gate 拦截并返回 ORCHESTRATION_REQUIRED，需改用 op:full 重试。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "orchestrator_full_rule",
  "source_extraction_id": "bde8e8c00c0e457d8d44032cfd7e31c9",
  "version": 1,
  "memory_type": "entities"
}
-->
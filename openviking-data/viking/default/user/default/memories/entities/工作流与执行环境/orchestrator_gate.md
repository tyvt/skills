# orchestrator-gate
DSH 代理在计划外落地、本地命令与跨跳读档时的 orchestrator-gate 强制规则与异常。

## 编码前置
- 2026-12-11 [orchestrator-gate]：任何项目、任何 cwd 下首次落地编码/样式改动前必须先出计划，并用 todo_write 外化待改文件/步骤（in_progress/pending）；未列 todo 直接 edit/write 会被 BLOCKED/拒绝，列出后重试即可（2026-12-11 写交接文档时触发 write 拒绝，补齐 todo 后可重试）。

## 命令执行与读档
- 2026-12-11 [orchestrator-gate 全局强制]：全仓/大目录 grep 或跑本地命令须用 `orchestrate {op:"full"}`（generate_command→security_guard→_run_pwsh 真实执行并回传 exit/stdout/stderr）；`op:"tool"` 只做文本加工不执行 pwsh；确需直跑窄命令先缩到单文件/单模块。
- 2026-12-11 续接 hop 读取已知交接文档时的守卫链：跨 hop/会话重复整读同一文件触发 [agent-guard]（已整读过，改用 grep 定位关键行、勿重复整读）；宿主直跑 grep 触发 [orchestrator-gate]（须 orchestrate op:full）；单文件精确路径最终用 pwsh Get-Content 直读可行。


<!-- MEMORY_FIELDS
{
  "category": "工作流与执行环境",
  "name": "orchestrator_gate",
  "source_extraction_id": "f6bbcc27ec674959bc8dc45e4232e112",
  "version": 1,
  "memory_type": "entities"
}
-->
# DSH 编排器 op:full 强制规则
DSH 环境中真正执行命令、构建或本地检索必须使用 orchestrate 的 op:"full"，op:"tool" 只做纯文本加工。

## 执行要求
- 全仓/大目录检索以及任何本地命令、构建、读盘都必须通过 orchestrate {op:"full"} 执行。
- op:"full" 会走 generate_command→security_guard→_run_pwsh 真实运行，并回传 exit/stdout/stderr。
- op:"tool" 不会执行 pwsh，只用于纯文本加工，禁止用它跑构建、命令或读盘。

## 适用范围
- 该规则全局强制，宿主不得直跑此类操作。
- 若确需直跑窄命令，必须先把范围缩到单文件/单模块。

<!-- MEMORY_FIELDS
{
  "category": "workflow",
  "name": "dsh_orchestrate_full",
  "source_extraction_id": "b1d9092542d44f94b0ef3ad1bce8a205",
  "version": 1,
  "memory_type": "entities"
}
-->
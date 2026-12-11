# orchestrate 命令编排强制规则
本地命令、构建、读盘必须走 orchestrate 编排器，禁止宿主直跑；仅纯文本加工可用 op:tool。

## 执行规则
- 真正执行命令/构建/检索本地文件必须用 `orchestrate {op:"full", ...}`：它会 generate_command→security_guard→_run_pwsh 真实执行并回传 exit/stdout/stderr。
- `op:"tool"` 只做纯文本加工，不执行 pwsh，不能用于构建、命令或读盘。
- 该规则全局强制；若确需直跑窄命令，先缩到单文件/单模块。

## 拦截案例
- 宿主直跑 `npm run build` 报 `ORCHESTRATION_REQUIRED`，需改用 `orchestrate {op:"full", request:"build/lint: script build"}`。
- 2026-12-11 会话中 orchestrate full 跑 build 出现 120s stall（python/langgraph 无输出），未拿到构建结果。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "orchestrate_gate",
  "source_extraction_id": "db2b6190a456439290524360de897146",
  "version": 1,
  "memory_type": "entities"
}
-->
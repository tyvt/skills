# orchestrator-gate 与 orchestrate 编排器强制规则
苏州市房地产检测仓库工作中，大目录检索、命令执行、构建和读盘必须走 orchestrate 编排器，禁止宿主直跑；该规则全局强制。

## 触发与拦截
- 连续 5 次 read 会触发 orchestrator-gate 拦截（阈值 5）；计数重置后继续单发会再次累计拦截。
- 对大目录（如 zhi3-presale/.../leaseContract）直接 grep 会返回 ORCHESTRATION_REQUIRED，提示改用 orchestrate。

## 正确做法
- 真实执行命令、构建、检索、读盘必须用 orchestrate {op:"full"}，它会 generate_command→security_guard→_run_pwsh 真实执行 pwsh（Select-String/rg）并回传 exit/stdout/stderr。
- 同类对象批量任务改道：优先 spawn_teammate 扇出并行（多对象首选），其次 workflow 编排大规模扇出，或 orchestrate {op:"full"}。
- 若确需直跑窄命令，先把范围缩到单文件或单模块。

## 禁止做法
- orchestrate {op:"tool"} 只做纯文本加工，不会执行 pwsh，不能用于构建、命令、读盘或检索。
- 宿主直跑大目录 grep/命令会被编排器拦截，不应继续单发。

<!-- MEMORY_FIELDS
{
  "category": "工作流规则",
  "name": "orchestrator_gate_rule",
  "source_extraction_id": "50fcd137a1494300aa11f5d665a944a1",
  "version": 1,
  "memory_type": "entities"
}
-->
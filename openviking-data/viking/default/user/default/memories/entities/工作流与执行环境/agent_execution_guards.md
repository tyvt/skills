# 代理执行与检索环境守卫
DSH 代理在仓库检索、读取、编辑时的 orchestrator/agent-guard 规则与执行异常，便于选择正确执行方式。

## 探索与目录守卫
- 2026-12-10 连续 5 次 grep、2026-12-11 连续 5 次 read（阈值 5）后被 orchestrator gate 拦截，要求 spawn_teammate 扇出、workflow 或 `orchestrate {op:"full"}`。
- 2026-12-11 explore-drift:BLOCKED：同一 pattern 连续 3 次无进展即拦截，需换关键词/include 或先 pwsh Get-ChildItem 列目录再缩范围。
- 2026-12-11 git 根（`D:/repository/苏州市区租赁一件事H5`、`D:/repository/苏州市房地产检测V3后端仓库` 及 `zhi3-presale`）grep 被拒，全仓/大目录检索必须 `orchestrate {op:"full"}`；path 缩到子目录/已知 controller-service、include 单 glob，目录未定先用 `mcp__openviking__search(mode=context, detail=abstract)`。
- 2026-12-11 `D:/repository/苏州市区租赁一件事H5/doc` 不存在、glob `D:/repository` 被保护容器根拒；`D:/plan/.../HANDOFF-CHAIN-...md` grep 触发 ORCHESTRATION_REQUIRED；后端 path 指到 `src\main\java` 仍触发 gate，宜用已知 controller/service read 或 pwsh 窄查。
- 2026-12-11 `orchestrate {op:"full"}` 定位交接文档第 9 节返回"编排失败"，后按用户指定精确路径豁免窄读。
- 2026-12-11 `orchestrate {op:"full"}` 的 summarize 摘要环节丢失原始输出（行数/行号内容不完整），需改用 pwsh 精确读取文件正文。

## 外包探索与读取守卫
- 2026-12-11 `[explore-outsource]`：首次探索先派 `dsh-explore` 只读子代理，未知根/跨模块/批量≥3 先派；主控收 ≤30 行结论 + offset/limit 局部读，精确 read/pwsh 豁免，已派则忽略。
- 2026-12-11 agent-guard 阻止重复整读交接文档，勿整页读 483 行 Vue，需 grep 行号+offset read；多次被拦后改 pwsh 精确读取单文件。
- 2026-12-11 `[token-guard]` 提示结果截断，需 `p0_log_read` 按 2000 字符/40 行窄读。

## 编辑与检索异常
- 2026-12-11 edit-preflight:BLOCKED：old_string 须取盘上真实内容；token 赋值行被脱敏为 `[REDACTED]`，勿据脱敏视图猜 old_string，用变量传递避免回显；先 grep -n 再 read offset/limit；例 repeatRecord.vue 第 3 行为 `import { ref as __ref } from 'vue'`、第 5 行无 `import { reactive }`。
- 2026-12-11 OpenViking MCP request failed：查 URL http://127.0.0.1:1933/mcp 及 openviking-server 可达性。
- 2026-12-11 LeaseContractCendController.java grep 返回 ORCHESTRATION_REQUIRED，建议 op:full；读取前 40 行成功。
- 2026-12-11 pwsh 中反斜杠引号非转义符（用反引号），构造 JSON body 用单引号字符串拼接如 '{"id":"'+$id+'"}'；构造 JS 避免按双引号习惯转义。

<!-- MEMORY_FIELDS
{
  "category": "工作流与执行环境",
  "name": "agent_execution_guards",
  "source_extraction_id": "08f88bb2a96d47f3bc5b621415f0b250",
  "version": 4,
  "memory_type": "entities"
}
-->
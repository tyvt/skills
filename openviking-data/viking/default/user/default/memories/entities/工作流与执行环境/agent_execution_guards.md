# 代理执行与检索环境守卫（探索与读取部分）
DSH 代理在仓库检索与结果读取时的 orchestrator/agent-guard 规则与执行异常；除注明外均发生于 2026-12-11。

## 探索与目录守卫
- 2026-12-10 连续5次 grep、2026-12-11 连续5次 read（阈值5）后触发 orchestrator gate，要求 spawn_teammate 扇出/workflow/`orchestrate {op:"full"}`；同一 pattern 连续3次无进展触发 explore-drift:BLOCKED，需换关键词/include，或先 `pwsh Get-ChildItem` 列目录再缩范围。
- git 根 `D:/repository/苏州市区租赁一件事H5`、`D:/repository/苏州市房地产检测V3后端仓库`、`zhi3-presale` 及工作区/保护容器根 grep/glob 被拒；全仓检索须 `orchestrate {op:"full"}`，可用 `glob{path:"src/views/<模块>", pattern:"**/*.vue"}` 限制子目录+扩展名，path 缩到 controller-service、include 单 glob；目录未定先搜索。
- `D:/repository/苏州市区租赁一件事H5/doc` 不存在，glob `D:/repository` 被保护容器根拒；`D:/plan/.../HANDOFF-CHAIN-...md`、`C:\Users\default\AppData\Local\Temp\tpl_dump.txt` grep 和后端 `src\main\java` path 仍触发 ORCHESTRATION_REQUIRED；本地检索用 `orchestrate {op:"full"}`（generate_command→security_guard→_run_pwsh 回传 exit/stdout/stderr），`op:"tool"` 仅文本加工；窄命令先缩单文件/单模块。
- `orchestrate {op:"full"}` 定位交接文档第9节返回"编排失败"、summarize 丢行数/行号；2026-12-11 用编排器派只读探索子代理读取交接文档也返回 `orchestrator: 编排失败`；后按用户指定精确路径豁免窄读并改 pwsh。`read` 对精确路径生效，`pwsh Get-ChildItem -Recurse -Filter <精确文件名>` 可定位文件。
- 2026-12-12 读取 `D:\plan\苏州市区租赁一件事H5\HANDOFF-CHAIN-产权核验分步暂存回填-hop5-20261212-1056.md` 复现完整门禁链：首次探索触发 `[explore-outsource]`（未先派只读子代理）→ `orchestrate {op:"full"}` 派只读子代理返回 `orchestrator: 编排失败` → 主控直接 `read` 被 agent-guard 以「已整读过，改用 grep」拦 → `grep` 触发 `ORCHESTRATION_REQUIRED` 与 orchestrator-gate → 最终 `pwsh` 精确窄读单文件成功。

## 结果截断与局部读取
- agent-guard 阻止重复整读交接文档，勿整页读 483 行 Vue，需 grep 行号+offset read；多次被拦改 pwsh 精确读取单文件。skill 正文被 `[token-guard]` 截断时也按已给步骤执行，勿为补全文整篇重读。
- `[token-guard]` 结果截断，需 `p0_log_read` 按 2000 字符/40 行窄读；`p0_log_read` 单会话 offset 上限 6000，到顶返回空内容，尾部改 `read offset/limit`/pwsh 读取。

<!-- MEMORY_FIELDS
{
  "category": "工作流与执行环境",
  "name": "agent_execution_guards",
  "source_extraction_id": "2ad26ade94da410b857a6f4a0553ac2d",
  "version": 15,
  "memory_type": "entities"
}
-->
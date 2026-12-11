# 开发工作流工具约束
苏州市区租赁一件事H5 及全局开发环境中的命令执行、文件检索、浏览器验证与编辑落盘守卫规则，适用于任何项目和任何 cwd。

## 命令与检索
- 命令、构建和大目录/全仓检索必须通过 orchestrate `op:"full"` 执行；`op:"full"` 会真实运行 pwsh Select-String/rg，`op:"tool"` 只做文本加工，复杂 pwsh 管道常失败；确需直跑窄命令时先缩到单文件或单模块。
- 2026-12-11，grep guard 拒绝 git 根 `D:/repository/苏州市区租赁一件事H5`；后续 grep 必须用具体子目录和单个 include glob（如 `{ts,vue}` 或 `*.{ts,vue}`），且不能指向 git 根。
- 2026-12-11，grep 对 `package.json` 单文件、`src` 目录和后端 `.../leaseContract` 目录均触发 ORCHESTRATION_REQUIRED，须改用 orchestrate `op:"full"` 真实执行检索。
- 若目标目录未知，使用 `mcp__openviking__search(mode=context, detail=abstract)` 定位文件，不要用全仓 grep。
- 2026-12-11，exploration guard 要求根未知、跨模块或批量≥3 时先派 `dsh-explore` 只读子代理；主控最多收 30 行结论并用 offset/limit 局部读，精确 read/pwsh 豁免。

## 路径与执行环境
- 2026-12-11，glob guard 拒绝工作区根 `D:/repository`（受保护容器根或其上层）；glob 的 `path` 必须填具体子目录、`pattern` 填扩展名，不要扫工作区根。
- 2026-12-11，INVALID_EXECUTION 要求结构化执行提供绝对 workdir 与安全 program/args；shell 元字符须走已有授权流程，否则命令被拒。

## 浏览器验证与输出读取
- 含 `||` 或 `$vm` 的 agent-browser eval 常触发 `SyntaxError`，选择器文本搜索常报不可见；需要手动切换证书类型或在 DOM 设置 `form.certType`。
- 2026-12-11，agent-browser 工具名需带 `agent_browser_` 前缀（如 `agent_browser_open`、`agent_browser_reload`、`agent_browser_eval`），简写 `open` 会报 Unknown tool。
- 结果被 `[token-guard]` 截断时，使用 `p0_log_read` 按 2000 字符/40 行窄读对应 logRef，不要基于截断输出继续推断。

## 编辑落盘
- 2026-12-11，orchestrator-gate 要求编码/样式改动必须先出计划再落盘：首次落地改动前需用 `todo_write` 列出本轮文件/步骤（多步标注 in_progress/pending），否则 edit 被拒；该规则全项目覆盖，任何项目/任何 cwd 均适用。

<!-- MEMORY_FIELDS
{
  "category": "开发工作流约束",
  "name": "dev_tool_guardrails",
  "source_extraction_id": "bc36e27e79714a2bad09597f200b37f5",
  "version": 1,
  "memory_type": "entities"
}
-->
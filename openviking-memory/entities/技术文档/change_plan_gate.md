# 改动计划门
DSH 编排器对编码、样式、搜索和构建改动实施的计划、审查与确认门禁，适用于所有项目和 cwd。

## 门禁规则
- 编码或样式改动落盘前必须先制定计划并用 `todo_write` 列待办，否则 `orchestrator-gate`/`build-gate` 阻止写入；全项目和任何 cwd 均适用，不限 estate-manage。
- 首次改动前必须调用 `todo_write`；每个 todo 含 `content` 与 `status`，列出本轮文件和步骤，多步标 `in_progress`/`pending` 后重试编辑。
- 结构化执行要求绝对 workdir、安全 program/args；shell 元字符须走授权流程。
- 仅改 `D:\plan` 下计划文档且不动项目代码时，可在实施前建立构建基线。

## 计划与审查
- 计划遵循 `D:\plan\TEMPLATE.md`；frontmatter 含 `status: draft`、`human_confirmed: false`、`risk`、`review_override`、`session` 和一行标题；必需章节为因果说明、带 `file:line` 证据的已验证事实、分步实施表、风险与回滚表、验证计划和范围。
- 计划经 `D:\repository\skills\dsh\langgraph-orchestrator\src\jsonbridge.py` 以 `op='plan_review'` 提交，参数为 `plan_path`、`session_id`、`workdir`、`context`；按 `plan_path` 提交而不粘贴正文（2026-12-11 曾因只贴文件名且缺少计划正文、改动文件、步骤、依赖、verify 被 REJECT 20/100）。
- 审查模型 `workbuddy/hy4flash-free` 返回 verdict、score、issues/suggestions，绑定 `approved_sha256`、`approved_version`；REJECT 只修 P0，P1/P2 实施中处理，修后重审。
- 前端/CORS 改动须声明 `verify.kind`（e2e 或 ui_screenshot）；审批后用 `plan_confirm` + "Confirm Implementation" 人工确认才能改代码；计划确认轮不得提 commit 类问题。
- `ask_user_question` 必须提供 `questions` 数组参数，否则报 `missing required property "questions"`。

## 验证与命令
- 构建/lint 必须走 `orchestrate` 的 `op:"full"`（generate_command→security_guard→_run_pwsh）；`op:"tool"` 只做文本处理，不跑 pwsh、命令、构建或读盘。
- 前端任务要求 agent-browser 真机验证、录屏或截图证据，git push 或禅道回写前需用户确认。
- 实施前基线要求 `PY_EXIT=0`、`NODE_EXIT=0` 且无预先错误；estate-manage Java 编译基线为 `mvn.cmd -pl zhi2-autonomy/zhi2-autonomy-server -am install -DskipTests`，不是 npm。
- 临时产物不写入项目树；内联 PowerShell hashtable 带引号中文 context 或 here-string 头后同行接 JSON 均曾触发 ParserError，应避免。
- 2026-12-11 在 PowerShell 中把 `op = 'plan_review'` 与后续参数裸写触发 `Unexpected token 'plan_review'`；`D:\repository\dsh\langgraph-orchestrator` 不存在且会导致 `No module named src.jsonbridge`，正确路径为 `D:\repository\skills\dsh\langgraph-orchestrator`。

## 应用记录
- 2026-12-07 investment-push 的 `fund/session-c34f6d7d19f8.md` 完整实践；计划目录 `D:\plan\fund`，代码目录 `D:\repository\fund`。
- 2026-12-08 写仓库根 `.tmp-browser-repro.sh` 因缺计划被阻，会话称改动前建了六项 todo。
- 2026-12-09 写 `D:\plan\estate-manage\self-decision-range-compat-20261209.md` 被阻，直到提供计划和 `todo_write`。
- 2026-12-10 直跑 `npm run build:h5` 被阻，改用 `orchestrate op:"full"`。
- 2026-12-11 写 `D:\plan\苏州市区租赁一件事H5\session-4f69e796...md` 因未用 `todo_write` 被阻；同日 `session-8202-403-cors-fix.md` 复审 PASS（85/100）并人工确认后，改 `gen_nginx_sites.ps1`、清空 `.env` 的 `VITE_BASE_API` 做同源反代，构建 exit 0 但无 `DONE Build complete` 标记。


<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "change_plan_gate",
  "source_extraction_id": "3a3b3e166a8e4ee59718ee5aca4a42be",
  "version": 8,
  "memory_type": "entities"
}
-->
# DSH 改动计划门
DSH 会话中适用于代码、样式、检索和构建改动的工作流规则。

## 编辑规则
- 任何项目或 cwd 的首次文件落地改动都要求先用 `todo_write` 列出计划，再重试编辑。
- `D:/plan/TEMPLATE.md` 是草案计划模板，含 `status: draft`、`human_confirmed: false`、`risk: low`、`review_override: false` 以及 session/title 占位符。
- 模板要求背景、带 `file:line` 证据的已验证事实、分步实施、风险与回滚、验证计划和范围等章节。
- 前端 UI、页面、样式或交互任务要求 agent-browser 真机验证并留存录屏或截图证据；提交、推送或回写禅道前需用户确认，计划确认轮不得出现提交类问题。

## 命令规则
- 本地命令、构建、读取和全仓检索必须使用 `orchestrate` 的 `op:"full"`，由它生成命令、执行安全检查并运行 PowerShell。
- `op:"tool"` 只做文本处理，不执行命令、构建或文件读取。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "工作流",
  "name": "change_plan_gate",
  "source_extraction_id": "3a3b3e166a8e4ee59718ee5aca4a42be",
  "version": 2,
  "memory_type": "entities"
}
-->
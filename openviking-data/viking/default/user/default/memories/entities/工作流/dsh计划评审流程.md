# DSH 计划评审流程
zhi2-web-admin 等项目的编码/样式改动须先出计划、用 todo_write 列步骤后再落盘，并通过直连桥送审。

## 落盘前硬门
- 全项目覆盖：任何项目、任何 cwd 下，首次落地编码/样式改动前必须先出计划，否则 orchestrator-gate 拒绝 write。
- 首次写文件前必须先调用 todo_write 列出本轮要改的文件/步骤（多步改动标 in_progress/pending），再重试编辑。
- 计划文件路径格式为 D:\plan\<项目名>\session-<sessionId>.md。
- 常用计划目录：D:\plan\苏住房G、D:\plan\苏住房C、D:\plan\苏住房后端、D:\plan\苏住房防汛C端。

## 送审桥与工具坑
- 计划评审直连桥脚本位于 D:\repository\skills\dsh\langgraph-orchestrator\src\jsonbridge.py，需在正确工作目录下调用。
- 本机 pwsh 不可用：C:\Program Files\PowerShell\7\pwsh.exe 报 ENOENT，需改用其他 shell。
- PowerShell 把 @e8 当作 splatting；agent-browser ref 必须加引号（如 "@e8"）才能正确传入。

## 计划模板要点
- frontmatter 含 status/human_confirmed/risk/review_override/session/title；草稿默认 status: draft、human_confirmed: false、risk: low。
- 正文六节：前因后果、已核验事实（每条必须带 文件:行 证据）、实施方案（分步表）、风险与回滚、验证计划、范围。
- 前端任务验证计划必填 agent-browser 实机验证 + 录屏/截图证据，用户确认通过后才提交推送/回写禅道；提交类提问不得在计划确认轮弹出。


<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "DSH计划评审流程",
  "source_extraction_id": "b4e9389470524184af14a59933ff29bf",
  "version": 1,
  "memory_type": "entities"
}
-->
# agent-browser 前端验证门
UI 改动使用 agent-browser 实机验证、截图与用户确认的约束与操作坑。

## 验证流程
- UI 改动必须 agent-browser 实机验证 + 截图入会话 + 用户确认后才可 commit。
- 顺序为②展示→③确认→④commit→⑤清理；确认前禁删图、禁 commit。
- 截图落 `$env:TEMP` 带时间戳，同一条正文附 `![验证证据](<C:/Users/Administrator/AppData/Local/Temp/图-YYYYMMDD-HHMMSS.png>)`（正斜杠/尖括号/.png/时间戳）。

## 操作坑
- agent-browser ref 需加引号 `'@e2'`（PowerShell splatting）。
- `agent-browser fill/type` 不触发 uni-app v-model，需用 eval 原生 setter + input 事件。

<!-- MEMORY_FIELDS
{
  "category": "工作流与执行环境",
  "name": "agent_browser_verify",
  "source_extraction_id": "dd90ac60f45f4aaaa461fd7538422cec",
  "version": 1,
  "memory_type": "entities"
}
-->
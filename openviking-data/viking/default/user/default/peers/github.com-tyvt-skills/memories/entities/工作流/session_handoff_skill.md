# session-handoff 技能
github.com-tyvt-skills 的成本超预算自动交接技能，把状态落成本地九节文档并排定新会话接续；触发、护栏、载荷与排程细则见该身份偏好记忆「交接触发与禁止状态」「交接载荷与排程」。

## 技能资源与加载
- 相对路径按 `C:/Users/Administrator/.dsh/skills/session-handoff` 解析，按需加载引用资源。
- token-guard 截断正文到前 2500 字时按已给步骤执行，不整篇重读。

## 排程异常
- 若 `schedule_create` 报 `not_future`（rrule must contain an occurrence strictly in the future），表示算出的 DTSTART 未严格晚于当前时刻；用 `Get-Date` 现算并确认晚于现在后再排程。

<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "session_handoff_skill",
  "source_extraction_id": "e6ba86816d3d4b3cb39656928029053f",
  "peer_id": "github.com-tyvt-skills",
  "version": 6,
  "memory_type": "entities"
}
-->
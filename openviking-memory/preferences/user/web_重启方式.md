---
audit_status: valid
last_checked: 2026-11-28T14:11:41+08:00
verdict_note: 工作流偏好记忆(手动重启web、不用restart-web.ps1)，非可证伪的代码事实声明；D-/repository内无restart-web.ps1，无反证
---
- 改完 DSH web 配置后自己手动重启 web，不使用 `restart-web.ps1`（该脚本能杀旧进程但拉不起新进程，且脚本重启后会话也不会自动继续），也不再要求修该脚本。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
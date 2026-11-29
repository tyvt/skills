---
audit_status: valid
last_checked: 2026-11-29T20:23:13+08:00
verdict_note: 重启方式偏好记录，无幻觉/测试垃圾/隐私违规；restart-web.ps1 已不存在与「不再使用」结论一致。
---
- 改完 DSH web 配置后自己手动重启 web，不使用 `restart-web.ps1`（该脚本能杀旧进程但拉不起新进程，且脚本重启后会话也不会自动继续），也不再要求修该脚本。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
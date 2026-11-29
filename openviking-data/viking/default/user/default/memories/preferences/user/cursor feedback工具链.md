---
audit_status: valid
last_checked: 2026-11-29T20:23:13+08:00
verdict_note: 工具链配置与日常操作经验记录，无幻觉/测试垃圾/隐私违规，属偏好类记忆。
---
- 使用 Cursor Feedback 插件与 MCP 服务进行 AI 反馈闭环（飞书回复卡片回传）
- 偏好 `settings.js` 中 `autoRetry: true` 开启超时续期，MCP 连接端口 61927 正常
- 项目规则文件 `.cursor/rules/cursor-feedback.mdc` 已添加
- 日常使用：面板空闲显示「等待 AI 请求反馈」为正常；飞书仅可回复 AI 推送卡片；手机主动发起任务需重启守护进程并 `/new 任务描述`
- 建议重启 Cursor 让 MCP 进程干净重启

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
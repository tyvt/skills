---
audit_status: valid
last_checked: 2026-11-27T01:16:54+08:00
verdict_note: 属部署规范记忆，sites-enabled 在 deploy-env skill 命中，与当前部署面板/站点配置现状一致，非幻觉。
---

- 通过 nginx 部署的前端项目必须使用 nginx UI 面板；站点配置位于 D:/nginx/conf/sites-enabled/*.conf，由面板维护；不要用 http-server、live-server 或 python -m http.server 替代。
- 面板是唯一事实来源：手工改磁盘 conf 后要在面板触发 Reload，反之亦然，避免面板与磁盘漂移。
- 遇到端口或 server-name 冲突（如 "conflicting server name ... ignored"），先在面板站点配置中调整，而非只做临时手工改动。
- 修改端口或其他影响本地访问 URL 的配置前，先与用户确认哪个站点保留原端口。


<!-- MEMORY_FIELDS
{
  "user": "deepseek-harness-default-workspace",
  "topic": "nginx_ui_rule",
  "source_extraction_id": "6008127eaf5f4adab68aa88b962df001",
  "version": 1,
  "memory_type": "preferences"
}
-->
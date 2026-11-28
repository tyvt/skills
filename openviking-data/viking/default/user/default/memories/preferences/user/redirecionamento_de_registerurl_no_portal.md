---
audit_status: invalid
last_checked: 2026-11-28T14:11:27+08:00
verdict_note: 门户login.vue registerUrl()为空时返回DEFAULT_REGISTER_URL兜底并整页跳转，全仓无'未配置注册链接域名'提示；记忆称移除兜底仅提示与现状不符
---
- 当 `registerUrl` 未配置时，`goRegisterPage` 应移除 fallback 逻辑，仅显示消息 «未配置注册链接域名，请联系管理员在基本配置中设置» 而不重定向。
- 当 `registerUrl` 已配置时，重定向到 `<registerUrl>/#<path>?<query>`，采用整页跳转。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
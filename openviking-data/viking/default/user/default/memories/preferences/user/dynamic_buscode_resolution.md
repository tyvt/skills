---
audit_status: valid
last_checked: 2026-11-28T03:12:56+08:00
verdict_note: 动态解析 busCode 的编码偏好，涉及 detail.vue/ApprovalDialog.vue，属稳定用户约定
---

- 偏好从菜单路由 `meta` 动态解析 `busCode`（回退到菜单 `filePath`），而不是硬编码 `SURVEY_CHANGE_BUS_CODE` 之类的常量。
- `surveyChangeConstants.js` 应提供 `resolveSurveyChangeBusCode(route)`，而非静态业务码常量。
- `detail.vue` 应计算 `surveyChangeBusCode`：优先取详情的 `attachmentBusCode`，否则从菜单解析，并将 `busCode` 作为 prop 传给 `ApprovalDialog.vue`。
- E2E 测试用例应从菜单 meta 读取 `busCode`，而不要使用硬编码值。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "dynamic_buscode_resolution",
  "source_extraction_id": "291e87acf6c04172af7e4add2ede74d6",
  "version": 1,
  "memory_type": "preferences"
}
-->
---
audit_status: valid
last_checked: 2026-11-29T19:14:55+08:00
verdict_note: surveyChangeConstants.js有从filePath/菜单解析busCode注释，detail.vue有surveyChangeBusCode计算属性及未配置提示，源码吻合
---
- 在调查变更模块（`surveyChange`）中，`busCode` 应动态地从菜单路由的 `meta` 或 `filePath` 中解析，消除硬编码常量。
- 移除 `surveyChangeConstants.js` 中的常量。
- `detail.vue` 和 `ApprovalDialog.vue` 分别通过计算属性 `surveyChangeBusCode` 和 prop `busCode` 传递 `busCode`。
- 如果菜单未配置 `busCode`，应提示检查配置。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
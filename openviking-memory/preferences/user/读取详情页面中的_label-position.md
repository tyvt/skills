---
audit_status: valid
last_checked: 2026-11-29T01:48:37+08:00
verdict_note: detail-container/el-form/label-position/zs-form/platformConfig.formLayout 命中，label 规范属实。
---
- 详情页面（带有 `detail-container`、`*Detail.vue`）不应有硬编码的 `label-position`。
- 通过 `zs-form` 读取 `platformConfig.formLayout` 来统一；22 个路由的 `detail.vue`（例如：agreement, elevatorRetrofitApply）将 `el-form` 替换为 `zs-form`。
- 验证证据: src=苏州市房地产监测V3/051.md

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
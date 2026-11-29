---
audit_status: valid
last_checked: 2026-11-29T19:18:34+08:00
verdict_note: permitConstants.js含PLAN_DICT_TYPES与resolveDictLabel，预售计划字典绑定已核实
---
- 在 `permitConstants.js` 中，添加 `PLAN_DICT_TYPES` 和 `resolveDictLabel()`；`plan/detail.vue` 在 `created()` 中通过 `getDicts` 调用 `initDict()`。
- 土地使用类型、地块用途以及是否有委托改为绑定到 `Options` 的 `zs-select`，移除硬编码的 1/2 选项。
- 验证证据: `苏州市房地产监测V3-rest/035.md`.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
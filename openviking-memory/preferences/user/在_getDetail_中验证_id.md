---
audit_status: valid
last_checked: 2026-11-28T22:20:24+08:00
verdict_note: form.js-51/59 含 getDetailRequiredParams/validateDetailRequiredParams，platformConfig/detail.vue 重写命中
---
- 混入 `form.js` 的 `getDetail()` 使用 `validateDetailRequiredParams()`，该函数默认要求 `id`，导致无 `id` 的接口（例如：`platformConfig/detail.vue` 重写了 `detailApiFull`）失败并触发请求。
- 为了适配无 `id` 的接口，在 `detail.vue` 中重写 `getDetailRequiredParams()`，移除对 `id` 的必填约束。
- 验证：证据 产品2.0/064.md; 会话 aac565c5。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
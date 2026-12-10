---
audit_status: valid
last_checked: 2026-11-27T01:49:07+08:00
verdict_note: 苏州市房地产监测V3 contract/index.vue 真实源码含 s16-main__title，与预售合同标题布局偏好描述一致。
---

- 倾向将预售合同标题从左侧目录（`s16-side`）移到右侧操作栏左侧。
- 在 `src/views/contract/index.vue` 中移除 `s16-side` 标题，并在 `s16-main__bar` 内添加 `s16-main__title` 与 `s16-main__actions`。
- 在 `sz-contract.scss` 中设置左右布局并隐藏 `OperationBtnGroup` 的 `.page-title` 以防重复；在 `SzNav.vue` 中为目录区增加留白。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "contract_title_layout",
  "source_extraction_id": "bcc5eb16dfe3422e81daada6b8ca98b0",
  "version": 1,
  "memory_type": "preferences"
}
-->
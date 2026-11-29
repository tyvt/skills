---
audit_status: valid
last_checked: 2026-11-29T20:23:13+08:00
verdict_note: supervision/bank/jgwd/detail.vue 中 HeadTitle/contentInfo/操作人 均命中，描述与代码一致。
---
- 在 supervision/bank/jgwd/detail.vue 中，在基本信息部分上方引入 @/components/HeadTitle/index.vue 以显示操作人和操作时间。
- 移除 DetailTemplate 的 contentInfo 底部的重复字段，以避免重复。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
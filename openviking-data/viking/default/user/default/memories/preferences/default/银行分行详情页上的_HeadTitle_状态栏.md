---
audit_status: valid
last_checked: 2026-11-28T12:46:00+08:00
verdict_note: 命中 supervision/bank/jgwd/detail.vue 与 HeadTitle 引入，银行分行详情页状态栏属实。
---
- 在 supervision/bank/jgwd/detail.vue 中，在基本信息部分上方引入 @/components/HeadTitle/index.vue 以显示操作人和操作时间。
- 移除 DetailTemplate 的 contentInfo 底部的重复字段，以避免重复。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
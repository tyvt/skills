---
audit_status: valid
last_checked: 2026-11-27T00:18:06+08:00
verdict_note: 太仓G/太仓物管 zhi1-web-admin/.../repairFunds/refund/ 下 detail.vue-445、components 命中 CommonTable，退款目录清理涉及组件属实。
---

- 清理退款目录（zhi1-web-admin 的 repairFunds/refund）时，移除未使用的 props/listeners 和重复的生命周期钩子，同时保持功能不变。
- 将组件名重命名为 CommonTable，统一由 mounted 触发 getQuery()，并让 listMixins 调用 init() 而非重复的 created()。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "refund_cleanup_style",
  "source_extraction_id": "c6aab03deb074150a75444d7267d5fee",
  "version": 1,
  "memory_type": "preferences"
}
-->
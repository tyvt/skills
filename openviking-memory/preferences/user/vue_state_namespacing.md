---
audit_status: invalid
last_checked: 2026-11-28T21:53:02+08:00
verdict_note: 关键标记 shouldLoadSelectOptions、mapState('user') 在苏住房G/园区物管2.0/产品2.0 真实源码均无命中，仅 state.user.terminalType 通用命中，无法证明该具体修复。
---
- When the `user` Vuex module is not namespaced, avoid `mapState('user', ['terminalType'])` (reads undefined); use `mapState({ terminalType: state => state.user.terminalType })` instead.
- Control `loadSelectOptions` via a `shouldLoadSelectOptions` watcher that clears `projectOptions`/`agencyOptions` and keeps only a lightweight guard inside `loadSelectOptions`.

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "vue_state_namespacing",
  "source_extraction_id": "e200e187630443f8843d3946fdef9396",
  "version": 1,
  "memory_type": "preferences"
}
-->
---
audit_status: valid
last_checked: 2026-11-29T19:17:00+08:00
verdict_note: ZsSubmit/index.vue以getSubmitApi(route.meta,...)生成submitApi并post，约定式生成与记忆一致
---
- 不要显式配置 `submitApi`；`getSubmitApi` 按照约定正确地拼接了路径 `/autonomy/ownerCommitteeLog/submit`。
- `submitApi` 的生成逻辑是正确的；避免基于先前错误判断的冗余调整或配置。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
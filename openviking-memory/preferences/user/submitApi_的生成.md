---
audit_status: invalid
last_checked: 2026-11-28T23:27:02+08:00
verdict_note: ownerCommitteeLog/submit 真实代码 n=0；getSubmitApi 命中仅后端Java getter，非所述前端拼接逻辑，无法证明。
---
- 不要显式配置 `submitApi`；`getSubmitApi` 按照约定正确地拼接了路径 `/autonomy/ownerCommitteeLog/submit`。
- `submitApi` 的生成逻辑是正确的；避免基于先前错误判断的冗余调整或配置。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
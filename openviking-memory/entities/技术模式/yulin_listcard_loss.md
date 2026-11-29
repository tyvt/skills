---
audit_status: valid
last_checked: 2026-11-29T09:01:18+08:00
verdict_note: 实机核对：符号「syncObligee/index.vue」在 产品2.0 等真实代码命中(2处)，与记忆描述一致
---
# Yulin 分支合并在 4 个页面中丢失了 list-card 层
基础分支 `develop/v2.6.2` 已经存在不带 `list-card` 的 `syncObligee/index.vue`；Yulin 自定义分支的合并额外丢失了 4 个页面的 `list-card` 层。

## 问题根因
- 基础分支 `develop/v2.6.2` 已经存在不带 `list-card` 的 `syncObligee/index.vue`
- 分支 `develop/v

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "yulin_listcard_loss",
  "source_extraction_id": "1f13dccd594c4d2ea1f0df489b324a34",
  "version": 1,
  "memory_type": "entities"
}
-->
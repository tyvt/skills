---
decision_id: -/zhi2-web-admin-bc8c37bc-config
source_repo: 门户/zhi2-web-admin
commit_sha: bc8c37bc024f2d945e527aeef00d199d481a9b0f
created: 2026-10-13
dedup_key: config:b25afec41dd7d0bb
memory_type: config
---

# feat(home): align secondHandHouseTrade section steps with design



Per design screenshot: 5 steps ordered 经纪机构管理 → 经纪服务合同 →
房源核验 → 合同网签 → 资金托管; drop 网签资格管理 from the default
section steps (icon lookup for the code kept for API-configured menus).

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
---
decision_id: estate-manage/data-property-99112c93
source_repo: estate-manage/data-property
commit_sha: 99112c934a05aa1548277a4fc6ecc8a14ec742cb
created: 2026-02-04
dedup_key: 25c780f7e1082bb8
---

# fix(feeCustomTypeGrp): 修复支付模式默认值设置逻辑



- 修正了概算未设置时支付模式的默认值赋值逻辑
- 将原来为null的情况改为默认使用公有支付模式
- 确保支付模式Y字段在概算为空时正确设置为公有模式


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
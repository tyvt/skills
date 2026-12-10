---
decision_id: -2-0/zhi2-web-admin-f9e9b279
source_repo: 产品2.0/zhi2-web-admin
commit_sha: f9e9b2799dc96d9c71a22e51a9e2b36b91035735
created: 2026-01-23
dedup_key: e765a731ec593c09
---

# fix(property): 将费用标准详情中的字段类型从tag改为text

决策背景：命中决策信号 改为。

当chargeWay不等于2时，该字段应显示为文本输入而非标签，以保持表单一致性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
---
decision_id: -2-0/zhi2-web-admin-b080d3a2
source_repo: 产品2.0/zhi2-web-admin
commit_sha: b080d3a24bd677d430f628b33743ce9a0cd83d6a
created: 2026-03-12
dedup_key: de0724a1784ab9f8
---

# fix(feeShareTable): 修复空值汇总显示问题，默认显示'0.00'



当汇总字段为空值时，原先显示为空字符串，现统一改为显示'0.00'以保持一致性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
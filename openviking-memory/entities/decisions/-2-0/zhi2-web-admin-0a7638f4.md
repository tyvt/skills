---
decision_id: -2-0/zhi2-web-admin-0a7638f4
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 0a7638f4fbf5ebd7a77755ec823079b1f76defd4
created: 2026-01-28
dedup_key: 06347dd2518b13da
---

# fix(companyReport): 修复信用评分汇总显示问题



将tableData3.averScore改为tableData3[0].averScore以正确获取平均分数据

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
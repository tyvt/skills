---
decision_id: -/zhi2-web-admin-d7be48e3-config
source_repo: 淮安物管/zhi2-web-admin
commit_sha: d7be48e3356dd44986c000b90e381f78260ff3fa
created: 2026-01-28
dedup_key: config:a85dab7238350432
memory_type: config
---

# feat(companyReport): 在表格列头添加分值提示并优化合计计算逻辑



在"企业基本信息"和"良好信息"表格列头添加封顶分值提示图标
修复合计行计算逻辑，直接从数据中获取总分值
优化空数据情况下的处理，避免显示NaN

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
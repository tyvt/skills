---
decision_id: -2-0/zhi2-web-admin-c5507601-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: c550760143ce8f5da3371869ff6bff551d2f94b0
created: 2026-01-15
dedup_key: bug_fix:99ef6cded673efe5
memory_type: bug_fix
---

# fix(companyReport): 修复承诺函表格前两项数据缺少验证字段的问题



修改getCommitmentLetter方法，在获取数据时为前两项添加空验证字段，确保表格数据格式统一

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
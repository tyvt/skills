---
decision_id: -2-0/zhi2-web-admin-2d154d0e-bug_fix
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: 2d154d0e3d222bd1105d513ccacf0c45036998d1
created: 2026-01-08
dedup_key: bug_fix:c78e3231ac0d2768
memory_type: bug_fix
---

# fix: 移除物业服务项目的表单验证规则



移除creditChangeDeclaration和creditDeclarationComponents中complexName的必填验证规则，该字段不再需要强制验证

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
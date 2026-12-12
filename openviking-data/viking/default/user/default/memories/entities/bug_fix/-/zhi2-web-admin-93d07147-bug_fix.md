---
decision_id: -/zhi2-web-admin-93d07147-bug_fix
source_repo: 江阴公共收益/zhi2-web-admin
commit_sha: 93d07147bb3b440184ec1c8f24aa1348aeb55a1d
created: 2026-02-26
dedup_key: bug_fix:b6b74a2b11ca1e96
memory_type: bug_fix
---

# fix: 移除项目排除列表检查逻辑



简化rollup外部依赖检查逻辑，直接返回false以忽略排除列表检查

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
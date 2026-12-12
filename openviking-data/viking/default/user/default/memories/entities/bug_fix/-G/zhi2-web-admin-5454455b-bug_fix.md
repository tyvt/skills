---
decision_id: -G/zhi2-web-admin-5454455b-bug_fix
source_repo: 无锡市区G/zhi2-web-admin
commit_sha: 5454455b351e5f4f05989fefdb51afc1f358b497
created: 2026-07-22
dedup_key: bug_fix:23982c60dce85c23
memory_type: bug_fix
---

# fix: B端公共设施设备维护自动带入已选物业管理区域



B/G分离后隐藏了左侧区域选择器，但未从全局项目上下文同步 complexId，导致新增时仍提示请选择物业管理区域。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
# 记录 Refactor building detail forms to replace project selection with land plot selection（记录）

---
decision_id: -/zhi2-web-admin-7326d980
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: 7326d980705f8b2c926463fd3c6ebe0ec63e7d6d
created: 2026-06-22
dedup_key: 952863621c9fd5b3
---

# Refactor building detail forms to replace project selection with land plot selection



- Updated form fields to replace "开发项目" (Project Name) with "宗地号(地号)" (Land Plot Code) in both building and building change detail views.
- Adjusted validation rules to ensure "宗地号(地号)" is required.
- Modified dialog functions to open land plot selection instead of project selection.
- Removed unused fields and related code for project handling to streamline the form structure.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
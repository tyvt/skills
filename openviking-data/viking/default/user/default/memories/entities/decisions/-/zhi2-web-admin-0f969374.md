# 记录 Refactor user display logic and update form fields for land plot management（记录）

---
decision_id: -/zhi2-web-admin-0f969374
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: 0f969374d4b58711ec81b7f53a102e95a73a4f74
created: 2026-06-23
dedup_key: 48edeee581ef5d3c
---

# Refactor user display logic and update form fields for land plot management



- Replaced instances of `nickName` with `displayNickName` in various components to enhance user display consistency.
- Updated form fields across multiple views to replace "项目名称" (Project Name) with "宗地号(地号)" (Land Plot Code), ensuring accurate labeling and user guidance.
- Adjusted validation rules to require "宗地号(地号)" in relevant forms, improving data integrity.
- Enhanced dialog functions to facilitate land plot selection instead of project selection, streamlining user interactions.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
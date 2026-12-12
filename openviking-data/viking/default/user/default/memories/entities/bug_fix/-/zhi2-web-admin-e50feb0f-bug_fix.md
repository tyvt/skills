---
decision_id: -/zhi2-web-admin-e50feb0f-bug_fix
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: e50feb0fa3ef7d1c2719b3d4e76ef07ebc813100
created: 2026-09-10
dedup_key: bug_fix:47d48f83c65dc3d4
memory_type: bug_fix
---

# fix(detail.vue): update candidate table visibility logic based on formMode and business conditions



Refactored the condition for displaying the CandidateTable in detail.vue to use a computed property, showCandidateTable, which determines visibility based on formMode and specific business type conditions, enhancing code clarity and functionality.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
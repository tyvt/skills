---
decision_id: -G/zhi2-web-admin-380f11ba-config
source_repo: 泰兴G/zhi2-web-admin
commit_sha: 380f11bac6042595091c05c9dd3147d5f8ae4ae4
created: 2026-05-21
dedup_key: config:ece13d9366822f3c
memory_type: config
---

# refactor(zs-table): add summary support and enhance styling



- Introduced a new class 'zs-table-container--with-summary' to conditionally style the table when a summary is displayed.
- Updated the 'containerClasses' method to include the new summary class based on the summary visibility state.
- Enhanced styles in index.scss to apply a bottom border to the table when the summary is present.
- Adjusted the resourcesLeaseContractFiling view to support the new summary feature and improved column width for better layout.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
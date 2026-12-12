---
decision_id: -G/zhi2-web-admin-04f206ee-config
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: 04f206ee8f514687fa0da842ea1c355c1620d306
created: 2026-08-03
dedup_key: config:470cb8148597b8d8
memory_type: config
---

# feat(complexProperty): refactor property detail view and introduce new components



- Updated the property detail view to replace the rangeTable with complexRangeTabs for better organization of building and house property information.
- Introduced complexRangeTabs component to manage tabbed navigation between building and house property views.
- Enhanced ListOperationButtonContainer to conditionally apply styles based on the presence of a title.
- Added housePropertyTable and housePropertyObligeeDialog components for improved data handling and user interaction.
- Refactored rangeTable to support embedded usage and adjusted its layout accordingly.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
---
decision_id: -G/zhi1-web-admin-0ae4ef90-bug_root_cause
source_repo: 太仓G/zhi1-web-admin
commit_sha: 0ae4ef90095298957c3c983015b41a1e54505e71
created: 2026-07-30
dedup_key: bug_root_cause:1d228bcda337ec9c
memory_type: bug_root_cause
changed_files: .../components/DecisionRangeTable.vue,src/views/estate/generalDecision/detail.vue,src/views/estate/maintainDecision/detail.vue,src/views/estate/ownerDecision/detail.vue
---

# refactor(DecisionRangeTable.vue, detail.vue): improve table selection logic and data handling



- Updated `DecisionRangeTable.vue` to introduce a new `rowSelectable` method for enhanced row selection logic based on edit permissions and voting state.
- Modified the `getList` method to handle potential null responses more gracefully, ensuring the table data is always an array and total count defaults to zero.
- Enhanced `detail.vue` to streamline the handling of tab changes, ensuring the decision range table is properly refreshed and laid out after changes, improving overall user experience.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
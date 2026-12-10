---
decision_id: -/zhi2-web-admin-97f12cbf-bug_root_cause
source_repo: 园区公共收益/zhi2-web-admin
提交_sha: 97f12cbf7d050284c774356abf35b49c4e06467b
created: 2026-09-11
dedup_key: bug_root_cause:5d61d92d2b65fbc1
memory_type: bug_root_cause
changed_files: src/components/zs-table/zs-table.vue,.../components/projectNameExampleDialog.vue
---

# feat(zs-table): implement resyncTableLayout method for improved layout synchronization（记录）



Added a new method, resyncTableLayout, to the zs-table component to address layout synchronization issues caused by element-ui's observer behavior. This method ensures that the table layout is correctly updated after data changes or when the container height is adjusted, preventing misalignment of fixed columns and summary rows. Additionally, updated relevant computed properties and lifecycle hooks to call this method as needed for better layout consistency.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
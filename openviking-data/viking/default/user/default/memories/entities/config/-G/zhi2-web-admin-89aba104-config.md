---
decision_id: -G/zhi2-web-admin-89aba104-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 89aba10460f7b46c2bad5dc0e146c2bf02322fac
created: 2026-08-21
dedup_key: config:c9908aef27d78775
memory_type: config
---

# refactor(advancedQuery): streamline operator configurations for SELECT_MULTI value types



- Updated operator configurations for SELECT_MULTI value types in `advancedQueryCore.js`, `companyReferFieldConfig.js`, and `complexFieldConfig.js` to only include OPERATOR.IN and OPERATOR.NOT_IN.
- Removed redundant operator handling logic in `createFieldConfig` to simplify operator retrieval based on field metadata.
- Enhanced consistency across field configurations by utilizing shared constants for operator types.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
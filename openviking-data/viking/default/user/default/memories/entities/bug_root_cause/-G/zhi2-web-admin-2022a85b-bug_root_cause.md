---
decision_id: -G/zhi2-web-admin-2022a85b-bug_root_cause
source_repo: 苏住房G/zhi2-web-admin
提交_sha: 2022a85b5c7f6fd89476e118ad9133587f384db7
created: 2026-09-16
dedup_key: bug_root_cause:d68bf9c55c8b3002
memory_type: bug_root_cause
changed_files: src/utils/ruoyi.js
---

# fix(ruoyi): update todo task navigation to handle missing dataId gracefully（记录）



- Modified the `resolveTodoTaskNavigation` function to include `detailId` as a fallback for `dataId`.
- Enhanced error handling in navigation to display an error message when the business key is missing, improving user feedback and robustness.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
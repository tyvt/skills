---
decision_id: -G/zhi2-web-admin-a78d1dee-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: a78d1dee31a9283dced05cc64d22d32d1ab3a382
created: 2026-08-04
dedup_key: config:3ad84f7280094412
memory_type: config
---

# feat(bulkImportDialog): add fee mode selection and update validation logic



- Introduced a new fee mode selection field in the bulk import dialog, enhancing user input options.
- Updated validation to ensure fee mode is selected alongside complex and declare year before proceeding.
- Modified alert messages to reflect the new fee mode requirement for clarity.
- Adjusted API calls to include fee mode in template retrieval and submission processes.
- Refactored feeBindScopeTable to use updated fee type dictionary for improved data accuracy.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
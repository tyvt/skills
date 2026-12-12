---
decision_id: -/zhi2-web-admin-bb6309ce-config
source_repo: 宜兴公共收益/zhi2-web-admin
commit_sha: bb6309ce89e9b4d4a00ed30eb26966d822a17776
created: 2026-04-09
dedup_key: config:e2daa7c86fa9dc55
memory_type: config
---

# refactor(bulkImportDialog): simplify API request headers for file upload



Removed the explicit 'Content-Type' header from the file upload request in the bulkImportDialog component, allowing the browser to set it automatically based on the FormData object.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
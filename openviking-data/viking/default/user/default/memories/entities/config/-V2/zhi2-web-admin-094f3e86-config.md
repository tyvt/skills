---
decision_id: -V2/zhi2-web-admin-094f3e86-config
source_repo: 无锡锡山V2/zhi2-web-admin
commit_sha: 094f3e862b46cfb2d16b4d071b8dc2602f00e8d1
created: 2026-07-16
dedup_key: config:4ee63f4fae7b8b3b
memory_type: config
---

# feat: Add downloadBlobFileWithCheck function for enhanced blob file handling



- Introduced `downloadBlobFileWithCheck` to validate blob responses before downloading.
- Updated error handling in `HttpRequest` to parse JSON error messages from blob responses.
- Refactored import component to utilize the new download function for improved user feedback on download failures.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
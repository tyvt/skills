---
decision_id: -C/zhi2-mobile-shimin-74241b36-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: 74241b362d9f36b4a938943d2634a7860bc6aa96
created: 2026-07-03
dedup_key: config:3f61b90c11666a28
memory_type: config
---

# feat: Simplify file upload handling in API



- Removed redundant headers in appendixFileUpload function for cleaner code.
- Introduced buildUploadGatewayHeader function to streamline header construction for file uploads.
- Updated request interceptor to handle file uploads more effectively, including appending file blobs directly to FormData.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
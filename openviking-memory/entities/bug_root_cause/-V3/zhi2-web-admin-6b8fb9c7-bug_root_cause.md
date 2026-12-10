---
decision_id: -V3/zhi2-web-admin-6b8fb9c7-bug_root_cause
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 6b8fb9c710d8c2499ace37344e0bf7fc9126999c
created: 2026-09-07
dedup_key: bug_root_cause:c16c15ebb0683a8c
memory_type: bug_root_cause
changed_files: src/utils/request.js
---

# refactor: enhance logging for crypto exchange responses



- Renamed the logDecryptedResponse function to logCryptoExchange for clarity.
- Updated logging to include both response data and request payload when crypto is enabled.
- Ensured the original request data is stored in the config before encryption for better traceability.
- Adjusted response handling to utilize the new logging function for both SM4 and expand encrypted responses.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
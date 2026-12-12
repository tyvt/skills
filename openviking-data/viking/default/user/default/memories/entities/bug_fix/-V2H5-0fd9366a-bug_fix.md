---
decision_id: -V2H5-0fd9366a-bug_fix
source_repo: 园区V2H5
commit_sha: 0fd9366a4c2686b0616738748854028ce534916d
created: 2026-08-05
dedup_key: bug_fix:624f3a5cfcfd7620
memory_type: bug_fix
---

# feat: enhance Lingxi functionality with onShow support and auth code handling



- Added initLingxiOnShow function to handle H5 webview scenarios.
- Introduced getAuthCode utility to extract auth codes from URLs.
- Updated handleLingxiHouseBind to prevent processing of duplicate auth codes.
- Improved logging for better debugging of Lingxi binding processes.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
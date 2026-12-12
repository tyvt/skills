---
decision_id: -G/zhi2-web-admin-0b428d61-config
source_repo: 保障房G/zhi2-web-admin
commit_sha: 0b428d611dcdb4b7f7f2071fac2a270f3db2fa1a
created: 2026-08-17
dedup_key: config:404db040ec1e68ca
memory_type: config
---

# refactor: enhance Tencent map integration with dynamic proxy configuration



Updated the Vite configuration to include secure proxy paths for Tencent map services, allowing for dynamic key injection. Refactored map utility functions to utilize these new paths, removing hardcoded keys from components and improving security and maintainability. Adjusted related components to ensure compatibility with the new API structure.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
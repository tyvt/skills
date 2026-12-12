---
decision_id: -/zhi2-web-admin-cf898c74-config
source_repo: 门户/zhi2-web-admin
commit_sha: cf898c74a7351a0339ee222db0ceaf44a5384115
created: 2026-10-16
dedup_key: config:34dfdced0876a276
memory_type: config
---

# feat(app): enhance platform configuration with default registration URL handling



- Added logic to set a default registration URL if none is provided in the platform configuration.
- Updated the login view to utilize the default registration URL when the platform configuration's registerUrl is empty or null.
- Removed redundant error handling for missing registration URL in the registration redirection method.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
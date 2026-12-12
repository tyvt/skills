---
decision_id: -G/zhi2-web-admin-29ab1c3e-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 29ab1c3e73c97979ef8bbcc3e69465d653a524f8
created: 2026-08-18
dedup_key: config:03778a901a4552fe
memory_type: config
---

# feat(passwordReset): introduce FORCE_RESET_PASSWORD_ENABLED flag to control password reset behavior



- Added a configuration flag to enable or disable forced password resets.
- Updated user state management to respect the new flag, preventing unnecessary state changes when disabled.
- Adjusted utility functions to check the flag before determining reset requirements, improving flexibility in password management.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
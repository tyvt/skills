---
decision_id: -C/zhi2-mobile-shimin-a1183b04-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: a1183b047e7af994966c1ae2a32950a3ff33cff4
created: 2026-07-15
dedup_key: config:4231de9a523fb9e8
memory_type: config
---

# refactor: Standardize desensitize flag usage across API calls



- Updated API requests in autonomy.js and user.js to use 'zs-desensitize-flag' for consistency.
- Enhanced gateway.js to accommodate multiple variations of the desensitize flag, ensuring robust header handling.
- Improved code clarity and maintainability by unifying the desensitize flag naming convention.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
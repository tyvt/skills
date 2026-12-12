---
decision_id: -G/zhi1-web-admin-7f0b622a-bug_fix
source_repo: 太仓G/zhi1-web-admin
commit_sha: 7f0b622a4b9b07b2af58085f40554a218974899b
created: 2026-08-04
dedup_key: bug_fix:099718f758177cbd
memory_type: bug_fix
---

# refactor(money.js, config.js, detail.vue, index.vue): enhance permission handling and button visibility



- Updated `money.js` to safely destructure `value` to prevent potential errors.
- Introduced legacy permission handling in `config.js` to support both new and old permission prefixes.
- Refactored `detail.vue` to utilize computed properties for permission checks, improving clarity and maintainability of button visibility logic.
- Updated `index.vue` to replace hardcoded permission checks with dynamic permission keys, ensuring consistency across the application.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
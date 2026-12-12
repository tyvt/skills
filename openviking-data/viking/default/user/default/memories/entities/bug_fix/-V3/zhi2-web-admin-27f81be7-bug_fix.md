---
decision_id: -V3/zhi2-web-admin-27f81be7-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 27f81be70b8bd57dfaca0be87fb9b79e5c8548af
created: 2026-09-21
dedup_key: bug_fix:8d4a3dd98fb0014a
memory_type: bug_fix
---

# feat: enhance linting and validation scripts, update package.json and versioning



- Updated the `lint` script in package.json to include additional checks for Vue options and dialog picker suffix.
- Added new validation scripts: `check-dialog-picker-suffix-icon.mjs` to enforce suffix-icon usage in dialog inputs, and `check-vue-option-shorthand.mjs` to prevent shorthand usage in Vue Options API.
- Updated `version.json` with the latest build time and git hash.
- Refactored `location-cascader.vue` and `zs-date-picker.vue` components for improved functionality and styling consistency.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
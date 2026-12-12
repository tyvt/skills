---
decision_id: -G/zhi2-web-admin-57b01396-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 57b01396386ef39b1d70084f76811056228811df
created: 2026-09-15
dedup_key: config:da0e5ee9b865e479
memory_type: config
---

# feat(zs-import): add silent success option for import notifications



- Introduced a new `silentSuccess` prop to control the display of success messages after file imports.
- Updated success handling logic to conditionally show messages based on the `silentSuccess` prop.
- Enhanced user experience by allowing silent imports without notifications when desired.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
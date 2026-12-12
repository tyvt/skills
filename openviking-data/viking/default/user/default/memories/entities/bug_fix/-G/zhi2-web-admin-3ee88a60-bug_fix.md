---
decision_id: -G/zhi2-web-admin-3ee88a60-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 3ee88a6018bd1f16d42560fdda32fbbbbdca1975
created: 2026-08-21
dedup_key: bug_fix:bce51bcab826d9b0
memory_type: bug_fix
---

# fix(feeStandardStats): update payload structure for detail dialog



- Renamed `dimensionValue` to `rowLabel` for clarity in the payload.
- Added conditional `groupMode` property based on `dimensionType` to enhance data handling in the detail dialog.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
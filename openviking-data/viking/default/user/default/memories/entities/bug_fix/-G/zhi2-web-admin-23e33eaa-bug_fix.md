---
decision_id: -G/zhi2-web-admin-23e33eaa-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 23e33eaa793dd87f8e3a03293d8a6d235f1e55a2
created: 2026-08-21
dedup_key: bug_fix:2c8444eeda22c625
memory_type: bug_fix
---

# fix(zs-advanced-query): update getNumberDot method to exclude creditScore from zero decimal condition



- Modified the getNumberDot method to remove 'creditScore' from the list of fields that return 0 decimal places, ensuring consistent formatting for relevant fields.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
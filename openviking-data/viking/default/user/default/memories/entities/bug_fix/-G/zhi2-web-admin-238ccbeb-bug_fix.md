---
decision_id: -G/zhi2-web-admin-238ccbeb-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 238ccbebc9c89927e67f98701adefc5eb7e49c4d
created: 2026-08-03
dedup_key: bug_fix:2fc887cf9958e272
memory_type: bug_fix
---

# fix(housePropertyObligeeDialog): update API endpoint to use decrypted house obligee list retrieval



- Changed the API call from `/property/houseObligee/listByHouseId/${this.houseId}` to `/property/houseObligee/listDecryptByHouseId/${this.houseId}` for improved data security and accuracy.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
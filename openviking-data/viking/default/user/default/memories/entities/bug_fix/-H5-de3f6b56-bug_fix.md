---
decision_id: -H5-de3f6b56-bug_fix
source_repo: 江阴H5
commit_sha: de3f6b56cdb08c75eda8cb604ee43045a4f59f2b
created: 2026-03-05
dedup_key: bug_fix:58e8a2c0d700fa7f
memory_type: bug_fix
---

# fix(login): 修复token保存逻辑以直接使用accessToken



在performThirdPartyLogin函数中，更新token保存逻辑，直接将result.data作为token，确保登录流程的正确性。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
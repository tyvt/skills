---
decision_id: -H5-1a1e50e0-bug_fix
source_repo: 江阴H5
commit_sha: 1a1e50e0838f342aaf6e0ebfa03148c65d5b293b
created: 2026-03-05
dedup_key: bug_fix:21ec808efef523f4
memory_type: bug_fix
---

# fix(login): 兼容处理sign_type与signType字段



在performThirdPartyLogin函数中，更新请求数据结构以同时支持sign_type和signType字段，确保与第三方接口的兼容性。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
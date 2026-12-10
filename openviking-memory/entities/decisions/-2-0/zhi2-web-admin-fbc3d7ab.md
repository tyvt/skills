---
decision_id: -2-0/zhi2-web-admin-fbc3d7ab
source_repo: 产品2.0/zhi2-web-admin
commit_sha: fbc3d7abe8365235787eed9f7da4d1106ae84f7d
created: 2026-03-02
dedup_key: de08ef940b531a2b
---

# fix(权限检查): 将checkPermission参数改为数组形式以支持多权限检查

决策背景：命中决策信号 改为。

修改checkPermission调用方式，从字符串参数改为数组参数，使其能够支持多权限检查的场景

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
---
decision_id: -V3/zhi2-web-admin-c74a2893
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: c74a2893fe36c1946f0a73679e21dcb4ed97c788
created: 2026-11-06
dedup_key: 8894feebdb48d3a1
---

# fix(appendix): getList 签名变更时链式等待，避免 prefill 早于新列表 (#6306)



- AnnexUpload: 并发刷新时旧 promise 不再直接返回，finally 后递归 getList
- AppendixPackageSection: validateRequired 前幂等 applyPrefill

禅道: http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6306

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
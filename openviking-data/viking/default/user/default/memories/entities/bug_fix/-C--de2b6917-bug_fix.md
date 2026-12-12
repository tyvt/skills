---
decision_id: -C--de2b6917-bug_fix
source_repo: 苏住房防汛C端
commit_sha: de2b69170d53a0d39332be6df605bb474dbc6d67
created: 2026-11-18
dedup_key: bug_fix:8c6d29479ade06aa
memory_type: bug_fix
source_issue: 6773
---

# fix(history): 修复历史记录滑动时加载圈一直转圈 (bug6773)



陈旧请求分支未结束 z-paging loading 导致转圈不停；统一在陈旧/异常分支调用自身实例 complete 释放 loading，完成时锁定发起请求的实例引用避免误复位新页签。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
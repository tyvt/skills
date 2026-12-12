---
decision_id: -V3/zhi2-web-admin-e106931d-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: e106931ddbcfefa63b8d59d6740b7fc97834aae2
created: 2026-10-31
dedup_key: bug_fix:b5f67705f156a968
memory_type: bug_fix
---

# fix(flowable): 待办业务类型远程搜索绑定 remote-method



禅道 #5980：搜索区 el-select 使用 remote 时须传 remote-method，
原 remoteMethod 未生效导致输入关键词本地过滤为空显示无数据。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
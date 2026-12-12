---
decision_id: -V3/zhi2-web-admin-d27e1b95-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: d27e1b95d02b80bab396f141996dd6bbdc4db102
created: 2026-10-30
dedup_key: bug_fix:03d74a6466dd3750
memory_type: bug_fix
---

# fix(register): 法定代表人口径管理员联系电话跟随法人且不可修改



- 管理员类型为法定代表人时，管理员联系电话随法人同步并禁用编辑；切受托人时放开编辑并清空

- 补充 e2e 断言：法人电话禁用、受托人电话可编辑且为空

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
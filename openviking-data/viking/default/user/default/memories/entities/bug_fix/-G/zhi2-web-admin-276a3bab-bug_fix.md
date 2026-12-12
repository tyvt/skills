---
decision_id: -G/zhi2-web-admin-276a3bab-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 276a3babda3a80da1dd91a47034d78f6d6990891
created: 2026-11-20
dedup_key: bug_fix:51310256bd512059
memory_type: bug_fix
source_issue: 6801
---

# bug 6801 工单状态常量随字典调整：4=已评价、6=已完成



ORDER_STATUS 的 CLOSED->EVALUATED、PENDING_EVALUATE->COMPLETED，与后端 OrderStatus 及字典保持一致。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
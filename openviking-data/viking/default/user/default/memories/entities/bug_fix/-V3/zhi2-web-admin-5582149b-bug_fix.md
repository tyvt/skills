---
decision_id: -V3/zhi2-web-admin-5582149b-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 5582149bead183112caa72dbe518ba07a26bd5e6
created: 2026-11-03
dedup_key: bug_fix:e8e15d49ea7cb988
memory_type: bug_fix
source_issue: 6070
---

# fix(styles): 修复测绘成果变更详情涉及房屋分页控件被右侧裁切 (bug #6070)



Headline 内分页子表在宽表(14 列)下会把 .sub-container 撑得超过 .collapse-content，
而 .detail-container 的 overflow-x:hidden 会裁掉右侧分页控件。限定子表容器在详情页
宽度内并自身横向滚动，使分页栏始终完整可见。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
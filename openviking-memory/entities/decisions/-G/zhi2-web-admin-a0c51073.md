---
decision_id: -G/zhi2-web-admin-a0c51073
source_repo: 榆林G/zhi2-web-admin
commit_sha: a0c510735e68760588bd765f3ca67bdf6fd2a1d4
created: 2026-11-20
dedup_key: bbf3c87ca8c64c22
---

# bug 6801 【苏住房/榆林】针对工单来源为PC后台新增的工单，在点击完成按钮后，单据标记的状态要到已完成 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6801



1. ORDER_STATUS 常量随字典调整：CLOSED->EVALUATED(4)、PENDING_EVALUATE->COMPLETED(6)。
2. 工单预警/房屋工单状态映射同步为 4=已评价、6=已完成。
3. 状态标签配色对调：绿色留给办结态 6，已评价(4) 改为灰/紫。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
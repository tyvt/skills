# 禅道task工单回写
禅道 task 工单回写必须完成、填工时并指派创建人，不能只留一条 commented 备注。

## 回写要求
- 用户明确要求 task 回写不能只留一条 `commented` 备注，必须完成 + 填工时 + 指派创建人三要素。
- `zentao-resolve.mjs` 全程 `zt_bug`/`objectType='bug'`，只支持 bug、不能回写 task；task 走独立事务 SQL（附录 A）或新建专用脚本（属代码改动，需 plan_review + 人工确认）。
- 新禅道 MariaDB/MySQL 查列用 `information_schema.COLUMNS`（无 ALL_TAB_COLUMNS）；`zt_task` 共 61 列。完成=`status='done'`（真实枚举 wait/doing/done/closed/cancel/pause，不是 finished），写 finishedBy/finishedDate、left=0、consumed 已填。
- 填工时：更新 `zt_task.consumed/left/estimate`，明细写 `zt_taskestimate(task,date,left,consumed,account,work,order)`（account=操作人、work=工作内容），动作 recordworkhour；指派 `assignedTo=openedBy`（即便当前相等也显式写）、assignedDate 同步。

## 动作与复核
- `zt_action`（objectType='task'）动作 `finished`/`recordworkhour`/`assigned`，`commented` 不能替代；事务内 UPDATE+INSERT 后 SELECT 复核 status/consumed/left/assignedTo 再 commit。

<!-- MEMORY_FIELDS
{
  "category": "工单规范",
  "name": "禅道task工单回写",
  "source_extraction_id": "6f199277f1164dcaa3e80cbd77a4db83",
  "version": 1,
  "memory_type": "entities"
}
-->
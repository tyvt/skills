# 禅道任务DBX回写
禅道任务 DBX 回写用于任务完成时以独立 SQL 事务同步任务状态、工时和指派动作。

## 任务回写规则
- 任务回写不能只 comment：要完成任务、填工时、指派创建者；`zentao-resolve.mjs` 仅处理 bug（`objectType='bug'`）。
- 任务需独立事务 SQL（附录 A）或需 `plan_review` 与人工确认的专用脚本；提交前 SELECT 复核 `status/consumed/left/assignedTo`。

## 状态与工时
- 任务完成设 `zt_task.status='done'`（枚举 `wait/doing/done/closed/cancel/pause`，不是 `finished`），写 `finishedBy`/`finishedDate`、`left=0`、`consumed`。
- 工时更新 `zt_task.consumed/left/estimate` 与 `zt_taskestimate(task,date,left,consumed,account,work,order)`；`account`=操作者，`work`=内容。
- 指派用 `assignedTo=openedBy` 并同步 `assignedDate`。

## 动作
- `zt_action` 的 `objectType='task'` 动作用 `finished`/`recordworkhour`/`assigned`；commented 不可替代。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zentao_task_writeback",
  "source_extraction_id": "768c9c4f884a4f19af50142263631755",
  "version": 1,
  "memory_type": "entities"
}
-->
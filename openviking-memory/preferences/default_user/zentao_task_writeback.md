- 任务回写视为需要完成、登记工时并指派给创建人；仅有 `commented` 动作并不充分。
- 已完成任务用 `status='done'`，写入 `finishedBy` 和 `finishedDate`，设 `left=0`，并保持 `consumed` 已填写；不要用 `finished`。
- 登记工时通过更新 `zt_task.consumed`、`left` 和 `estimate`，并插入 `zt_taskestimate` 行，带上 `account`、`work`、`date`、`left` 和 `consumed`。
- 把任务指派回 `openedBy`，即使当前已经指派给该人也照样执行，并同步 `assignedDate`。
- 任务不要用 `zentao-resolve.mjs`；使用独立的事务 SQL 流程，或仅在 `plan_review` 与人工确认之后创建专用脚本。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
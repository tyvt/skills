# 摘要
- Treat task writeback as requiring completion, work-hour logging, and assignment to the creator; a `commented` action alone is insufficient.
- Use `status='done'` for completed tasks, write `finishedBy` and `finishedDate`, set `left=0`, and keep `consumed` filled; do not use `finished`.
- Log work hours by updating `zt_task.consumed`, `left`, and `estimate` and inserting `zt_taskestimate` rows with `account`, `work`, `date`, `left`, and `consumed`.
- Assign the task back to `openedBy`, even when it is already assigned that way, and synchronize `assignedDate`.
- Do not use `zentao-resolve.mjs` for tasks; use an independent transaction SQL flow or create a dedicated script only after `plan_review` and human confirmation.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
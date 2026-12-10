# 摘要
# Zentao Task Writeback
Zentao task writeback requires direct transaction SQL or a dedicated script because zentao-resolve.mjs only supports bugs.

## Required Updates
- Task writeback must complete the task, fill work hours, and assign it back to `openedBy`; a `commented` action alone is insufficient.
- Use independent transaction SQL or a dedicated script requiring `plan_review` and human confirmation; zentao-resolve.mjs only supports bugs.
- Set `zt_task.status='done'` (real enum `wait/doing/done/closed/cancel/pause`, not `finished`), write `finishedBy`/`finishedDate`, set `left=0`, and set consumed hours.
- Write `zt_taskestimate(task,date,left,consumed,account,work,order)` with action `recordworkhour`; `account` is the operator and `work` is the work content.
- Explicitly set `assignedTo=openedBy` with `assignedDate` before commit.

## Actions And Verification
- Use `zt_action` objectType `task` actions `finished`, `recordworkhour`, and `assigned`.
- SELECT-verify `status/consumed/left/assignedTo` before commit.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "zentao_task_writeback",
  "source_extraction_id": "606edb3592324417acdd65ab0919ab89",
  "version": 1,
  "memory_type": "entities"
}
-->
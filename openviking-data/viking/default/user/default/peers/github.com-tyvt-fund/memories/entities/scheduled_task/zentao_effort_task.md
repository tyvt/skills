# ZenTao Daily Effort Log Task
A recurring DSH task that completes ZenTao work logs for the previous Shanghai day by converting fixed bugs into tasks and writing effort entries.

## Schedule And Scope
- Title: "每日禅道工时日志生成（bug转任务+工时）"; runs daily at 00:00 Asia/Shanghai and processes D = the previous natural day.
- Writes directly to the new ZenTao database without manual confirmation; old ZenTao database is forbidden; DBX connection is "新禅道" (id `4027e274-2f63-49e6-8a8d-5f25eb1e6c5e`), database `zentao`.
- Core standard was confirmed by the user on 2026-11-25: a day's fixed/resolved bugs by `tiany` must first be converted to ZenTao tasks, then each task must receive effort.
- Work content `work` must be the ZenTao task title (`zt_task.name`); repository/branch/hash/time strings beginning with `提交:` are forbidden.
- Effort rules: a single bug's effort must not be fixed at 0.5h, daily total must not be fixed at 8h, and `consumed` supports only 0.1h precision, so values such as 0.53/0.54/0.55 are forbidden.

## Data Sources And Tables
- Repositories are under `D:\repository` (for example 惠山二期G and 苏住房G); last commit time uses `git log --since=D --until=D+1 --format='%ai'`.
- Relevant tables: `zt_bug` for bugs, `zt_task` for tasks, and `zt_effort` for effort logs (not `zt_taskestimate`).
- Key `zt_bug` columns: `id`, `title`, `toTask`, `project`, `execution`, `module`, `product`, `openedBy`, `resolvedBy`, `resolvedDate`, `status`.
- Key `zt_task` columns: `id`, `fromBug`, `name`, `project`, `execution`, `module`, `openedBy`, `assignedTo`, `status`, `left`, `consumed`.
- Key `zt_effort` columns: `account`, `objectType`, `objectID`, `product`, `project`, `execution`, `work`, `date`, `consumed`, `left`.

## Execution Rules
- Step 1 determines D as the previous calendar day in Asia/Shanghai. Step 2 queries `SELECT id,title,toTask,project,execution,module,product,openedBy,resolvedDate FROM zt_bug WHERE resolvedBy='tiany' AND resolvedDate>=D AND resolvedDate<D+1 AND deleted=0`, ordered by `resolvedDate` ascending.
- Step 3: if `toTask=0`, create a linked `zt_task` using `fromBug=bug.id`, the bug's title/project/execution/module, `openedBy='tiany'`, `assignedTo=bug.openedBy`, `status='closed'`, `version=1`, `vision='rnd'`, `left=0`, `consumed=0`, then write the new task id back to `zt_bug.toTask`.
- Before creating a task, query `SELECT id FROM zt_task WHERE fromBug=bug.id`; reuse an existing task instead of duplicating it.
- Step 4: total work T is 8h minimum; if the last git commit of D is after 18:00, T = 8 + hours after 18:00 (20:00 gives 10h; 17:58 gives 8h); if no commits, T is 8h.
- Step 5: distribute T by resolution-time order across the day's tasks, including bug-converted tasks and other task effort rows, with per-entry adjustments so the total equals T; all `consumed` values must be multiples of 0.1h, so 8h over 15 rows uses ten 0.5h and five 0.6h entries, never 0.53/0.54/0.55.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "scheduled_task",
  "name": "zentao_effort_task",
  "source_extraction_id": "2cc94bbe46c74f3798472ace074812e9",
  "version": 1,
  "memory_type": "entities"
}
-->
# 摘要
于 2026-12-10, the admin_reindex task 04aebe5f for viking://user/default/memories/entities/bug_root_cause was cancelled with error 'manual hop200 lock stuck' after being stuck in running/queued state; the tree remained isLocked=true and reindex still returned CONFLICT.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...None None 0
None None 0
None None 0
None None 0
None None 0
None None 0
None None 0
None None 0
task_id             04aebe5f-40ac-40dd-b068-50627c446903
task_type           admin_reindex
status              cancelled
created_at          1796923855.477332
updated_at          1796923861.5550444
processing_seconds  null
resource_id         viking://user/default/memories/entities/bug_root_cause
meta                {}
stage               cancelled
result              null
error               manual hop200 lock stuck
created_at_iso      2026-12-10T17:30:55.477332+00:00
updated_at_iso      2026-12-10T17:31:01.555044+00:00
...
**user [peer=github.com-tyvt-skills]**: 04aebe5f-40ac-40dd-b068-50627c446903  admin_reindex   cancelled   1796923855.477332  1796923861.5550444  null
      viking://user/default/memories/entities/bug_root_cause
              {}                  cancelled  manual hop200 lock stuck  2026-12-10T17:30:55.477332+00:00  2026-12-10T17:
31:01.555044+00:00
...
**user [peer=github.com-tyvt-skills]**: {"ok":false,"error":{"code":"CONFLICT","message":"URI viking://user/default/memories/entities/bug_root_cause already has a reindex in progress","details":{"uri":"viking://user/default/memories/entities/bug_root_cause"}}}
[exit code: 1]
...
**user [peer=github.com-tyvt-skills]**: 排程接续 hop=198；`bug_root_cause` 树持续 `isLocked=true`，extract/reindex 仍 CONFLICT。
- `ov stat .../bug_root_cause/` → isLocked=true（hop198）。
- 受控重启后 /health ok，锁仍在；Reindex in_progress=1。
1. 清 `bug_root_cause` 持久锁（stat isLocked=false）。
3. `ov reindex .../bug_root_cause/ --mode semantic_and_vectors --wait true`
读本文；ov stat+observer queue；解锁则 extract→reindex→changed_files_ab；仍锁则 hop199≤30s。


<!-- MEMORY_FIELDS
{
  "event_name": "stuck_reindex_cancelled",
  "goal": "Record cancelled reindex task",
  "summary": "On 2026-12-10, the admin_reindex task 04aebe5f for viking://user/default/memories/entities/bug_root_cause was cancelled with error 'manual hop200 lock stuck' after being stuck in running/queued state; the tree remained isLocked=true and reindex still returned CONFLICT.",
  "ranges": "80-84,89-90,150,169-171",
  "source_extraction_id": "7df17988babd4ecfb79a3df9bd0e2f8d",
  "version": 1,
  "memory_type": "events"
}
-->
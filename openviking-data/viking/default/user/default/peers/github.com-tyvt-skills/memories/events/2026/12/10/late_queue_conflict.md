# 摘要
From 2026-12-10 19:26 to 19:28 during hops 31-32, reindex returned CONFLICT/path_busy with Reindex In Progress=1 and Pending about 9000-9011; the first extract entry was interrupted, dry-run written=7 but real write=0, changed_files_ab improved=0, glob moved 18 then 17, and a --uri=viking:// command returned count=0.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...- hop31-32 (2026-12-10 19:26-19:28 local): reindex still CONFLICT (Reindex In Progress=1) and path_busy, Pending ~9000-9011 with In progress 17, extract first entry busy-interrupted, dry-run written=7 but real write 0, changed_files_ab improved=0, glob=18 then 17; a command with --uri=viking:// returned count 0; hop32 handoff was

[...]

sks for eight minutes, and do not run non-dry-run extract;...


<!-- MEMORY_FIELDS
{
  "event_name": "late_queue_conflict",
  "goal": "record late conflict",
  "summary": "From 2026-12-10 19:26 to 19:28 during hops 31-32, reindex returned CONFLICT/path_busy with Reindex In Progress=1 and Pending about 9000-9011; the first extract entry was interrupted, dry-run written=7 but real write=0, changed_files_ab improved=0, glob moved 18 then 17, and a --uri=viking:// command returned count=0.",
  "ranges": "17-18",
  "source_extraction_id": "2df1df898fb649de938f4c47411dc668",
  "version": 1,
  "memory_type": "events"
}
-->
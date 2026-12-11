# 摘要
于 2026-12-10, after openviking-server.exe (PID 30236) was terminated, the viking://user/default/memories/entities/bug_root_cause/ lock persisted (isLocked true, count 1); local .ovlock lock files were located under the OpenViking data directory, and the reindex queue showed 1 task in progress while the overall queue held 7543 tasks.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...zst: io: Connection refused
SUCCESS: The process "openviking-server.exe" with PID 30236 has been terminated.

HEALTH_OK
duration_ms=22479.4947
**user [peer=github.com-tyvt-skills]**: name      bug_root_cause
size      4096
mode      493
modTime   2026-12-10T09:33:00Z
isDir     true
uri       viking://user/default/memories/entities/bug_root_cause
isLocked  true
count     1

|     Queue      | Pending | In Progress | Processed | Requeued | Errors | Total |
|    Reindex     |    0    |      1      |     0     |    0     |   0    |   1   |
|     TOTAL      |  7522   |     19      |     2     |    1     |   0    | 7543  |
**assistant [peer=github.com-tyvt-skills]**: 重启后锁仍在。正在查找本地锁状态并尝试 extract。


<!-- MEMORY_FIELDS
{
  "event_name": "restart_lock_persists",
  "goal": "Confirm post-restart lock",
  "summary": "On 2026-12-10, after openviking-server.exe (PID 30236) was terminated, the viking://user/default/memories/entities/bug_root_cause/ lock persisted (isLocked true, count 1); local .ovlock lock files were located under the OpenViking data directory, and the reindex queue showed 1 task in progress while the overall queue held 7543 tasks.",
  "ranges": "10-15",
  "source_extraction_id": "e67b04a723c746bdb5b78ebfea9eca56",
  "version": 1,
  "memory_type": "events"
}
-->
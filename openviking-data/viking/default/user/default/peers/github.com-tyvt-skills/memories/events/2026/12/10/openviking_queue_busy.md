# 摘要
于 2026-12-10 at 14:17, OpenViking was connected and healthy at http://127.0.0.1:1933 with 8189 pending tasks, 17 in-progress tasks, and 0 errors; Reindex had 1 in-progress task and ContentWrite had 8171 pending tasks, so the assistant reported that the queue was still busy.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: OPENVIKING STATUS

Config
  Active        unknown (Custom)
  Server        http://127.0.0.1:1933
  Config home   ~/.openviking

System
  Status        Connected (Healthy)
  Pending       8189
  In progress   17
  Errors        0

Models
  VLM           auto/hy4flash-free
  Embedding     bge-m3-ov

Components
  Component      Health     摘要
  queue          healthy    8189 pending, 17 running, 0 errors
  vikingdb       healthy    unknown
  models         healthy    VLM + embedding available
  lock           healthy    unknown
  retrieval      healthy    788 queries, 5.8% zero-result rate
  filesystem     healthy    3 mounts, 13.5M ops

Details
  ov status --verbose       Show full component tables
  ov observer queue         Inspect queue details
  ov observer models        Inspect model usage
---
[queue] (healthy)
+----------------+---------+-------------+-----------+----------+--------+-------+
|     Queue      | Pending | In Progress | Processed | Requeued | Errors | Total |
+----------------+---------+-------------+-----------+----------+--------+-------+
|   Embedding    |   18    |      2      |   4299    |    0     |   0    | 4319  |
|    Semantic    |    0    |      3      |     0     |    0     |   0    |   3   |
|  UserDeletion  |    0    |      0      |     0     |    0     |   0    |   0   |
| ExternalParse  |    0    |      0      |     0     |    0     |   0    |   0   |
|  AddResource   |    0    |      2      |     0     |    0     |   0    |   2   |
|    Reindex     |    0    |      1      |     0     |    0     |   0    |   1   |
|  ContentWrite  |  8171   |      8      |   1232    |    0     |   0    | 9411  |
| SessionCommit  |    0    |      1      |   7483    |   7349   |   0    | 7484  |
|  ExternalTask  |    0    |      0      |     0     |    0     |   0    |   0   |
| Semantic-Nodes |  2430   |      8      |    670    |    0     |   0    | 3108  |
|     TOTAL      |  8189   |     17      |   13014   |   7349   |   0    | 21220 |
+----------------+---------+-------------+-----------+----------+--------+-------+
...
**assistant [peer=github.com-tyvt-skills]**: 队列仍忙（Reindex in_progress=1、ContentWrite pending≈8171）。按交接文档写 hop125 并排下一跳。


<!-- MEMORY_FIELDS
{
  "event_name": "openviking_queue_busy",
  "goal": "Record queue status",
  "summary": "On 2026-12-10 at 14:17, OpenViking was connected and healthy at http://127.0.0.1:1933 with 8189 pending tasks, 17 in-progress tasks, and 0 errors; Reindex had 1 in-progress task and ContentWrite had 8171 pending tasks, so the assistant reported that the queue was still busy.",
  "ranges": "54-67,93",
  "source_extraction_id": "1d29ac9b2982425099a920694fd55d5d",
  "version": 1,
  "memory_type": "events"
}
-->
# 摘要
于 2026-12-10, OpenViking was healthy but the queue remained busy: status pending=8460/in_progress=17 and observer TOTAL pending=8458/in_progress=17 with ContentWrite pending=8445/in_progress=8, Reindex in_progress=1, and Semantic-Nodes pending=2518/in_progress=8; extraction was deferred and a hop90 handoff was being prepared.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: OPENVIKING STATUS

Config
  Active        unknown (Custom)
  Server        http://127.0.0.1:1933
  Config home   ~/.openviking

System
  Status        Connected (Healthy)
  Pending       8460
  In progress   17
  Errors        0

Models
  VLM           auto/hy4flash-free
  Embedding     bge-m3-ov

Components
  Component      Health     摘要
  queue          healthy    8460 pending, 17 running, 0 errors
  vikingdb       healthy    unknown
  models         healthy    VLM + embedding available
  lock           healthy    unknown
  retrieval      healthy    752 queries, 6.1% zero-result rate
  filesystem     healthy    3 mounts, 12.9M ops

Details
  ov status --verbose       Show full component tables
  ov observer queue         Inspect queue details
  ov observer models        Inspect model usage
...
**user [peer=github.com-tyvt-skills]**: [queue] (healthy)
+----------------+---------+-------------+-----------+----------+--------+-------+
|     Queue      | Pending | In Progress | Processed | Requeued | Errors | Total |
+----------------+---------+-------------+-----------+----------+--------+-------+
|   Embedding    |   13    |      2      |   3591    |    0     |   0    | 3606  |
|    Semantic    |    0    |      3      |     0     |    0     |   0    |   3   |
|  UserDeletion  |    0    |      0      |     0     |    0     |   0    |   0   |
| ExternalParse  |    0    |      0      |     0     |    0     |   0    |   0   |
|  AddResource   |    0    |      2      |     0     |    0     |   0    |   2   |
|    Reindex     |    0    |      1      |     0     |    0     |   0    |   1   |
|  ContentWrite  |  8445   |      8      |    958    |    0     |   0    | 9411  |
| SessionCommit  |    0    |      1      |   7471    |   7349   |   0    | 7472  |
|  ExternalTask  |    0    |      0      |     0     |    0     |   0    |   0   |
| Semantic-Nodes |  2518   |      8      |    582    |    0     |   0    | 3108  |
|     TOTAL      |  8458   |     17      |   12020   |   7349   |   0    | 20495 |
+----------------+---------+-------------+-----------+----------+--------+-------+
**assistant [peer=github.com-tyvt-skills]**: 队列仍忙（ContentWrite pending≈8445、Reindex in_progress=1），本跳不写 extract；正在写 hop90 交接并排下一跳。


<!-- MEMORY_FIELDS
{
  "event_name": "extraction_deferred",
  "goal": "defer extraction",
  "summary": "On 2026-12-10, OpenViking was healthy but the queue remained busy: status pending=8460/in_progress=17 and observer TOTAL pending=8458/in_progress=17 with ContentWrite pending=8445/in_progress=8, Reindex in_progress=1, and Semantic-Nodes pending=2518/in_progress=8; extraction was deferred and a hop90 handoff was being prepared.",
  "ranges": "101-106,134-142",
  "source_extraction_id": "adafd5f4ed6441ac89e57bd5f7fa1906",
  "version": 1,
  "memory_type": "events"
}
-->
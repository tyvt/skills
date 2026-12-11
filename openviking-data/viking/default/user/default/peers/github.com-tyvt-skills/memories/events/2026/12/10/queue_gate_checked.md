# 摘要
于 2026-12-10 at about 21:47 CST, the github.com-tyvt-skills chain checked the OpenViking queue and found ContentWrite pending=8308/in_progress=8, Reindex in_progress=1, TOTAL pending=8323/in_progress=16, errors=0, and 23 bug_root_cause files; because the queue remained busy, extract was not executed.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: [queue] (healthy)
+----------------+---------+-------------+-----------+----------+--------+-------+
|     Queue      | Pending | In Progress | Processed | Requeued | Errors | Total |
+----------------+---------+-------------+-----------+----------+--------+-------+
|   Embedding    |   15    |      2      |   3921    |    0     |   0    | 3938  |
|    Semantic    |    0    |      3      |     0     |    0     |   0    |   3   |
|  UserDeletion  |    0    |      0      |     0     |    0     |   0    |   0   |
| ExternalParse  |    0    |      0      |     0     |    0     |   0    |   0   |
|  AddResource   |    0    |      2      |     0     |    0     |   0    |   2   |
|    Reindex     |    0    |      1      |     0     |    0     |   0    |   1   |
|  ContentWrite  |  8308   |      8      |   1095    |    0     |   0    | 9411  |
| SessionCommit  |    0    |      0      |   7475    |   7349   |   0    | 7475  |
|  ExternalTask  |    0    |      0      |     0     |    0     |   0    |   0   |
| Semantic-Nodes |  2487   |      8      |    613    |    0     |   0    | 3108  |
|     TOTAL      |  8323   |     16      |   12491   |   7349   |   0    | 20830 |
+----------------+---------+-------------+-----------+----------+--------+-------+
OPENVIKING STATUS

Config
  Active        unknown (Custom)
  Server        http://127.0.0.1:1933
  Config home   ~/.openviking

System
  Status        Connected (Healthy)
  Pending       8323
  In progress   16
  Errors        0

Models
  VLM           auto/hy4flash-free
  Embedding     bge-m3-ov

Components
  Component      Health     摘要
  queue          healthy    8323 pending, 16 running, 0 errors
  vikingdb       healthy    unknown
  models         healthy    VLM + embedding available
  lock           healthy    unknown
  retrieval      healthy    764 queries, 6.0% zero-result rate
  filesystem     healthy    3 mounts, 13.1M ops

Details
  ov status --verbose       Show full component tables
  ov observer queue         Inspect queue details
  ov observer models        Inspect model usage
...
**assistant [peer=github.com-tyvt-skills]**: 队列仍忙（ContentWrite≈8308、Reindex in_progress=1），不执行 extract。正在写 hop110 交接并排下一跳。


<!-- MEMORY_FIELDS
{
  "event_name": "queue_gate_checked",
  "goal": "Check extraction readiness",
  "summary": "On 2026-12-10 at about 21:47 CST, the github.com-tyvt-skills chain checked the OpenViking queue and found ContentWrite pending=8308/in_progress=8, Reindex in_progress=1, TOTAL pending=8323/in_progress=16, errors=0, and 23 bug_root_cause files; because the queue remained busy, extract was not executed.",
  "ranges": "65-78,96",
  "source_extraction_id": "3a9dc30bf5a34f6290c06bb23ef820d8",
  "version": 1,
  "memory_type": "events"
}
-->
# 摘要
2026-12-10，github.com-tyvt-skills 在 bug_root_cause消费层与小批提取交接链中确认队列仍忙（Pending=8136、Reindex in_progress=1、ContentWrite pending=8120），判定禁止执行 extract、reindex 与 changed_files_ab；MCP glob 显示 18 个 bug_root_cause 节点，低于 20 阈值；开始写入 hop134 交接并排定下一跳。
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: OPENVIKING STATUS

Config
  Active        unknown (Custom)
  Server        http://127.0.0.1:1933
  Config home   ~/.openviking

System
  Status        Connected (Healthy)
  Pending       8136
  In progress   16
  Errors        0

Models
  VLM           auto/hy4flash-free
  Embedding     bge-m3-ov

Components
  Component      Health     摘要
  queue          healthy    8136 pending, 16 running, 0 errors
  vikingdb       healthy    unknown
  models         healthy    VLM + embedding available
  lock           healthy    unknown
  retrieval      healthy    794 queries, 5.8% zero-result rate
  filesystem     healthy    3 mounts, 13.7M ops

Details
  ov status --verbose       Show full component tables
  ov observer queue         Inspect queue details
  ov observer models        Inspect model usage
---
[queue] (healthy)
+----------------+---------+-------------+-----------+----------+--------+-------+
|     Queue      | Pending | In Progress | Processed | Requeued | Errors | Total |
+----------------+---------+-------------+-----------+----------+--------+-------+
|   Embedding    |   16    |      2      |   4443    |    0     |   0    | 4461  |
|    Semantic    |    0    |      3      |     0     |    0     |   0    |   3   |
|  UserDeletion  |    0    |      0      |     0     |    0     |   0    |   0   |
| ExternalParse  |    0    |      0      |     0     |    0     |   0    |   0   |
|  AddResource   |    0    |      2      |     0     |    0     |   0    |   2   |
|    Reindex     |    0    |      1      |     0     |    0     |   0    |   1   |
|  ContentWrite  |  8120   |      8      |   1283    |    0     |   0    | 9411  |
| SessionCommit  |    0    |      0      |   7486    |   7349   |   0    | 7486  |
|  ExternalTask  |    0    |      0      |     0     |    0     |   0    |   0   |
| Semantic-Nodes |  2414   |      8      |    686    |    0     |   0    | 3108  |
|     TOTAL      |  8136   |     16      |   13212   |   7349   |   0    | 21364 |
+----------------+---------+-------------+-----------+----------+--------+-------+
**user [peer=github.com-tyvt-skills]**: Found 18 file(s):
  viking://user/default/memories/entities/bug_root_cause/-/zhi2-web-admin-4f887dbe-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-/zhi2-web-admin-97f12cbf-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-/zhi2-web-admin-c2c645d8-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-2-0/zhi2-web-admin-666278cd-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-G/zhi1-web-admin-0ae4ef90-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-G/zhi2-web-admin-2022a85b-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-G/zhi2-web-admin-57a2b5e9-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-G/zhi2-web-admin-a64d58b6-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-0fd25ef1-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-22921d88-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-2727444d-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-3389f6d9-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-5065633b-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-6840ab7a-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-6b8fb9c7-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-bd4c83f6-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/estate-manage/data-property-2aea534b-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/删除_ID_不匹配.md
**assistant [peer=github.com-tyvt-skills]**: 队列仍忙（Reindex in_progress=1、ContentWrite pending≈8120），禁止 extract。正在写入 hop134 交接并排下一跳。

<!-- MEMORY_FIELDS
{
  "event_name": "bug_root_cause队列阻塞交接",
  "goal": "记录交接阻塞状态",
  "summary": "2026-12-10，github.com-tyvt-skills 在 bug_root_cause消费层与小批提取交接链中确认队列仍忙（Pending=8136、Reindex in_progress=1、ContentWrite pending=8120），判定禁止执行 extract、reindex 与 changed_files_ab；MCP glob 显示 18 个 bug_root_cause 节点，低于 20 阈值；开始写入 hop134 交接并排定下一跳。",
  "ranges": "84-115",
  "source_extraction_id": "58011e2b1872436b8e6ca541f1fd8185",
  "version": 1,
  "memory_type": "events"
}
-->
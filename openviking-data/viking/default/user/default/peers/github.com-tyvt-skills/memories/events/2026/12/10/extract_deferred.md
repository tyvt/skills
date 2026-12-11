# 摘要
于 2026-12-10, OpenViking health status showed one Reindex task in progress, so the agent followed the handoff rule and did not run the bug_root_cause extract while reindex was busy.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: {
  "ok": true,
  "result": {
    "is_healthy": true,
    "errors": [],
    "components": {
      "queue": {
        "name": "queue",
        "is_healthy": true,
        "has_errors": false,
        "status": "+----------------+---------+-------------+-----------+----------+--------+-------+\n|     Queue      | Pending | In Progress | Processed | Requeued | Errors | Total |\n+----------------+---------+-------------+-----------+----------+--------+-------+\n|   Embedding    |   24    |      2      |   1715    |    0     |   0    | 1741  |\n|    Semantic    |    0    |      3      |     0     |    0     |   0    |   3   |\n|  UserDeletion  |    0    |      0      |     0     |    0     |   0    |   0   |\n| ExternalParse  |    0    |      0      |     0     |    0     |   0    |   0   |\n|  AddResource   |    0    |      2      |     0     |    0     |   0    |   2   |\n|    Reindex     |    0    |      1      |     0     |    0     |   0    |   1   |\n|  ContentWrite  |  9073   |      8      |    279    |    0     |   0    | 9360  |\n| SessionCommit  |    0    |      3      |   7433    |   7349   |   0    | 7436  |\n|  ExternalTask  |    0    |      0      |     0     |    0     |   0    |   0   |\n| Semantic-Nodes |  2755   |      8      |    345    |    0     |   0    | 3108  |\n|     TOTAL      |  9097   |     19      |   9427    |   7349   |   0    | 18543 |\n+----------------+---------+-------------+-----------+----------+--------+-------+"
      },
      "vikingdb": {
        "name": "vikingdb",
        "is_healthy": true,
        "has_errors": false,
        "status": "Account: default\nBackend: local\nCollection: context\nIndex: default\nDimension: 1024\nVector count: 15517"
      },
      "models": {
        "name": "models",
        "is_healthy": true,
        "has_errors": false,
        "status": "Account: default\nEmbedding dimension: 1024\n\nVLM Models:\n+--------------------+----------+-------+---------+------------+---------+--------------------------+\n|       Model        | Provider | Calls | Prompt  | Completion |  Total  |       Last Updated       |\n+--------------------+----------+-------+---------+------------+---------+--------------------------+\n| auto/hy4flash-free |  openai  |  537  | 3934329 |  3371852   | 7306181 | 2026-12-10T18:58:35.314Z |\n+--------------------+----------+-------+---------+------------+---------+--------------------------+\n\n\nEmbedding Models:\n+-----------+----------+-------+---------+------------+---------+--------------------------+\n|   Model   | Provider | Calls | Prompt  | Completion |  Total  |       Last Updated       |\n+-----------+----------+-------+---------+------------+---------+--------------------------+\n| bge-m3-ov |  openai  | 2150  | 1159594 |     0      | 1159594 | 2026-12-10T18:58:35.708Z |\n+-----------+--

[...]

o-Result Queries |       46        |\n|  Zero-Result Rate   |      8.0%       |\n|      Avg Score      |     0.8440      |\n|     Score Range     | 0.5228 - 1.0000 |\n|     Rerank Used     |        0        |\n|   Rerank Fallback   |        0
[token-guard] 结果已截断；logRef=73002184e8ea4fe79b133a81a5b79a90，用 p0_log_read 窄读（2000字符/40行）。
**user [peer=github.com-tyvt-skills]**: Found 5 matches

scripts\memory-pipeline\extract_decisions.py
Line 9:   python extract_decisions.py --only <repo> --wait
Line 10:   python extract_decisions.py --wait --limit 20
Line 224:     """写入记忆（不带 --wait，规避服务端语义处理假超时）；返回是否提交成功。
Line 228:             ov(["write", uri, "--from-file", tmp])   # 去 --wait：提交即返回，落库由 verify_written 校验
Line 487:     ap.add_argument("--wait", action="store_true", help="实际执行写入")
**assistant [peer=github.com-tyvt-skills]**: Reindex 队列仍有 1 项进行中；按交接在 busy 时禁止 extract，正在写入 hop23 交接并约 18 秒后排 hop24。


<!-- MEMORY_FIELDS
{
  "event_name": "extract_deferred",
  "goal": "Record extract deferral",
  "summary": "On 2026-12-10, OpenViking health status showed one Reindex task in progress, so the agent followed the handoff rule and did not run the bug_root_cause extract while reindex was busy.",
  "ranges": "83-93",
  "source_extraction_id": "b2526a71580b4bed850525de8b7a94ff",
  "version": 1,
  "memory_type": "events"
}
-->
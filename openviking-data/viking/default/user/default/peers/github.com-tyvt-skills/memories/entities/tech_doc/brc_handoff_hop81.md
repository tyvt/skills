# bug_root_cause consumer-layer hop81 handoff（记录）
This is the github.com-tyvt-skills hop81 handoff document for the bug_root_cause consumer-layer and small-batch extraction chain, created on 2026-12-10.

## 交接 Metadata
- chain_id=bug_root_cause消费层与小批提取; hop=81; filename timestamp=20261210-2108.
- File: `D:/plan/skills/HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop81-20261210-2108.md`.
- The creation record said the file content was only "Created file" and gave no queue, glob, extract, or changed_files_ab status values.
- The task card later recorded hop81 as running from 2026-12-10 21:06 to 21:08 and continuing hop80.

## Queue and Reindex Status
- Queue healthy but busy: ContentWrite pending went 8513→8508, in_progress=8, processed=895, total=9411.
- Reindex pending=0/in_progress=1; SessionCommit pending=0/in_progress=1, processed=7467, requeued=7349.
- Embedding pending=28/in_progress=2, processed=3405, total=3435; Semantic pending=0/in_progress=3; AddResource pending=0/in_progress=2.
- Semantic-Nodes pending=2540/in_progress=8, processed=560, total=3108; TOTAL pending 8538→8536, in_progress=17, processed=11767, requeued=7349, total=20320, errors=0.
- `ov reindex` of entities/ remained CONFLICT/already in progress; the hop81 lock acquire timed out after 39ms.

## Extract and Retrieval Results
- MCP glob found 17 bug_root_cause .md files (<20).
- Extract remained 0/7: the first URI `-H5-c27be0a2` retried 3 times with OpenViking API Error, each repository had written=0/skipped=0, and verify_written=0.
- `changed_files_ab.py`: improved=0, worse=0, same=1, anchor_not_in_pool=3, pool=12.
- delete-id was base#1/rerank#1, while data-property, zs-table, and decision-range were absent with base/rank None.
- rerank sort_key was `baseline_rank-4*path_bonus`; ov find did not support frontmatter.

## Write Outcome
- 交接 write failed twice: first a PowerShell ParserError from `(Get-Date).AddSeconds` syntax, then an 编排器-gate rejection because no todo_write plan had been listed.
- Target was `D:/plan/skills/HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop81-20261210-2108.md`; candidate DTSTART=20261210T210808.
- Build was not executed because there were no source changes.


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "brc_handoff_hop81",
  "source_extraction_id": "30af45b454254b0d9ebac535f3fc913c",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->
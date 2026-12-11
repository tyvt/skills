# bug_root_cause consumer-layer small-batch extraction hop152 handoff（记录）
This is the github.com-tyvt-skills handoff record for the hop152 queue gate, glob count, reindex conflict, and continuation state of the bug_root_cause consumer-layer and small-batch extraction chain.

## 交接 Metadata
- chain_id=bug_root_cause消费层与小批提取; hop=152; no maxHops; the next session continues from hop152.
- The planned hop151 file `D:/plan/skills/HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop151-20261210-2253.md` did not exist, so the session read hop150 `D:/plan/skills/HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop150-20261210-2251.md` and continued from it.
- Completion criterion remained: 7 writes, glob>=20, find improvement (verify_failed=0, changed_files_ab improved>0).

## Queue And Validation
- `ov status` on 2026-12-10: Pending=8014, In progress=16, Errors=0; queue/vikingdb/models/lock/retrieval/filesystem healthy; retrieval had 811 queries and 5.7% zero-result rate; filesystem had 3 mounts and 14.0M ops.
- `ov observer queue`: ContentWrite pending=7993/in_progress=8 (processed=1410, total=9411); Reindex pending=0/in_progress=1; Semantic-Nodes pending=2363/in_progress=8 (processed=737, total=3108); Embedding pending=21/in_progress=2; Semantic 0/3; AddResource 0/2; SessionCommit 0/0 (processed=7492, requeued=7349); TOTAL pending=8014/in_progress=16 (processed=13681, requeued=7349, total=21711); errors=0.
- MCP glob `**/*.md` under `entities/bug_root_cause` returned 18 files across `-/`, `-2-0/`, `-G/`, `-V3/`, and `estate-manage/` subtrees plus `删除_ID_不匹配.md`.
- `ov reindex viking://user/default/memories/entities/bug_root_cause/` returned `[CONFLICT] already has a reindex in progress` (exit code 1).

## Work State And Next Steps
- The queue remained busy (Reindex in_progress=1, ContentWrite≈7993), so extract, reindex, and changed_files_ab were not run and no bug_root_cause files were written; written stayed at 0.
- Next: after queue relief (Reindex in_progress=0 and ContentWrite pending clearly lower), run `extract_decisions.py --wait --limit 7 --cat bug_root_cause` with written>=7 and verify_failed=0, then subtree reindex and `changed_files_ab.py` with improved>0.
- Constraints: observe the queue before extract; do not assume extract success while busy; do not rerun the 141-repo full extraction or 405-decision retrofit; use MCP glob/read for viking:// URIs rather than local ov glob.
- File anchors: `scripts/memory-pipeline/extract_decisions.py`, `scripts/memory-pipeline/changed_files_ab.py`; `ov.exe=C:\Program Files\Python310\Scripts\ov.exe`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tech_doc",
  "name": "brc_handoff_hop152",
  "source_extraction_id": "0193aae209cd4da480134e9e9a649e2b",
  "version": 1,
  "memory_type": "entities"
}
-->
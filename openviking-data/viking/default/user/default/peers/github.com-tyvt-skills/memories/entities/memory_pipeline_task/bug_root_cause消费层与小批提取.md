# bug_root_cause consumer-layer small-batch extraction（记录）
This is the github.com-tyvt-skills task chain for validating consumer-layer retrieval/reranking and extracting bug_root_cause memories in small batches.

## Identity and Goal
- chain_id=bug_root_cause消费层与小批提取; no maxHops; schedule-driven; hop87 handed off to hop88; hop88 handoff writing was gated until todo_write was used; current hop=111 after hop110 read hop109, wrote the hop110 handoff, and scheduled hop111.
- 交接 read chain: hop47 read hop46, hop51 read hop50 and reviewed hop49, hop54 read hop52/53, hop66 read hop65, hop69 read hop68, hop70 read hop69, hop81 read hop80, and hop110 read hop109.
- Original goal: write 20–30 bug_root_cause small batches, each with backend reindex (`--mode semantic_and_vectors --wait false`) and fallback-grep enabled by default.
- Acceptance requires 7 writes, glob>=20, improved find, verify_failed=0, changed_files_ab improved>0, and verify_written=0.
- Validation compares 5–10 anchors using bare `ov find` top5 versus rerank top5; after reindex, native find should rank new URIs in top5 and rerank should stably improve correct anchors; 141-repo full extraction and 405-decision retrofit are deferred.

## Workspace and Pending Writes
- Workspace is `D:/repository/skills`; handoffs are `D:/plan/skills/HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop<N>-<yyyyMMdd-HHmm>.md`; extract working directory is `D:/repository/skills/scripts/memory-pipeline`; dry-run file is `$env:TEMP\extract-dry7.txt`.
- File anchors are `scripts/memory-pipeline/extract_decisions.py` (`:223-241`, `:356-360`, `:532`), `changed_files_ab.py`, and `ov.exe=C:\Program Files\Python310\Scripts\ov.exe`.
- Seven pending URIs under `viking://user/default/memories/entities/bug_root_cause/`, same as hop26/hop45/hop49: `-H5-c27be0a2` (Taicang One-Network H5), `-H5-ca03a468` (Huishan Phase II H5), `-H5/zhi2-mobile-admin-h5-c-unlimited-43cac42c` (Wuxi urban mini-program), `-C/zhi2-mobile-shimin-1ffe880b` (Su housing C), `-C--3dee5abd` (flood-control C, issue=6457), `-V3--c57b437e` (detection V3 backend), and `-V3-87b10c4e` (monitoring V3).
- hop110 handoff was created at `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop110-20261210-2148.md`; hop111 was scheduled with DTSTART=2026-12-10T21:48:50 Asia/Shanghai, RRULE:FREQ=DAILY;COUNT=1, target=new_once.

## Status and Trend
- ContentWrite pending trend: 8821→8811→8809→8788→8778→8754→8745→8632→8622→8596(hop69)→8591(hop70)→8513(hop80)→8508(hop81)→8313(hop109)→8308(hop110); TOTAL pending trend: 8838→8831→8829→8795→8759→8638→8614(hop69)→8607(hop70)→8538(hop80)→8536(hop81)→8323(hop110).
- glob trend: 23→17→18(hop67 baseline)→…→17(hop81)→23(hop50/hop109/hop110), so glob>=20 is satisfied; hop50 first reached 23 `.md` files.
- hop109 evidence: 2026-12-10 21:46 CST ContentWrite pending=8313/in_progress=8, Reindex in_progress=1, Semantic-Nodes pending=2488/in_progress=8, ov status Pending=8327/in_progress=16, glob=23; no extract/reindex/changed_files_ab.
- Current 2026-12-10 queue check: ContentWrite pending=8308/in_progress=8, Reindex in_progress=1, TOTAL pending=8323/in_progress=16, errors=0; extract was not run because the queue remained busy. Reindex has repeatedly returned CONFLICT/already in progress; hop51 `ov task list` showed reindex=[] and one running `session_commit`.

## Operating Constraints
- reindex CONFLICT/busy prohibits extract real writes and MCP per-entry writes; after reindex, ContentWrite may still backlog; ~8k+ pending makes extract --wait fail at the first URI.
- During lock periods only wait for pending to decrease; do not run non-dry-run extract, manual MCP writes, or production-code changes; keep scheduling the next hop within <=30 seconds and prefer extract --wait.
- Each hop: read sections 2/4, report goals/todos, and run a write probe; after unlock, run `extract_decisions.py --cat bug_root_cause --limit 7 --wait`, subtree reindex, and `changed_files_ab.py`; never send or delete `extract_state.json`.
- Under `entities/`, use MCP glob/search/read rather than shell `cat` on viking URIs; agent-guard rejects workspace-root glob/grep, so narrow to subdirectories/extensions or use OpenViking search; real commands/searches must use op:full (`generate_command`→`security_guard`→`_run_pwsh`), op:tool is only for pure text processing, the host cannot run commands directly, and narrow commands should target a single file/module first.
- Explore-outsource P0-2: before first exploration dispatch a `dsh-explore` read-only subagent for unknown roots, cross-module work, or batches>=3; the main agent only collects <=30-line conclusions with offset/limit local reads; exact read/pwsh is exempt; ignore if a subagent was already dispatched. Write operations require a todo_write plan; hop66 gate-blocked target `D:/plan/skills/HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop66-20261210-2045.md`; hop65 suggested `_write_with_retry` defer on CONFLICT/busy and avoid bumping state when commit fails.

<!-- MEMORY_FIELDS
{
  "category": "memory_pipeline_task",
  "name": "bug_root_cause消费层与小批提取",
  "source_extraction_id": "3a9dc30bf5a34f6290c06bb23ef820d8",
  "peer_id": "github.com-tyvt-skills",
  "version": 31,
  "source_extraction_ids": [
    "7abe8e4fb1a04b808f769a2d9f196b09",
    "e5867b2612944553b8529790ff4b1efd"
  ],
  "memory_type": "entities"
}
-->
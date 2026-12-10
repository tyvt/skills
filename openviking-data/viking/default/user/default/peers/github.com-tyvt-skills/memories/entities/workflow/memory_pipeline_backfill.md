# Memory Pipeline Backfill And 交接
A work record for the full multi-repository backfill, audit chain, and operational constraints of the memory-pipeline project.

## Plans
- The original approved plan was `D:\plan\skills\session-96956cc5-1e10-46cd-bfef-7a76b20aadd6.md` with approved_sha256=ae9a4501652a728bd7c84285a37efd77b637ca964768b456bc9e0d2faf762198.
- The full backfill approved plan was `D:\plan\skills\session-c0e95e91-430b-45f9-9216-01c51b824bf6.md`, status=approved, approved_sha256=791d70a38886d28db1912e19328ad326abf9b31775dad35edf017f261a2c71c8.
- The handoff used chain_id=多仓库记忆提取管道全量补提, hop=2, maxHops=10, with the document authoritative and termination when the §4 unfinished list is empty.
- Commits used worktree/per-path staging, not `git add -A`, with `GIT_EDITOR=true`; the user authorized commit and push.
- The pipeline prioritized submodules, mixed platforms, and used ov writes with deduplication rather than memory_store session extraction.

## Operations
- Write via the ov CLI, not memory_store; desensitize with `{{ov_privacy:...}}`; use `viking://user/default/memories/entities/decisions/`; exclude `*-wt-*`, and never enter or modify other users' worktrees.
- `ov write --wait` has a systemic 60-second false timeout while writes land; full extraction used a no-wait driver at `C:\Users\Administrator\AppData\Local\Temp\drive_extract_nowait.py` that monkeypatched `_write_with_retry` to remove `--wait`, reused all `extract_decisions.py` logic, changed no repository files, and reported a bare write of 971ms rc=0.
- Audit apply used the original script reread and did not change logic, including its `--wait` behavior for 20 items taking about 20 minutes.
- `D:\repository\skills` root was rejected by agent-guard for full reads/grep; use offset/limit reads or known-path pwsh, recursive `Get-ChildItem` takes over 120 seconds, and set `PYTHONIOENCODING=utf-8` for Chinese mojibake.
- Full import PID 33072 was stuck and should not be restarted; do not change `write_memory.py`, `config.yaml`, the URI prefix, or dedup logic.

## Results
- Daily accounting was complete at 20/20; stats coverage was 89.9% in one record as checked 5587/6215 with invalid 0, and in another as checked 5587/6214 with invalid 0.
- Audit 20 items were all VALID and apply wrote 17/20; the verdict file was `C:\Users\Administrator\.dsh\cache\memory-audit\verdicts.json`.
- Commit `4513568ec` removed `-n 200`, reported nul=0, and was pushed to origin/main; HEAD was `4513568ec`.
- The audit chain covered submodules and used exact repository mapping; wrong mapping from local keywords could cause wrong verdicts.
- The remaining audit work and historical URI exceptions are tracked below rather than in the canonical project card.

## Remaining
- Apply the remaining audit 3 items: `dsh_gate_workflow.md`, `需求_1497_的消息读取契约.md`, and `plano_suzhufang_c.md`, plus 3 P1 conclusions.
- Phase 3 incremental webhook design was finalized only in `D:/plan/skills/memory-pipeline-Phase3-webhook-design.md`, based on approved plan line 30 and config.yaml incremental; it included a unified event format, commit_sha idempotency, decision_id/supersedes version chain, and 300s debounce, but was not implemented and build was not applicable.
- Clean TEMP outputs.
- Space-containing URIs were normalized by the server to underscores; the script wrote only normalized copies, based on 160 historical space-URI apply precedents.
- 17 no-space URIs applied normally; 3 with spaces (`padrão técnico/…`, `convenção de trabalho/…`) had audit_status=valid and matching body_sha256_16 and were backfilled; MCP/REST rewrite was historically forbidden and not retried.

<!-- MEMORY_FIELDS
{
  "category": "workflow",
  "name": "memory_pipeline_backfill",
  "source_extraction_id": "91827230da614516830548467e24d648",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "entities"
}
-->
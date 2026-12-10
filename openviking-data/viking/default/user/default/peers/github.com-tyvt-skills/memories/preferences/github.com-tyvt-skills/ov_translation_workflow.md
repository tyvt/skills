- OpenViking memory translation into Chinese runs in numbered batches: batch NN reads `to_translate_batch.json` from `C:/Users/Administrator/AppData/Local/Temp/ov_disk_scan/`, where keys hold `{"nat": full English text}` matching `nat<idx>.txt` bodies, and writes `translations_batchNN.json`.
- Build a per-batch script from the previous batch template (for example `ov_write_b20.py` for batch21): for each idx, `T["idx"]=nat("idx")` then `rep("idx", pairs)` asserts each source string is present and performs a single replace, followed by a final assert-and-dump section.
- Translate all English prose, 摘要, and ChatLog label text into Chinese while preserving verbatim: backtick tokens, file paths, URIs, `peer=` identifiers, log lines (`[INFO]`, `===`, `[status:`), timestamps, ANSI escapes, version numbers, commit hashes, commands, branch names, package names, markdown markers, and other English technical items.
- Before dumping `translations_batchNN.json`, assert the key set matches the idx range, every value contains CJK, and no backtick token from `nat(k)` was lost.
- After translation, assemble `{uri: full_content}` with `ov_assemble_batch.py <translations_json> <out_name>`: map each idx to its URI using `clean_english_todo.json` and reattach the original frontmatter and `MEMORY_FIELDS` comment so the writeback body is complete.
- Write back with `ov_apply_trans.py`: run a dry run first, then `--apply`; the API path POSTs `{uri, content, mode:"replace", wait:false}` to `/api/v1/content/write`, while URIs containing `/sessions/` or non-ASCII characters are written directly to the live store on disk; `trans_status.jsonl` records done URIs for resume.
- If a subprocess print fails with `UnicodeEncodeError` under the GBK codec (for example on `✓`), fix the subprocess encoding/decoding parameters and rerun that batch instead of discarding work; fall back to reading the UTF-8 result file directly.
- When tool output is truncated and omits middle intervals, reread those specific intervals from the source before finalizing translations or verdicts.
- Run translation batches in-session and continue all remaining tasks one by one without intermediate confirmation.
- "Section 9" means the handoff final "new session first step"; session-start P0 requires reading the original goal/constraints, reporting goals/todos, continuing while unfinished, starting within 30 seconds and DTSTART +15 seconds, using target=new, a four-item prompt, a new session at top, `todo_write` before the first on-disk write, and no pure-reasoning steps.
- Write back with body text and no `MEMORY_FIELDS`; API writes use `wait=False` per URI followed by one final reindex; API reads use GET with content in the `result` field and no more than 5 consecutive pages.
- Avoid forced reindex when a lock conflict exists; rely on write auto-indexing and retry reindex when the lock is free.
- Replacement translation changes only natural language outside tokens; backtick tokens, paths, log lines, ANSI sequences, versions, hashes, commands, branch names, package names, and markdown markers are preserved verbatim with `rep()` assertions guarding fragment mismatch.
- Batch22 is partly title/intro-level Chinese with English technical sentences retained; batch23/24/25 are title/paragraph-level Chinese with English sentences retained; idx428 needs full Chinese bullets rather than global replace; later batches should deepen bullets toward batch21 granularity.
- Workspace is `D:\repository\skills`; scan artifacts are under `%TEMP%\ov_disk_scan` (`clean_english_todo.json`, `titles_todo.json`, `abstracts.json`); anchors are `trans_status.jsonl`, `clean_english_todo.json`, and `skills\.tmp-ov-b23\ov_write_b23.py`; process scripts in `skills\.tmp-*` are deleted after handoff; cleanup removes `ov_*` scripts/logs and `ov_disk_scan` after path-prefix validation.
- TEMP-only scripts are `ov_export_nat.py`, `ov_dump20.py`, `ov_write_b20.py`, `ov_assemble_batch.py`, `ov_apply_trans.py`, `ov_disk_scan.py`, and `ov_bulk_title.py`; local Python scripts are used because Orchestrate code_editor stalls at 120s; full batches must not be sent to the planner; pwsh Chinese garbling does not affect UTF-8 write-back.
- Own-space snapshots use `scripts/snapshot-openviking-memory.mjs`; peer snapshots use `scripts/snapshot-openviking-data.mjs` or the safe mirror to output `skills/openviking-data/`; only `%TEMP%` data and the live store change, with no source edits or npm build because the skills repo has no `package.json`.
- A glob on workspace root `D:\repository\skills` is rejected by agent-guard because it is a protected container root; use a narrower concrete subdirectory with the extension pattern or `mcp__openviking__search` first.


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "ov_translation_workflow",
  "source_extraction_id": "2503b06d5ab340a8b10c8fca86ffe0a8",
  "peer_id": "github.com-tyvt-skills",
  "version": 5,
  "memory_type": "preferences"
}
-->
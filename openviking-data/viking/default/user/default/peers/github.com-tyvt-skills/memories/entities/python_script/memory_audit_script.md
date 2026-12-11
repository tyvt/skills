# memory audit.py（实体记录）
`memory_audit.py` is a Python tool in the skills repository that audits OpenViking memories through the `ov` CLI.

## Description
- Path: `D:\repository\skills\scripts\memory_audit.py`.
- It audits memories under `viking://user/default/memories`, excludes `_archive`-prefixed memories, accesses OpenViking only through `ov` CLI subprocesses, and caches intermediate files outside the workspace.
- Other memory scripts in the same directory include `memory_correction.py`, `register-openviking-memory-schedule.ps1`, and `run-openviking-snapshots.ps1`.

## Connection Layer
- `ov_json(args)` runs `ov` with `--output json` through `subprocess.run(..., timeout=120)` and parses the first JSON object from stdout.
- `ov_text(args)` calls `ov` for text output and removes the first `cmd:` echo line.
- The script reports errors when the `ov` CLI is missing, times out, or returns a nonzero exit code.
- Phase0 planned to reuse the same `ov` CLI connection layer for `write_memory.py`.

## Commands And Design
- `select` lists memories, filters by `last_checked` cooldown, randomly samples N candidates, and persists the selection as JSON; it uses one `ov grep` for `last_checked` instead of reading 6000+ memories individually.
- `apply` merges verdicts into frontmatter fields `audit_status`, `last_checked`, and `verdict_note`, then writes an audit log.
- Before writing, `apply` re-reads the target URI and compares the body hash; mismatches are marked `suspect` to avoid overwriting concurrent updates.
- `stats` reports coverage and status distribution.
- CLI options include `select --n` (default 5), `--cooldown-days` (default 7), `--dry-run`, and `apply result_file --dry-run`; the cache directory is `~/.dsh/cache/memory-audit` and the log is `audit.jsonl`.


<!-- MEMORY_FIELDS
{
  "category": "python_script",
  "name": "memory_audit_script",
  "source_extraction_id": "1d29ac9b2982425099a920694fd55d5d",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "entities"
}
-->
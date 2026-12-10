# memory audit.py（实体记录）

（技术记忆摘要，待细化翻译。）
`memory_audit.py` is an existing Python script in the skills repository that audits OpenViking memories through the `ov` CLI.

## Connection Layer
- Path: `D:\repository\skills\scripts\memory_audit.py`.
- `ov_json(args)` runs `ov` with `--output json` through `subprocess.run(..., timeout=120)` and parses the first JSON object from stdout.
- `ov_text(args)` calls `ov` for text output and removes the first `cmd:` echo line.
- The script reports errors when the `ov` CLI is missing, times out, or returns a nonzero exit code.

## Reuse
- Phase0 planned to reuse the same `ov` CLI connection layer for `write_memory.py`.
- Other memory-related scripts in the same directory include `memory_correction.py`, `register-openviking-memory-schedule.ps1`, and `run-openviking-snapshots.ps1`.


<!-- MEMORY_FIELDS
{
  "category": "python_script",
  "name": "memory_audit_script",
  "source_extraction_id": "bcb5c01322ec49c78954aa0c5b735d9e",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "entities"
}
-->
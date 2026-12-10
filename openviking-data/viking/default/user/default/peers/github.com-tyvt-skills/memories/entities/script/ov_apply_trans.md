# 摘要
# ov_apply_trans.py
Applies batch translations from a JSON file of {uri: full_content}, using API or disk writes and resumable status logging.

## Inputs And Modes
- Accepts a translations file by argument, defaulting to `translations_pilot.json` in `TEMP/ov_disk_scan`.
- Uses `--apply` to perform writes; without it, items are counted as `skip`.
- The API base URL is `http://127.0.0.1:1933`.
- `STATUS` is `TEMP/ov_disk_scan/trans_status.jsonl`.

## Write Paths
- API writes send the body without MEMORY_FIELDS using `mode=replace` and `wait=False` with a 60-second request timeout; the body is rstripped and ends with a newline, and success requires response status `ok` with no error.
- Disk mode applies to paths containing `sessions/` or non-ASCII URIs and writes directly to the live store.
- `ROOT` points to `USERPROFILE/.openviking/data/viking/default/user/default`.
- Before the first disk write, creates a backup under `TEMP/ov_disk_scan/trans_backup/`.

## Resume And Reporting
- Reads already processed URIs from `trans_status.jsonl` to avoid repeat writes.
- Logs `uri`, success, and mode in the status file; error text is truncated to 200 characters.
- Counts `ok`, `fail`, and `skip` and prints a final summary.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "script",
  "name": "ov_apply_trans",
  "source_extraction_id": "89faca560f4d40098553fa86fd6a2c4e",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "entities"
}
-->
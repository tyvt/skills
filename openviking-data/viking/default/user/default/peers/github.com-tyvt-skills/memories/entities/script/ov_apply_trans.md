# ov apply trans（实体记录）
A Python utility that batch-writes translated OpenViking memory content through API or disk paths with JSONL-based resume.

## Description
- The source script is stored at `C:\Users\Administrator\AppData\Local\Temp\ov_apply_trans.py`.
- The script accepts a translations file mapping `{uri: full_content}` and defaults to `TEMP/ov_disk_scan/translations_pilot.json` when `argv[1]` is absent.
- `--apply` enables actual writes; without it, all URIs are counted as `skip`.
- The API base URL is `http://127.0.0.1:1933`, and writes POST to `/api/v1/content/write` with a 60-second timeout.
- `post_write(uri, content)` sends JSON with `uri`, `content`, `mode="replace"`, and `wait=False`, using `Content-Type: application/json`.
- API bodies remove content matching ``, are rstripped, end with a newline, and require response status `ok` with no error.

## Disk Writing
- The workspace is `TEMP/ov_disk_scan`; the status file is `TEMP/ov_disk_scan/trans_status.jsonl`.
- The disk root is `USERPROFILE/.openviking/data/viking/default/user/default`; URIs are mapped by stripping `viking://user/default/` and replacing `/` with the OS separator.
- Disk mode applies to URIs containing `/sessions/` or any non-ASCII URI, and writes full content directly to the live store.
- Before the first disk write for a URI, the script creates a backup under `TEMP/ov_disk_scan/trans_backup/` using a sanitized URI filename.
- Missing disk paths raise `FileNotFoundError`.

## Resume And Reporting
- Already processed URIs are loaded from `trans_status.jsonl` into `done` and skipped; malformed status lines are ignored.
- Each status log record contains `uri`, `ok`, and `mode`; error text is truncated to 200 characters.
- The script counts `ok`, `fail`, and `skip` and prints a final summary.


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
# 摘要
# ov_apply_trans.py
Batch-writes translation JSON back to OpenViking using API or disk paths, with JSONL-based resume.

## Purpose
- Accepts a `{uri: full_content}` translations JSON; defaults to `os.environ["TEMP"]/ov_disk_scan/translations_pilot.json` when argv[1] is absent.
- API writes send content with `MEMORY_FIELDS` removed and `wait=False`.
- Disk writes directly edit live-store full content for `sessions/` or non-ASCII URIs.
- `--apply` toggles actual application.

## State and Paths
- API base URL is `http://127.0.0.1:1933`.
- Workspace is `os.environ["TEMP"]/ov_disk_scan`; status file is `trans_status.jsonl`.
- Disk root is `os.environ["USERPROFILE"]/.openviking/data/viking/default/user/default`.
- Loads completed URIs from status JSONL into `done`, ignoring malformed lines.
- `post_write(uri, content)` prepares a JSON payload with `uri`, `content`, `mode="replace"`, and `wait=False`.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "scripts",
  "name": "ov_apply_trans",
  "source_extraction_id": "e21add7b7ff341e4bf29a414675dace2",
  "version": 1,
  "memory_type": "entities"
}
-->
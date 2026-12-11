# ov_disk_scan.py（磁盘扫描脚本）
A local Python script for scanning OpenViking Markdown files and preparing candidate records with backups.

## Location
- Shared path: `C:\Users\Administrator\AppData\Local\Temp\ov_disk_scan.py`.
- Observed output path: `C:\Users\ADMINI~1\AppData\Local\Temp\ov_disk_scan`, matching `%TEMP%\ov_disk_scan`; backups are created under its `backup` subdirectory.
- Base scan path: `%USERPROFILE%\.openviking\data\viking\default\user\default`, defaulting to `C:\Users\Administrator`.

## Behavior
- Uses `OUT = os.path.join(TMP, "ov_disk_scan")`, walks `BASE` recursively with `os.walk`, and builds `abs_path = os.path.join(root, name)`.
- Processes `.md` files; defines `.abstract.md`, `.overview.md`, and `.snapshot-meta.json` as sidecar names, and the shown loop skips `.snapshot-meta.json` because it only processes `.md` files.
- Extracts a title from the first line starting with `# ` and derives natural text by removing front matter, fenced code blocks, and inline code.
- Flags non-sidecar records when the title or natural body is non-empty and contains no CJK characters, or when a read/backup error occurs.
- Backs up each readable non-sidecar Markdown file to a SHA-1-named `.md` file in the backup directory before appending its item metadata.

## Collected Data
- Converts relative paths to `viking://user/default/` URIs by replacing backslashes with forward slashes.
- Appends sidecar records containing `uri`, `rel_path`, `content`, and `is_sidecar`.
- Appends non-sidecar records containing `uri`, `rel_path`, `content`, `title`, `flags`, `candidate`, `error`, `backup`, and `is_sidecar`.

## Output Files And Diagnostics
- Defines a non-sidecar item's `candidate` as `any(flags.values()) or bool(err)`, collects flagged items into `cands`, and identifies sidecar candidates as abstracts whose frontmatter-stripped prose contains no CJK characters.
- Writes four JSON files to OUT: `inventory.json` (all items), `candidates.json` (candidates), `abstracts.json` (sidecar abstracts), and `sidecar_candidates.json` (no-CJK sidecar candidates).
- Prints summary counts for REAL_MD, CANDIDATES, title flags, body flags, errors, SIDECARS, and SIDECAR_FOREIGN, plus a top-level candidate distribution as `CAND_DIST` JSON, then prints `DONE`.

<!-- MEMORY_FIELDS
{
  "category": "python_script",
  "name": "ov_disk_scan",
  "source_extraction_id": "c3df46e99cea468c958b9d050cbbf340",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "entities"
}
-->
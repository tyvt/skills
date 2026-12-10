# 摘要
# ov_disk_scan.py
A local Python script for scanning OpenViking Markdown files and preparing candidate records with backups.

## Location
- Shared path: C:\Users\Administrator\AppData\Local\Temp\ov_disk_scan.py
- Base scan path: %USERPROFILE%\.openviking\data\viking\default\user\default, defaulting to C:\Users\Administrator
- Output directory: %TEMP%\ov_disk_scan; backups are created under its backup subdirectory

## Behavior
- Walks the base directory recursively and processes files ending in .md.
- Defines .abstract.md, .overview.md, and .snapshot-meta.json as sidecar names; the shown loop only processes .md files, so .snapshot-meta.json is skipped.
- Extracts a title from the first line starting with "# " and derives natural text by removing front matter, fenced code blocks, and inline code.
- Flags non-sidecar records when the title or natural body is non-empty and contains no CJK characters, or when a read/backup error occurs.
- Backs up each readable non-sidecar Markdown file to a SHA-1-named .md file in the backup directory before appending its item metadata.

## Collected Data
- Converts relative paths to viking://user/default/ URIs by replacing backslashes with forward slashes.
- Appends sidecar records containing uri, rel_path, content, and is_sidecar.
- Appends non-sidecar records containing uri, rel_path, content, title, flags, candidate, error, backup, and is_sidecar.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "python_script",
  "name": "ov_disk_scan",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_id": "774ab5aaba494db7a823e494e0784113",
  "version": 2,
  "memory_type": "entities"
}
-->
# ov sidecar disk（实体记录）


# ov_sidecar_disk

技术记忆（ov_sidecar_disk）。

# ov_sidecar_disk.py
A Python utility that translates selected OpenViking sidecar documents by replacing fixed English headings and labels with Chinese equivalents, with dry-run and backup behavior.

## Detection
- Reads candidate records from `TEMP/ov_disk_scan/sidecar_candidates.json` and status records from `TEMP/ov_disk_scan/sidecar_det_status.jsonl`, then processes only status entries where `ok` is false.
- Matches each candidate by `uri`, skips missing candidates and missing source files, and reads the source document from `ROOT/<rel_path>`.
- Strips leading YAML frontmatter before inspecting the first body line.
- Supports first lines `# Session Directory Structure`, `# Entities Overview`, `# Preferences Overview`, and `# Events Overview`; other bodies return no translation.

## Translation Patterns
- Replaces fixed session-directory headings and labels such as `# Session Directory Structure`, `## File Description`, `## Access Methods`, `Current messages (`, ` turns)`, `Historical archives (`, ` total)`, `Full conversation:`, and `Historical archives:`.
- Replaces overview titles and labels such as `# Entities Overview`, `# Preferences Overview`, `# Events Overview`, `**Category:**`, `**User:**`, and `**Topic:**`.
- Returns no translation when no replacement changed the text, which is counted as already translated or free-form.
- Replacements map English text to Chinese equivalents while leaving unrelated text unchanged.

## Modes And Output
- Dry run is the default because `--apply` must be present to write changes.
- The live-store root is `C:/Users/Administrator/.openviking/data/viking/default/user/default`, and backups go to `TEMP/ov_disk_scan/sidecar_disk_backup`.
- Before writing a changed file, the script saves the current content to a `.bak` file derived from the sanitized relative path.
- Prints a summary with `DRY`, failure count, `would_change`, `already_translated`, and `skipped`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "script",
  "name": "ov_sidecar_disk",
  "source_extraction_id": "931bb30c7e9f44fb9dfa565c80ed8b81",
  "version": 1,
  "memory_type": "entities"
}
-->
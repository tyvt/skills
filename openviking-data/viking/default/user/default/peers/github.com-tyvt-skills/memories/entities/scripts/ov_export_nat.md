# 摘要
# ov_export_nat.py
Exports a batch of untranslated natural-language memory bodies from `clean_english_todo.json` into `to_translate_batch.json`.

## Purpose
- Reads `os.environ["TEMP"]/ov_disk_scan/clean_english_todo.json`.
- Outputs `{idx: {"uri": uri, "nat": body}}` to `os.environ["TEMP"]/ov_disk_scan/to_translate_batch.json`.
- Intended to strip frontmatter, code blocks, and `` while preserving identifier text; `nat_of` removes leading frontmatter and MEMORY_FIELDS and strips whitespace.

## Behavior
- `OFF` comes from argv[1], default 5; `N` comes from argv[2], default 20.
- Batch range is `range(OFF, min(OFF+N, len(clean)))`.
- Prints exported count/path and a 150-character single-line preview per item using the URI basename.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
# 摘要
# ov_export_nat.py
Exports natural-language bodies to translate as an idx-to-{uri, nat} mapping, stripping frontmatter and MEMORY_FIELDS, and preserving identifiers.

## Input
- Reads `TEMP/ov_disk_scan/clean_english_todo.json`.
- Uses `OFF` and `N` command-line arguments, defaulting to 5 and 20.

## Behavior
- `nat_of` removes `---`-delimited frontmatter and `` blocks.
- Exports each item with `uri` and `nat` fields.
- Covers `range(OFF, min(OFF+N, len(clean)))`.

## Output
- Writes the batch to `TEMP/ov_disk_scan/to_translate_batch.json`.
- Prints `exported <count> -> <path>`.
- For each item prints `[idx]`, the last URI segment, and the first 150 characters of `nat` with newlines replaced by spaces.

## Notes
- The docstring also states that code blocks are stripped.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
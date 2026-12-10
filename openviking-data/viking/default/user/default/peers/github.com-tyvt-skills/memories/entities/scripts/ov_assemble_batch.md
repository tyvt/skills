# 摘要
# ov_assemble_batch.py
Assembles translator output into full memory contents keyed by URI while restoring original frontmatter and MEMORY_FIELDS.

## Usage
- Invoked as `python ov_assemble_batch.py <translations_json> <out_name>`.
- Reads the `idx -> nat` translations JSON from argv[1] and writes an `{uri: full_content}` JSON named by argv[2].
- Works in `os.environ["TEMP"]/ov_disk_scan` and loads `clean_english_todo.json` for original content.

## Behavior
- Converts translation keys with `int(k)` and maps each to `clean[k]`.
- Preserves leading frontmatter using `\A(---\s*\n.*?\n---\s*\n)` and any `` block.
- Builds `fm + "\n" + nat + "\n"` and appends the MEMORY_FIELDS block when present.
- Prints `assembled <count> -> <path>`.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
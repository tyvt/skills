# 摘要
# ov_assemble_batch.py
Assembles orchestrator translations from an idx-to-natural-text mapping into a {uri: full_content} JSON file while preserving original frontmatter and MEMORY_FIELDS.

## Usage
- Run as `python ov_assemble_batch.py <translations_json> <out_name>`.
- Reads `clean_english_todo.json` from `TEMP/ov_disk_scan`.
- Writes the result to `TEMP/ov_disk_scan/<out_name>`.

## Behavior
- `TR` holds translations indexed by `idx` key to natural-language text.
- `fm_re` captures frontmatter and `mf_re` captures MEMORY_FIELDS.
- Builds `new=fm+"\n"+nat+"\n"` and appends MEMORY_FIELDS when present.
- Prints `assembled <count> -> <path>`.

## Purpose
- Reinserts translated natural-language bodies into complete memory content.
- Keeps metadata and memory fields outside the translated body unchanged.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "script",
  "name": "ov_assemble_batch",
  "source_extraction_id": "cfa65b2bb7804fc8abab6c828ab53b18",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->
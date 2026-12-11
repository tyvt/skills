（技术记忆摘要。）

- OpenViking memory translation into Chinese runs in numbered batches: batch NN reads `to_translate_batch.json` from `C:/Users/Administrator/AppData/Local/Temp/ov_disk_scan/`, where keys hold `{"nat": full English text}` matching `nat<idx>.txt` bodies, and writes `translations_batchNN.json`.
- Build a per-batch script from the previous batch template (for example `ov_write_b20.py` for batch21): for each idx, `T["idx"]=nat("idx")` then `rep("idx", pairs)` asserts each source string is present and performs a single replace, followed by a final assert-and-dump section.
- Generate translations with a Python script using raw strings, following the prior jump's `ov_write_bN.py`, to avoid JSON escaping errors.
- In translation write scripts, use `@@Tn@@` placeholders to backfill backtick-quoted tokens verbatim from the original text, avoiding retyping distortion; validate that every placeholder is filled and no backtick token is lost.
- For hop31-style translation batches, generate a Python script with at least 80 English-to-Chinese replacements that processes `hop31_export.json` pending items, strips frontmatter and `MEMORY_FIELDS`, writes uri-to-full-content JSON, and appends Chinese notes for bug7389-related URIs or body text.
- After translation, assemble `{uri: full_content}` with `ov_assemble_batch.py <translations_json> <out_name>`: map each idx to its URI using `clean_english_todo.json` and reattach the original frontmatter and `MEMORY_FIELDS` comment so the writeback body is complete.


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "ov_translation_workflow",
  "source_extraction_id": "b081d105c8944eedbee6da616652b789",
  "peer_id": "github.com-tyvt-skills",
  "version": 6,
  "memory_type": "preferences"
}
-->
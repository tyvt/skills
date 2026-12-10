# 摘要
- OpenViking memory Chinese-ification runs in numbered batches: batch NN reads to_translate_batch.json from C:/Users/Administrator/AppData/Local/Temp/ov_disk_scan/, where keys hold {"nat": full English text} matching the nat<idx>.txt bodies, and writes translations_batchNN.json.
- Build a per-batch script from the previous batch template (for example ov_write_b20.py for batch21): for each idx, T["idx"]=nat("idx") then rep("idx", pairs) asserts each source string is present and performs a single replace, followed by a final assert-and-dump section.
- Translate all English prose, Summary, and ChatLog label text to Chinese while preserving verbatim: backtick tokens, file paths, URIs, peer= identifiers, log lines ([INFO], ===, [status:), timestamps, ANSI escapes, version numbers, commit hashes, commands, branch names, package names, and markdown markers.
- Before dumping translations_batchNN.json, assert the key set matches the idx range, every value contains CJK, and no backtick token from nat(k) was lost.
- After translation, assemble {uri: full_content} with ov_assemble_batch.py <translations_json> <out_name>: map each idx to its URI using clean_english_todo.json and reattach the original frontmatter and MEMORY_FIELDS comment so the writeback body is complete.
- Write back with ov_apply_trans.py: run a dry run first, then --apply; the API path POSTs {uri, content, mode:"replace", wait:false} to /api/v1/content/write, while URIs containing /sessions/ or non-ASCII characters are written directly to the live store on disk; trans_status.jsonl records done URIs for resume.
- If a subprocess print fails with UnicodeEncodeError under the GBK codec (for example on ✓), fix the subprocess encoding/decoding parameters and rerun that batch instead of discarding work; fall back to reading the UTF-8 result file directly.
- When tool output is truncated and omits middle intervals, reread those specific intervals from the source before finalizing translations or verdicts.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "ov_translation_workflow",
  "source_extraction_id": "6a7a0bb858f14aeabb90659419a078c3",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "preferences"
}
-->
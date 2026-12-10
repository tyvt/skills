- Before on-disk writes in a memory translation batch, create a todo list first to avoid the orchestrator-gate, then write the translations.
- Generate translations with a Python script using raw strings, following the prior jump's `ov_write_bN.py`, to avoid JSON escaping errors.
- For a pure data-writeback chain with no source-code changes, the build-gate does not apply because no build is run; execute the generation, assembly, and apply pipeline directly.
- When translation cost exceeds the threshold, do only a minimal spot-check and hand off immediately instead of expanding 验证.
- During spot-check, verify the written text landed while preserving identifiers, paths, original test text, frontmatter, and other English technical items verbatim.
- After confirming the breakpoint, write a handoff document and queue the next jump.
- In translation write scripts, use `@@Tn@@` placeholders to backfill backtick-quoted tokens verbatim from the original text, avoiding retyping distortion; validate that every placeholder is filled and no backtick token is lost.
- When tool output is capped around 2000 characters and long JSON lines truncate, create a small helper script (for example `ov_nat_show.py`) to print one translation item at a time instead of dumping the whole batch.
- For hop31-style translation batches, generate a Python script with at least 80 English-to-Chinese replacements that processes `hop31_export.json` pending items, strips frontmatter and `MEMORY_FIELDS`, writes uri-to-full-content JSON, and appends Chinese notes for bug7389-related URIs or body text.
- For pilot translation batches, preserve the original frontmatter and `MEMORY_FIELDS` blocks, including mojibake bytes, and replace only the natural-language body text.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "memory_translation_workflow",
  "source_extraction_id": "600b1f34a0644547b20021b21db52fac",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "preferences"
}
-->
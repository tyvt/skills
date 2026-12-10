# 摘要
- Before on-disk writes in a memory translation batch, create a todo list first to avoid the orchestrator-gate, then write the translations.
- Generate translations with a Python script using raw strings, following the prior jump's `ov_write_bN.py`, to avoid JSON escaping errors.
- For a pure data-writeback chain with no source-code changes, the build-gate does not apply because no build is run; execute the generation, assembly, and apply pipeline directly.
- When translation cost exceeds the threshold, do only a minimal spot-check and hand off immediately instead of expanding verification.
- During spot-check, verify the written text landed while preserving identifiers, paths, original test text, and frontmatter verbatim.
- After confirming the breakpoint, write a handoff document and queue the next jump.
- In translation write scripts, use @@Tn@@ placeholders to backfill backtick-quoted tokens verbatim from the original text, avoiding retyping distortion; validate that every placeholder is filled and no backtick token is lost.
- When tool output is capped around 2000 characters and long JSON lines truncate, create a small helper script (for example ov_nat_show.py) to print one translation item at a time instead of dumping the whole batch.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "memory_translation_workflow",
  "source_extraction_id": "c5c8b68d56d5434cb55f1857dc9f81f8",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->
- When translation cost exceeds the threshold, do only a minimal spot-check and hand off immediately instead of expanding 验证.
- During spot-check, verify the written text landed while preserving identifiers, paths, original test text, frontmatter, and other English technical items verbatim.
- Before dumping `translations_batchNN.json`, assert the key set matches the idx range, every value contains CJK, and no backtick token from `nat(k)` was lost.
- If a subprocess print fails with `UnicodeEncodeError` under the GBK codec (for example on `✓`), fix the subprocess encoding/decoding parameters and rerun that batch instead of discarding work; fall back to reading the UTF-8 result file directly.
- When tool output is truncated and omits middle intervals, reread those specific intervals from the source before finalizing translations or verdicts.
- Set `PYTHONIOENCODING=utf-8` and confirm JSON bytes are true Chinese when a GBK console makes Chinese output look like mojibake; verify actual content before trusting translated text.
- Verify writebacks through both API-based reads and direct disk reads; treat the mechanism as end-to-end working only when both land Chinese content.
- When a handoff document conflicts with actual disk evidence, follow the actual evidence; preserving frontmatter verbatim keeps both cases safe.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "translation_verification",
  "source_extraction_id": "b081d105c8944eedbee6da616652b789",
  "version": 1,
  "memory_type": "preferences"
}
-->
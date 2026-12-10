# 摘要
# ov_write_b8.py
Writes batch 8 Chinese translations for indices 145-164 and recovers mojibake and arrows from the original text to avoid retyping errors.

## Behavior
- Reads source translations from `to_translate_batch.json` in `TEMP/ov_disk_scan`.
- Uses `nat(k)` to return the natural-language text for index `k`.
- Uses `bt_all(k, marker)` to return the original backtick content after each marker occurrence.
- Writes `translations_batch8.json` to `TEMP/ov_disk_scan` with Chinese content and UTF-8 encoding.

## Verification
- Asserts the translation keys exactly match indices 145-164.
- Checks that every translation contains CJK characters.
- Asserts index 155 keeps three U+2192 arrows and index 158 keeps the recovered mojibake.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "script",
  "name": "ov_write_b8",
  "source_extraction_id": "cfa65b2bb7804fc8abab6c828ab53b18",
  "version": 1,
  "memory_type": "entities"
}
-->
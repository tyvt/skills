# 摘要
# ov_write_b20.py
Batch 20 translation script for indices 385-404 that builds Chinese translations while preserving backtick tokens, paths, log lines, and ANSI sequences verbatim.

## Structure
- Reads `os.environ["TEMP"]/ov_disk_scan/to_translate_batch.json` and uses `nat(k)` to retrieve original natural-language text.
- Stores translations in `T`; `rep(k, pairs)` asserts that each source snippet is present and replaces the first occurrence.
- The visible tail begins a CJK check with `re.compile` before the dump stage.

## Visible Translation Work
- Index 385 translates a Wuxi H5 frontend parent repository memory and its GitLab CI/submodule details.
- Index 386 translates a prefund plan detail delete flow using `delJhdetail` and `/prefund/planDetail/delete`.
- A later snippet translates commit/push completion rules requiring all relevant repositories to be committed and remote sync only when push was requested.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "scripts",
  "name": "ov_write_b20",
  "source_extraction_id": "e21add7b7ff341e4bf29a414675dace2",
  "version": 1,
  "memory_type": "entities"
}
-->
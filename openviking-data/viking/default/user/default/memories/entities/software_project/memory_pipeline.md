# memory-pipeline（实体记录）
A layered memory extraction pipeline for multiple repositories, developed in the skills repository.

## Description
- Located at D:/repository/skills/scripts/memory-pipeline/.
- config.yaml (39 lines) lists repositories, Chinese and English keywords, deduplication parameters, and increment settings.
- write_memory.py (98 lines) validates frontmatter, masks sensitive data, writes deterministically through ov, and verifies by reading.
- import_repos.py line 44 loads CONFIG with yaml.safe_load(CONFIG.read_text(encoding="utf-8")) or {}; extract_decisions.py line 31 loads ROOT / "config.yaml" with yaml.safe_load((ROOT / "config.yaml").read_text(encoding="utf-8")).

## Status
- Strategy: layered extraction, deduplication first, and increment-oriented processing.
- The first phase (write layer) was completed and submitted on 2026-12-10 in commit 0b2cbd59e.
- config.yaml still uses placeholder repositories; real-write acceptance was in progress with pilot 苏住房G.


<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "memory_pipeline",
  "source_extraction_id": "f07c092b6ee747baad80b56c8652f323",
  "version": 3,
  "memory_type": "entities"
}
-->
# Multi-Repository Layered Memory Extraction Pipeline（记录）
A phased pipeline for extracting and deduplicating memories from many git repositories.

## Design
- Layered extraction with deduplication priority and incremental updates driven by changes.
- Four-phase implementation plan covering config, resource import, decision extraction, and incremental webhook.
- Config file: `scripts/memory-pipeline/config.yaml` under `D:/repository/skills`; repository list was initially a placeholder with `enabled: false`.

## Phase0 Status
- Completed: write-layer scripts plus pilot decision memory write and retrieval verification in the 苏住房G repo.
- Phase1 resource import script `import_repos.py` and Phase2 extraction script `extract_decisions.py` were not yet written as of 2026-12-10.
- The approved plan requires confirming the repository list before filling `config.yaml`.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "projects",
  "name": "memory_extraction_pipeline",
  "source_extraction_id": "496137c421b44b7d9139cbf312df818b",
  "version": 1,
  "memory_type": "entities"
}
-->
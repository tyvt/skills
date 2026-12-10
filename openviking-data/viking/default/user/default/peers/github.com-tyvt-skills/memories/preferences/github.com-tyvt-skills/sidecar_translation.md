# 摘要
- Foreign-content sidecar categorization in this audit: title_only_foreign=871, body_only_foreign=153, both_foreign=431, skipped=0; total sidecar candidates=2536 with CJK=0.
- Sidecars are dominated by fixed templates: `# Session Directory Structure` (2115), `# Entities Overview` (396), `# Preferences Overview` (5), `# Events Overview` (2), plus about 25 free-form sidecars.
- Both dominant templates are structurally identical with only counts and URIs varying, so they can be translated deterministically without LLM; only the roughly 25 free-form sidecars need LLM review.
- The handoff flagged only the 396 Entities Overview sidecars as deterministic, but all 2115 Session Directory Structure sidecars are also a single fixed template.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "sidecar_translation",
  "source_extraction_id": "4ddd0c2a09ec42aeb63ff8004344dd71",
  "version": 1,
  "memory_type": "preferences"
}
-->
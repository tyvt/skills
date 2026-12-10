# 摘要
# Memory Pipeline Project
A multi-repository hierarchical memory extraction pipeline under `D:/repository/skills/scripts/memory-pipeline` that mines decision memories from Git history into OpenViking.

## Scope
- Goal: fully extract per-repository decision memories without `git log -n 200 / --limit 20` truncation; 141 repositories were found including duplicate parent/child counts, submodules were prioritized, platforms were mixed, and the user authorized commit and push.
- Acceptance was 1934 decisions fully covered, uncovered=0, all 141 repositories OK, and deduplicated writes to ov.
- Decision memories are stored in OpenViking under `viking://user/default/memories/entities/decisions/`, with repo subdirectories such as `-v3`, `-G`, and `-2-0` and filenames `{repo}-{commit-first-8}.md`.
- Frontmatter contains decision_id/source_repo/commit_sha/created/dedup_key; queries use OpenViking MCP list/read/search or ov search, such as `dedup_key:xxx`.
- `extract_state.json` is an untracked mapping from dedup_key to decision_id; core scripts are `extract_decisions.py`, `config.yaml`, `write_memory.py`, and `import_repos.py`.

## Current State
- On 2026-12-10, full extraction reached 141/141 OK and 0 FAIL, total_decision_commits=1934, covered=1934, uncovered=0, done_sha=466, decisions=405, and an idempotent rerun wrote 0.
- `write_memory.py` validates frontmatter and scans for sensitive information before writing through the ov CLI.
- The pipeline desensitizes values with `{{ov_privacy:...}}`, excludes `*-wt-*` worktrees, and must not enter or modify other users' worktrees.

## Components
- `extract_decisions.py` is the Phase 2 script for Git-history recall, drafts, deduplication, and deterministic writes; its CLI is documented in the separate script entity.
- `write_memory.py` is the Phase 0 write layer that validates frontmatter and sensitive information before writing.
- `import_repos.py` handles repository discovery and import.
- `config.yaml` supplies repositories, keywords, deduplication, incremental, and category settings.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "memory_pipeline",
  "source_extraction_id": "91827230da614516830548467e24d648",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->
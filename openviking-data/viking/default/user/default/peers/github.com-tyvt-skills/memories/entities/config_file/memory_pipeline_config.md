# Memory Pipeline Config（记录）
The memory-pipeline config.yaml and configuration rules define repository discovery, categories, write targets, deduplication, and incremental behavior.

## Discovery
- Config version is 0.1; pipeline_root is `D:/repository/skills`; discovery root is `D:/repository`; resource_parent is `viking://~/resources/repos`.
- `submodule_first` is true because the actual code lives in submodules; `import_no_submodule_repo` is true; `include_ext` is null.
- `repositories` is empty, meaning discover and import all repositories; an earlier run found 85 repos under root and the user selected all, while 2026-12-10 batch integration reported 141 repositories.
- Exclude dirs are `.task-state`, `OpenViking`, `skills`, `all`, `fund`, and `homeland-android`; exclude pattern is `*-wt-*`.
- Ignore dirs are `node_modules`, `dist`, `build`, `target`, and `__pycache__`.

## Categories
- On 2026-12-10, config.yaml gained a `categories` section at lines 47-73 with `issue_id_patterns` for bug numbers, ZenTao bug/task/story links, and ZenTao task/story/bug references.
- The four categories are `bug_fix`, `bug_root_cause`, `config`, and `deploy_env`; each has en/zh signals, `skip_patterns`, limit 5, and a uri_prefix under `viking://user/default/memories/entities/`.
- Decision priority keeps commits matching `is_decision()` on the unchanged decision path and category-classifies only non-decision commits.
- Category dedup keys are prefixed `{cat}:{ck}` and stored in separate state keys while decision `dedup_key`, `URI_PREFIX`, `done_sha`, and `decisions` remain byte-identical.
- `write_memory.py` needs no change because `ov()` already accepts an arbitrary URI.

## Keyword Rules
- Keyword screening is bilingual English/Chinese candidate recall, not a hard gate.
- Decision signals include because, instead of, workaround, don't retry, trade-off, decided to, reverted to, idempotent, 因为, 改为, 规避, 不要重试, 权衡, 决定, 回退到, and 幂等.
- Skip patterns are `^chore\(version\)`, `^docs?`, and `^(style|format):`.
- Category signals and skip_patterns are configured per category under the categories section.

## Write And Incremental
- The write URI prefix is `viking://user/default/memories/entities/decisions/`; required frontmatter is decision_id, source_repo, commit_sha, and created; processing_mode is semantic_and_vectors.
- Dedup primary key is topic+conclusion semantic normalization via ov search; AST function hash is auxiliary only.
- Incremental configuration uses idempotency_key commit_sha, version_chain_field decision_id, supersedes_field supersedes, and debounce_seconds 300.
- Frontmatter includes decision_id/source_repo/commit_sha/created/dedup_key; example `--0d3cebaf.md` had source_repo=昆山市民 and commit_sha=0d3cebaf9b5d5e0d029c6049c53c0c9937952602.
- The optimized category path does not retrofit existing decision memories without separate confirmation.

<!-- MEMORY_FIELDS
{
  "category": "config_file",
  "name": "memory_pipeline_config",
  "source_extraction_id": "91827230da614516830548467e24d648",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "entities"
}
-->
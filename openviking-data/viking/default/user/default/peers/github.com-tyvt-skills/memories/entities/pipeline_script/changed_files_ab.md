# changed files ab.py（实体记录）
Offline A/B script in the skills memory-pipeline that compares the `ov find` baseline with changed_files path-word-weighted reranking.
## Description
- Located at `D:\repository\skills\scripts\memory-pipeline\changed_files_ab.py`.
- Simulates consumption when frontmatter filtering is unavailable by reweighting changed file paths.
- Defines anchors data-property, delete-id, zs-table, and decision-range, each with a bug_root_cause URI and a Chinese query.
## Behavior
- `ov_find(query, limit=12)` runs `ov find <query> -u viking://user/default/memories/entities/ -n <limit>` and collects unique URIs from stdout.
- `ov_read_meta(uri)` reads target metadata through an `ov read` subprocess.
## Validation
- Used with 6 samples; the zs-table case improved from rank #6 to #2 in the title plus changed-files simulation.
- Pushed in commit `9286d0212` together with `rerank_memories.py`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "pipeline_script",
  "name": "changed_files_ab",
  "source_extraction_id": "f3b1f379600b45f5b7267d7cb199a7a7",
  "version": 1,
  "memory_type": "entities"
}
-->
# bug_root_cause消费层与小批提取 hop194 交接
This is the github.com-tyvt-skills handoff record for hop194 of the bug_root_cause consumption-layer small-batch extraction chain, where the queue stayed busy and extract was started in parallel with reindex.

## Handoff Metadata
- chain_id=bug_root_cause消费层与小批提取; hop=194; completion criteria=glob≥20 and changed_files_ab improved>0.
- §2 goal: 7 bug_root_cause writes + glob≥20 + changed_files_ab improved>0.
- §4 unfinished: once Reindex in_progress=0, run `python extract_decisions.py --wait --limit 7 --cat bug_root_cause` in `D:/repository/skills/scripts/memory-pipeline`; then `ov reindex viking://user/default/memories/entities/bug_root_cause/` (processing_mode semantic_and_vectors); then `python changed_files_ab.py` and MCP glob `bug_root_cause/**` count≥20 (current 18).
- §9 first step: read handoff; run `ov observer queue`; when Reindex in_progress=0 and ContentWrite pending significantly drops run §4; if still busy schedule hop195 within 30s.

## Queue and Glob State
- `ov observer queue` (2026-12-10 about 16:05-16:10 UTC, 2026-12-11 00:05-00:10 CST): Embedding 31/2, Semantic 0/3, AddResource 0/2, Reindex 0/1, ContentWrite 7688/8, SessionCommit 0/0 (requeued 7349), Semantic-Nodes 2217/8, TOTAL 7719/16; errors 0.
- hop193 evidence (2026-12-11 00:05): ContentWrite pending 7691/in_progress 8, Reindex in_progress 1, TOTAL pending 7721; MCP glob=18 (<20); extract/reindex/changed_files_ab not executed.
- MCP glob `viking://user/default/memories/entities/bug_root_cause` found 18 `.md` files under `-/`, `-2-0/`, `-G/`, `-V3/`, `estate-manage/` subtrees.
- Reindex stayed in_progress=1 across polls at 00:05:58, 00:06:18, 00:06:38, 00:06:58 and 00:08:18-00:10:23.

## Code Review and Results
- `extract_decisions.py`: `--wait` triggers actual writes; `write_memory.ov()` omits it to avoid server semantic-processing false timeout; config.yaml holds keywords/dedup/incremental plus categories (user selected three categories on 2026-12-10); `--cat` whitelist validated against CAT_RULES plus `decision`.
- `changed_files_ab.py`: improved=0, worse=0, same=1, anchor_not_in_pool=3; pool=12; delete-id anchor base#1/rerank#1; data-property/zs-table/decision-range anchors not in pool; rerank sort_key=baseline_rank-4*path_bonus; `ov find` does not support frontmatter.
- agent-guard rejected glob on protected container `D:\repository\skills`; must narrow path to a specific subdirectory.

## Strategy and Next Steps
- Because Reindex stayed stuck at 1, the assistant decided to run extract in parallel since writes go through the ContentWrite queue; cancelled polling job pwsh-6bd9c37ea9fc4ef6 and started background job pwsh-076b4dbcd2924845.
- Constraints: first exploration must dispatch dsh-explore read-only subagent (P0-2, unknown root/cross-module/batch≥3); use MCP glob/search/read for viking URIs, not shell `ov glob`; glob/grep must specify a concrete subdirectory path.
- Next hop: report §2/§4; verify extract results; reindex and rerun changed_files_ab to reach improved>0 and glob≥20; if still busy schedule hop195 within 30s.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tech_doc",
  "name": "brc_handoff_hop194",
  "source_extraction_id": "8134aa0ac866428eb6683e85447e97c4",
  "version": 1,
  "memory_type": "entities"
}
-->
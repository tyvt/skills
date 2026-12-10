# Summary
On 2026-12-10, an A/B evaluation compared baseline `ov find` with changed_files/path-weighted reranking using 3 known-answer queries: 'RLockUtil 分布式锁 死锁', 'AppropriateTable planDetailId fundPlanDetailId 删除', and 'zs-table fill-height 表格空白'. All baseline and reranked top3 results were empty, giving improved 0, same 3, worse 0.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: {
  "samples": [
    {
      "id": "data-property",
      "query": "RLockUtil 分布式锁 死锁",
      "baseline_top3": [],
      "rerank_top3": [],
      "anchor_b": null,
      "anchor_r": null,
      "bonus": 0.0
    },
    {
      "id": "delete-id",
      "query": "AppropriateTable planDetailId fundPlanDetailId 删除",
      "baseline_top3": [],
      "rerank_top3": [],
      "anchor_b": null,
      "anchor_r": null,
      "bonus": 0.0
    },
    {
      "id": "zs-table",
      "query": "zs-table fill-height 表格空白",
      "baseline_top3": [],
      "rerank_top3": [],
      "anchor_b": null,
      "anchor_r": null,
      "bonus": 0.0
    }
  ],
  "improved": 0,
  "same": 3,
  "worse": 0
}

<!-- MEMORY_FIELDS
{
  "event_name": "rerank_ab_evaluation",
  "goal": "Evaluate reranking search quality",
  "summary": "On 2026-12-10, an A/B evaluation compared baseline `ov find` with changed_files/path-weighted reranking using 3 known-answer queries: 'RLockUtil 分布式锁 死锁', 'AppropriateTable planDetailId fundPlanDetailId 删除', and 'zs-table fill-height 表格空白'. All baseline and reranked top3 results were empty, giving improved 0, same 3, worse 0.",
  "ranges": "36-41",
  "source_extraction_id": "1501b2b7f5414f1bb7fdcee99a2e5b2e",
  "version": 1,
  "memory_type": "events"
}
-->
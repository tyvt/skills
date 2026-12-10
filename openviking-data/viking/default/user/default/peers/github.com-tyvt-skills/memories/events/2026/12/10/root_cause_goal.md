# 根因目标
On 2026-12-10, the peer restated the bug_root_cause chain goal: write 20-30 small-batch entries with background reindexing after each batch, keep fallback-grep enabled by default, postpone full and retrofit work, and declare completion only after 7 writes, glob>=20, and a find-versus-rerank rerun showing find improvement.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...## 原始目标

20–30 条 bug_root_cause 小批 + 每批后台 reindex；fallback-grep 默认开；全量/retrofit 搁置。完成判定：7 条写入+glob≥20+find vs rerank 重跑且 find 改善。...
...
**user [peer=github.com-tyvt-skills]**: ...chain_id=bug_root_cause消费层与小批提取 hop=12 完成判定=7条+glob≥20+find改善。锁未清禁止非 dry-run extract。

## 新会话第一步

1. 读本文件 §2/§4；回报；hop=13。
2. 探针；解锁则写7+extract wait+reindex+changed_files_ab。
3. 仍 busy：≤30s 排 hop14。

<!-- MEMORY_FIELDS
{
  "event_name": "root_cause_goal",
  "goal": "Confirm batch goal",
  "summary": "On 2026-12-10, the peer restated the bug_root_cause chain goal: write 20-30 small-batch entries with background reindexing after each batch, keep fallback-grep enabled by default, postpone full and retrofit work, and declare completion only after 7 writes, glob>=20, and a find-versus-rerank rerun showing find improvement.",
  "ranges": "4,13",
  "source_extraction_id": "fe5031ef0841422ea6dd1ce8a8ac89b1",
  "version": 1,
  "memory_type": "events"
}
-->
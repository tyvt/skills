# 摘要
On 2026-12-10, the user stated that non-dry-run extract must not run until the bug_root_cause subtree write lock was cleared.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...chain_id=bug_root_cause消费层与小批提取 hop=10 完成判定=7条+glob≥20+find改善。锁未清禁止非 dry-run extract。

## 文件锚点

`scripts/memory-pipeline/extract_decisions....
...
**user [peer=github.com-tyvt-skills]**: ...build 未执行（OV 链路）。

## 已知坑与禁止重做

子树 write 锁；busy 时禁止非 dry-run extract。

## 新会话第一步

1. 读本文件 §2/§4；回报；hop=11。
2. 探针；解锁则写7+reindex+glob≥20+find/rerank。
3. 仍 busy：≤30s 排 hop12。

<!-- MEMORY_FIELDS
{
  "event_name": "extract_lock_gate",
  "goal": "Confirm extract lock gate",
  "summary": "On 2026-12-10, the user stated that non-dry-run extract must not run until the bug_root_cause subtree write lock was cleared.",
  "ranges": "12,14",
  "source_extraction_id": "42e1814582e74a54ae10bac5d841d934",
  "version": 1,
  "memory_type": "events"
}
-->
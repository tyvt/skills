# A/B 重跑已计划
On 2026-12-10, the peer listed rerunning `changed_files_ab.py` for the four find-versus-rerank anchors after the writes as pending.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...3. 写入后重跑 `changed_files_ab.py` 四锚点 find vs rerank。

**待写 7 URI（hop7）：**
- `viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause....
...
**user [peer=github.com-tyvt-skills]**: ...chain_id=bug_root_cause消费层与小批提取 hop=12 完成判定=7条+glob≥20+find改善。锁未清禁止非 dry-run extract。

## 新会话第一步

1. 读本文件 §2/§4；回报；hop=13。
2. 探针；解锁则写7+extract wait+reindex+changed_files_ab。
3. 仍 busy：≤30s 排 hop14。

<!-- MEMORY_FIELDS
{
  "event_name": "ab_rerun_planned",
  "goal": "Plan AB rerun",
  "summary": "On 2026-12-10, the peer listed rerunning `changed_files_ab.py` for the four find-versus-rerank anchors after the writes as pending.",
  "ranges": "8,13",
  "source_extraction_id": "fe5031ef0841422ea6dd1ce8a8ac89b1",
  "version": 1,
  "memory_type": "events"
}
-->
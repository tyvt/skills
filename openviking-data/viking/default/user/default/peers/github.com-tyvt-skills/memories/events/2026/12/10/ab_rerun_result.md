# A/B 重跑结果
On 2026-12-10, the peer relayed a `changed_files_ab.py` rerun result of improved=0, worse=0, same=1, and anchor_not_in_pool=3 for the four anchors.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: <path>D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop11-20261210-1832.md</path>
<type>file</type>
<content>
1: ## 交接原因与阈值证据
2:
3: - hop=11（schedule 接续）：探针 `_probe-hop11.md` 仍 **resource is busy**；glob 子树 **23** 文件（≥20）。
4:
5: ## 原始目标
6:
7: 20–30 条 bug_root_cause 小批 + 每批后台 reindex；fallback-grep 默认开；全量/retrofit 搁置。完成判定：7 条写入+glob≥20+find vs rerank 重跑且 find 改善。
8:
9: ## 已完成
10:
11: - hop=11 回报目标与 §4 待办。
12: - MCP glob `entities/bug_root_cause`：**23** 节点。
13: - 探针：**busy**。
14: - `changed_files_ab.py` 重跑：improved=0 worse=0 same=1 **anchor_not_in_pool=3**。
15: - dry-run 7 条 URI 与 hop7 一致。
16:
17: ## 未完成
18:
19: 1. 实写 7 条（URI 同 hop7）。
20: 2. 解锁后 extract `--wait` + 后台 reindex。
21: 3. 写入后重跑 changed_files_ab。
22:
23: **待写 7 URI：** hop10 交接 §4 所列 7 条 viking URI。
24:
25: ## 关键决策与约束
26:
27: chain_id=bug_root_cause消费层与小批提取；锁未清禁止非 dry-run extract。
28:
29: ## 新会话第一步
30:
31: 1. 读本文件 §2/§4；回报；hop=12。
32: 2. 探针；解锁则写7+reindex+changed_files_ab。
33: 3. 仍 busy：≤30s 排 hop13。

(End of file - total 33 lines)
</content>

<!-- MEMORY_FIELDS
{
  "event_name": "ab_rerun_result",
  "goal": "Record AB result",
  "summary": "On 2026-12-10, the peer relayed a `changed_files_ab.py` rerun result of improved=0, worse=0, same=1, and anchor_not_in_pool=3 for the four anchors.",
  "ranges": "47-54",
  "source_extraction_id": "fe5031ef0841422ea6dd1ce8a8ac89b1",
  "version": 1,
  "memory_type": "events"
}
-->
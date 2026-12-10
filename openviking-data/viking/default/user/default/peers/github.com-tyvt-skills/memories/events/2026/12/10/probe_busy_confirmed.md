# 探测繁忙已确认
On 2026-12-10, the peer reported that `_probe-hop12.md` still returned `resource is busy`, that `entities/bug_root_cause` had 23 nodes, and that the lock remained uncleared; non-dry-run extract was prohibited until unlock.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ## 交接原因与阈值证据

- hop=12（schedule 接续）：探针 `_probe-hop12.md` 仍 **resource is busy**；glob 子树 **23** 文件（≥20）。

## 原始目标

20–30 条 bug_root_cause 小批 + 每批后台 reindex；fallback-grep 默认开；全量/retrofit 搁置。完成判定：7 条写入+glob≥20+find vs rerank 重跑且 find 改善。

## 已完成

- hop=12 回报目标与 §4 待办。
- MCP glob `entities/bug_root_cause`：**23** 节点。
- 探针 `_probe-hop12.md`：**busy**。
- hop7 待写 7 URI 抽查：`-H5-c27be0a2-bug_root_cause.md` **NOT_FOUND**（子树仍无该批文件）。
- `changed_files_ab`：hop11 已跑 improved=0 anchor_not_in_pool=3；本跳锁未清未重跑。

## 未完成

1. 实写 7 条（URI 同 hop7）。
2. 解锁后 `extract_decisions.py --cat bug_root_cause --limit 7 --wait` + 后台 reindex 子树。...
...
**user [peer=github.com-tyvt-skills]**: ...chain_id=bug_root_cause消费层与小批提取 hop=12 完成判定=7条+glob≥20+find改善。锁未清禁止非 dry-run extract。

## 新会话第一步

1. 读本文件 §2/§4；回报；hop=13。
2. 探针；解锁则写7+extract wait+reindex+changed_files_ab。
3. 仍 busy：≤30s 排 hop14。

<!-- MEMORY_FIELDS
{
  "event_name": "probe_busy_confirmed",
  "goal": "Track lock status",
  "summary": "On 2026-12-10, the peer reported that `_probe-hop12.md` still returned `resource is busy`, that `entities/bug_root_cause` had 23 nodes, and that the lock remained uncleared; non-dry-run extract was prohibited until unlock.",
  "ranges": "3-7,13",
  "source_extraction_id": "fe5031ef0841422ea6dd1ce8a8ac89b1",
  "version": 1,
  "memory_type": "events"
}
-->
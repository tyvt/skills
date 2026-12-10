# 批量写入待处理
On 2026-12-10, the peer reported that seven bug_root_cause entries from hop7 remained unwritten: `viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md`, `viking://user/default/memories/entities/bug_root_cause/-H5-ca03a468-bug_root_cause.md`, `viking://user/default/memories/entities/bug_root_cause/-H5/zhi2-mobile-admin-h5-c-unlimited-43cac42c-bug_root_cause.md`, `viking://user/default/memories/entities/bug_root_cause/-C/zhi2-mobile-shimin-1ffe880b-bug_root_cause.md`, `viking://user/default/memories/entities/bug_root_cause/-C--3dee5abd-bug_root_cause.md`, `viking://user/default/memories/entities/bug_root_cause/-V3--c57b437e-bug_root_cause.md`, and `viking://user/default/memories/entities/bug_root_cause/-V3-87b10c4e-bug_root_cause.md`; the URI ending `c27be0a2-bug_root_cause.md` was NOT_FOUND and the subtree still lacked that batch.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...- hop7 待写 7 URI 抽查：`-H5-c27be0a2-bug_root_cause.md` **NOT_FOUND**（子树仍无该批文件）。
- `changed_files_ab`：hop11 已跑 improved=0 anchor_not_in_pool=3；本跳锁未清未重跑。

## 未完成

1. 实写 7 条（URI 同 hop7）。
2. 解锁后 `extract_decisions.py --cat bug_root_cause --limit 7 --wait` + 后台 reindex 子树。
3. 写入后重跑 `changed_files_ab.py` 四锚点 find vs rerank。

**待写 7 URI（hop7）：**
- `viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md`
- `viking://user/default/memories/entities/bug_root_cause/-H5-ca03a468-bug_root_cause.md`
- `viking://user/default/memories/entities/bug_root_cause/-H5/zhi2-mobile-admin-h5-c-unlimited-43cac42c-bug_root_cause.md`
- `viking://user/default/memories/entities/bug_root_cause/-C/zhi2-mobile-shimin-1ffe880b-bug_root_cause.md`
- `viking://user/default/memories/entities/bug_root_cause/-C--3dee5abd-bug_root_cause.md`
- `viking://user/default/memories/entities/bug_root_cause/-V3--c57b437e-bug_root_cause.md`
- `viking://user/default/memories/entities/bug_root_cause/-V3-87b10c4e-bug_root_cause.md`

## 关键决策与约束...

<!-- MEMORY_FIELDS
{
  "event_name": "batch_writes_pending",
  "goal": "Track pending writes",
  "summary": "On 2026-12-10, the peer reported that seven bug_root_cause entries from hop7 remained unwritten: `viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md`, `viking://user/default/memories/entities/bug_root_cause/-H5-ca03a468-bug_root_cause.md`, `viking://user/default/memories/entities/bug_root_cause/-H5/zhi2-mobile-admin-h5-c-unlimited-43cac42c-bug_root_cause.md`, `viking://user/default/memories/entities/bug_root_cause/-C/zhi2-mobile-shimin-1ffe880b-bug_root_cause.md`, `viking://user/default/memories/entities/bug_root_cause/-C--3dee5abd-bug_root_cause.md`, `viking://user/default/memories/entities/bug_root_cause/-V3--c57b437e-bug_root_cause.md`, and `viking://user/default/memories/entities/bug_root_cause/-V3-87b10c4e-bug_root_cause.md`; the URI ending `c27be0a2-bug_root_cause.md` was NOT_FOUND and the subtree still lacked that batch.",
  "ranges": "6-12",
  "source_extraction_id": "fe5031ef0841422ea6dd1ce8a8ac89b1",
  "version": 1,
  "memory_type": "events"
}
-->
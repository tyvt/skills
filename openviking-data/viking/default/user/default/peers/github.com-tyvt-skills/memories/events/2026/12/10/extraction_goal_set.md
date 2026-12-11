# 摘要
于 2026-12-10, the bug_root_cause consumption chain goal was set to process 20-30 bug_root_cause small batches with one background reindex per batch, keep fallback-grep enabled by default, defer full and retrofit work, and accept completion only after 7 writes, glob at least 20, verify_written=0, and a find-vs-rerank rerun showing improved find.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...## 原始目标

20–30 条 bug_root_cause 小批 + 每批后台 reindex；fallback-grep 默认开；全量/retrofit 搁置。完成判定：7 条写入 + glob≥20 + find vs rerank 重跑且 find 改善。

## 已完成

- hop=22：读 hop21 交接 §2/§4；回报目标与待办。
- tree bug_root_cause depth≤2 → 23 entries。
- ov reindex → CONFLICT。

## 未完成

1. reindex 无 CONFLICT 后：`python extract_decisions.py --cat bug_root_cause --limit 7 --wait`（cwd=scripts/memory-pipeline）。
2. 写入后 `ov reindex` 子树；`python changed_files_ab.py`。
3. 验收：glob≥20、verify_written=0、find 改善。

待写 7 URI 见 hop21 文档。

## 关键决策与约束

chain_id=bug_root_cause消费层与小批提取 hop=22。busy=CONFLICT。ov.exe=C:\Program Files\Python310\Scripts\ov.exe。

## 文件锚点

scripts/memory-pipeline/extract_decisions.py、changed_files_ab.py、write_memory.py。

## 验证状态

extract/changed_files_ab 未执行（reindex busy）；验收未达成。

## 已知坑与禁止重做

busy 时禁止 extract 实写与 MCP 逐条 write。

## 新会话第一步

1. 读本文件 §2/§4；hop=23。
2. ov reindex 无 CONFLICT → extract --wait + changed_files_ab。
3. 仍 busy → ≤30s 排 hop24。
**assistant [peer=github.com-tyvt-skills]**: 汇报目标与 §4 待办，并检查 reindex 状态以推进 extract。


<!-- MEMORY_FIELDS
{
  "event_name": "extraction_goal_set",
  "goal": "Record extraction goal",
  "summary": "On 2026-12-10, the bug_root_cause consumption chain goal was set to process 20-30 bug_root_cause small batches with one background reindex per batch, keep fallback-grep enabled by default, defer full and retrofit work, and accept completion only after 7 writes, glob at least 20, verify_written=0, and a find-vs-rerank rerun showing improved find.",
  "ranges": "4-12",
  "source_extraction_id": "b2526a71580b4bed850525de8b7a94ff",
  "version": 1,
  "memory_type": "events"
}
-->
# 摘要
2026-12-10 的 hop46 中，`extract --limit 7 --wait` 的首条 URI `-H5-c27be0a2-bug_root_cause.md` 重试 2 次仍返回 OpenViking API Error 并触发 traceback，written=0；子树 reindex 也返回 CONFLICT。
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...`ov reindex` 子树 → **CONFLICT**。extract `--wait` 首 URI 重试 2 次仍 API Error，traceback，**written=0**。

## 原始目标...
...
**user [peer=github.com-tyvt-skills]**: ...- MCP glob：22 个 .md（≥20）。
- extract --limit 7 --wait：首条 -H5-c27be0a2 失败。

## 未完成

1. 队列缓解且无 CONFLICT 后 `python extract_decisions.py --cat bug_root_cause --limit 7 --wait`。
2. reindex + `changed_files_ab.py` + find/rerank。

待写 7 URI 同 hop45 §4。...

<!-- MEMORY_FIELDS
{
  "event_name": "bug_root_cause首条提取失败",
  "goal": "记录提取失败",
  "summary": "2026-12-10 的 hop46 中，`extract --limit 7 --wait` 的首条 URI `-H5-c27be0a2-bug_root_cause.md` 重试 2 次仍返回 OpenViking API Error 并触发 traceback，written=0；子树 reindex 也返回 CONFLICT。",
  "ranges": "4,7-8",
  "source_extraction_id": "610a6f01aba64e768011c178fea4424d",
  "version": 1,
  "memory_type": "events"
}
-->
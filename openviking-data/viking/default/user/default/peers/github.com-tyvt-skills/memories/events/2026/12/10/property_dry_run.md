
# 摘要
的 Phase2 写链 dry run 在 estate-manage/zhi2-property 上报告 written=0 skipped=10。由于没有 extract_state.json、且去重 fail-open，最可能的原因是 check() 校验错误。
# 2026-12-10（星期四）聊天记录：
**user [peer=github.com-tyvt-skills]**: [estate-manage/zhi2-property] written=0 skipped=10
[��ס�����/zhi2-property] written=0 skipped=1
[summary] repos=2 written=0 skipped=11
**assistant [peer=github.com-tyvt-skills]**：10 条全部被跳过（未写入）。我需要查明原因——要么状态文件里已有它们，要么 `_ov_search_dup` 过度匹配。让我检查去重函数和状态。
**user [peer=github.com-tyvt-skills]**: ===== extract_state.json =====
(not exist)
===== _ov_search_dup / make_memory =====
        return False...
...
**assistant [peer=github.com-tyvt-skills]**：没有状态文件——因此这 10 次跳过都来自 `_ov_search_dup(ck)` 过度匹配或 `check()` 错误。让我读取 `_ov_search_dup` 的定义。
...
**assistant [peer=github.com-tyvt-skills]**： `ov search` 失败（上游 LiteLLM HTTP 500），所以  `_ov_search_dup` 返回 False（保守）——这不是跳过的原因。这 10 次跳过必然来自 `check()`。让我检查 `check()` 并埋点输出跳过原因。


<!-- MEMORY_FIELDS
{
  "event_name": "property_dry_run",
  "goal": "Test decision write chain",
  "summary": "A dry run of the Phase2 write chain on estate-manage/zhi2-property reported written=0 skipped=10. With no extract_state.json present and dedup failing open, the likely cause was check() validation errors.",
  "ranges": "82-84,93,111",
  "source_extraction_id": "7b2ef46722824409a94801757a22a514",
  "version": 1,
  "memory_type": "events"
}
-->
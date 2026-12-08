# Summary
On 2026-12-07, cn_broad_signal.py showed evaluate_cn_broad_buy(snapshot, *, buy_only=False), and the assistant found that its earlier positional buy_only call would fail, so correction was started.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...D:\repository\fund\cn_broad_signal.py:131 | def evaluate_cn_broad_buy(snapshot, *, buy_only=False):
D:\repository\fund\cn_broad_signal.py:314 |     return {
D:\repository\fund\cn_broad_signal.py:327 | def vectorized_cn_broad_buy_mask(panel, index_code):...
...
**assistant [peer=github.com-tyvt-fund]**: `evaluate_cn_broad_buy(snapshot, *, buy_only=False)` 接受 keyword-only 参数，因此我原先的位置传参调用会出错。正在修正。

<!-- MEMORY_FIELDS
{
  "event_name": "keyword_arg_fix",
  "goal": "Fix keyword-only call",
  "summary": "On 2026-12-07, cn_broad_signal.py showed evaluate_cn_broad_buy(snapshot, *, buy_only=False), and the assistant found that its earlier positional buy_only call would fail, so correction was started.",
  "ranges": "55-56,61",
  "source_extraction_id": "4cf38729dece4cc085429b725d97e9a0",
  "version": 1,
  "memory_type": "events"
}
-->
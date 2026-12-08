# Summary
The user selected the strict two-condition semantics proposed for the 980081 backtest, requiring only that dividend yield minus the 10-year government bond yield exceed 3 percentage points and that PE percentile be below 20%.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: I've confirmed the key facts, and there's a hard blocker that changes what's possible — I need your decision before proceeding.

**What I found:**
- **980081 (国证价值100)** has **no dividend yield or PE history** in any current source: zero rows in the local `cn_index_indicator` table (only 000688/000906/H30269/000922/930955 exist), no cache files, and the CNIndex API returns 404. This is the exact reason 980081 was deferred back on 12-05.
- Your requested buy indicator (股息率−10年期国债利差 > 3个百分点, PE分位 < 20%) depends precisely on those two missing series.
- The buy logic (`dividend_data.py:224` `is_buy_signal`) currently has more gates than just these two (利差分位、价格位置、回撤、股息可持续性), and defaults to "B 闸门" mode.

So I can't backtest 980081 with this indicator as-is. Let me get your call on scope and rule semantics:
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"scope980081","selected":[],"custom":"国证指数官网和东财都没有这个数据？"},{"id":"ruleSemantics","selected":["严格只用这两条"]}]}
**assistant [peer=github.com-tyvt-fund]**: Good — rule semantics settled (strict two conditions only). Your question deserves a real answer, not my earlier guess. Let me probe both sources directly with correct endpoints.

<!-- MEMORY_FIELDS
{
  "event_name": "strict_buy_rules",
  "goal": "Settle backtest rule scope",
  "summary": "The user selected the strict two-condition semantics proposed for the 980081 backtest, requiring only that dividend yield minus the 10-year government bond yield exceed 3 percentage points and that PE percentile be below 20%.",
  "ranges": "58-60",
  "source_extraction_id": "b760810e2f8f41eaaa16543adecacfb7",
  "version": 1,
  "memory_type": "events"
}
-->
# Summary
On 2026-12-08, the assistant directly tested the real evaluation path for the dividend B-gate intraday warning instead of relying on the handoff hypothesis that dividend_data.py:391-401 returns a dict missing pct_below_high. build_signal_history('H30269') returned a 3165-row panel with close 11390.04, pct_below_high≈0.0198, and is_buy False, and the live quote was present, so that empty-panel early-return branch was ruled out as the reason '盘中预警' was absent from trade_inception_present.html. The assistant then began checking whether buy_eval already had the live-quote override applied when build_intraday_warning was called at core.py:223.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
keys: ['close', 'data_date', 'div_yield_spike', 'dividend_yield', 'history_days', 'history_start', 'index_date', 'is_buy', 'lookback_high_price', 'lookback_low_price', 'panel', 'pct_above_low', 'pct_below_high', 'pe', 'pe_percentile', 'range_high_price', 'range_low_price', 'spread', 'spread_10y_max', 'spread_10y_min', 'spread_10y_percentile', 'spread_10y_sample_days', 'spread_percentile', 'year_range_position']
panel None: False len: 3165
close: 11390.04 pbh: 0.019816166694347936 is_buy: False

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: panel 和 quote 确实拿到了。所以根因不在早退分支。接下来追查 `build_intraday_warning` 在生产路径上是否真的被调用。

<!-- MEMORY_FIELDS
{
  "event_name": "intraday_warning_probe",
  "goal": "Diagnose missing intraday warning",
  "summary": "On 2026-12-08, the assistant directly tested the real evaluation path for the dividend B-gate intraday warning instead of relying on the handoff hypothesis that dividend_data.py:391-401 returns a dict missing pct_below_high. build_signal_history('H30269') returned a 3165-row panel with close 11390.04, pct_below_high≈0.0198, and is_buy False, and the live quote was present, so that empty-panel early-return branch was ruled out as the reason '盘中预警' was absent from trade_inception_present.html. The assistant then began checking whether buy_eval already had the live-quote override applied when build_intraday_warning was called at core.py:223.",
  "ranges": "114-115",
  "source_extraction_id": "6e6c70dc258f4aaa8c12e47172e25659",
  "version": 1,
  "memory_type": "events"
}
-->
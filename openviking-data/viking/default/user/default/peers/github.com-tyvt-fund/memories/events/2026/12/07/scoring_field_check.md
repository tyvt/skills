# Summary
On 2026-12-07, code scans found `ma_slope_pct` in `signal_scoring.py:97` `_trend_component` and included in `compute_signal_strength` at :129, while `signal_enrich.py:26` imports `compute_signal_strength` and `detect_near_buy`; the assistant flagged that `ma_slope_pct` may affect scoring and needed an `is_buy` impact check before display cleanup.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
(no output)
[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: grep 结果为空，说明 `ma_slope_pct`、`below_ma` 不在 `cyb_signal.py` 的展示文本中。它们可能出现在其他位置，因此我需要定位它们的实际渲染点。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=186; skippedFiles=144; skipReasons={"excluded":3,"pattern":143}; matchedObserved=33; matchedTotal=33.]
D:\repository\fund\backtest_buy_signals.py: count=4
D:\repository\fund\backtest_trade_signals.py: count=3
D:\repository\fund\cn_broad_data.py: count=7
D:\repository\fund\cyb_data.py: count=7
D:\repository\fund\drop_to_buy.py: count=3
D:\repository\fund\live_snapshot.py: count=2
D:\repository\fund\price_position.py: count=3
D:\repository\fund\signal_scoring.py: count=1
D:\repository\fund\us_index_data.py: count=3
[Notice: 9 items displayed; complete=true; TruncatedBy: none; nextOffset=9; omitted=0; total=9; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: `cyb_signal.py` 和 HTML 文件都没有引用它们。我接下来查 `drop_to_buy.py` 和 `signal_scoring.py` 中实际渲染这些字段的位置。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=1; skippedFiles=0; skipReasons={}; matchedObserved=3; matchedTotal=3.]
[Notice: Match starts at D:\repository\fund\drop_to_buy.py:318; context follows.]
D:\repository\fund\drop_to_buy.py:315 |                 "pct_above_low": pct_above_low,
D:\repository\fund\drop_to_buy.py:316 |                 "pct_below_high": pct_below_high,
D:\repository\fund\drop_to_buy.py:317 |                 "year_range_position": year_range,
D:\repository\fund\drop_to_buy.py:318 |                 "ma_slope_pct": ma_slope,
D:\repository\fund\drop_to_buy.py:319 |             }
D:\repository\fund\drop_to_buy.py:320 |         )["is_buy"]
D:\repository\fund\drop_to_buy.py:321 |
D:\repository\fund\drop_to_buy.py:322 |     return _estimate_buy_trigger(check_factor)
D:\repository\fund\drop_to_buy.py:323 |
D:\repository\fund\drop_to_buy.py:324 |
[Notice: Match starts at D:\repository\fund\drop_to_buy.py:405; context follows.]
D:\repository\fund\drop_to_buy.py:402 |             snap["year_range_position"] = range_position_for_simulated_close(
D:\repository\fund\drop_to_buy.py:403 |                 panel, idx, new_close, BUY_RANGE_LOOKBACK_DAYS
D:\repository\fund\drop_to_buy.py:404 |             )
D:\repository\fund\drop_to_buy.py:405 |             snap["ma_slope_pct"] = ma_slope_for_simulated_close(
D:\repository\fund\drop_to_buy.py:406 |                 panel, idx, new_close, trend_ma_days, trend_slope_days
D:\repository\fund\drop_to_buy.py:407 |             )
D:\repository\fund\drop_to_buy.py:408 |         return evaluate_signal(key, snap)["is_buy"]
D:\repository\fund\drop_to_buy.py:409 |
D:\repository\fund\drop_to_buy.py:410 |     return _estimate_buy_trigger(check_factor)
D:\repository\fund\drop_to_buy.py:411 |
[Notice: Match starts at D:\repository\fund\drop_to_buy.py:464; context follows.]
D:\repository\fund\drop_to_buy.py:461 |                 "pct_above_low": pct_above_low,
D:\repository\fund\drop_to_buy.py:462 |                 "pct_below_high": pct_below_high,
D:\repository\fund\drop_to_buy.py:463 |                 "year_range_position": year_range,
D:\repository\fund\drop_to_buy.py:464 |                 "ma_slope_pct": ma_slope,
D:\repository\fund\drop_to_buy.py:465 |             }
D:\repository\fund\drop_to_buy.py:466 |         )["is_buy"]
D:\repository\fund\drop_to_buy.py:467 |
D:\repository\fund\drop_to_buy.py:468 |     return _estimate_buy_trigger(check_factor)
D:\repository\fund\drop_to_buy.py:469 |
D:\repository\fund\drop_to_buy.py:470 |
[Notice: 3 items displayed; complete=true; TruncatedBy: none; nextOffset=3; omitted=0; total=3; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=1; skippedFiles=0; skipReasons={}; matchedObserved=1; matchedTotal=1.]
[Notice: Match starts at D:\repository\fund\signal_scoring.py:97; context follows.]
D:\repository\fund\signal_scoring.py:94 |
D:\repository\fund\signal_scoring.py:95 | def _trend_component(snapshot: dict) -> float:
D:\repository\fund\signal_scoring.py:96 |     """趋势维度 0-20：MA 斜率向上得分高，低位震荡给予部分分数。"""
D:\repository\fund\signal_scoring.py:97 |     slope = snapshot.get("ma_slope_pct")
D:\repository\fund\signal_scoring.py:98 |     year_range = snapshot.get("year_range_position")
D:\repository\fund\signal_scoring.py:99 |     if slope is None:
D:\repository\fund\signal_scoring.py:100 |         base = 50.0
D:\repository\fund\signal_scoring.py:101 |     else:
D:\repository\fund\signal_scoring.py:102 |         # -3% ~ +3% 斜率映射到 0~100
D:\repository\fund\signal_scoring.py:103 |         base = _clamp((float(slope) + 0.03) / 0.06 * 100)
[Notice: 1 item displayed; complete=true; TruncatedBy: none; nextOffset=1; omitted=0; total=1; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: 这很重要：`signal_scoring.py:97` 在**评分**中使用了 `ma_slope_pct`。接下来我会检查这个评分是否影响 `is_buy`，同时查看 `cyb_signal` 的展示部分。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=186; skippedFiles=144; skipReasons={"excluded":3,"pattern":143}; matchedObserved=3; matchedTotal=3.]
D:\repository\fund\signal_enrich.py:26 | from signal_scoring import compute_signal_strength, detect_near_buy
D:\repository\fund\signal_scoring.py:95 | def _trend_component(snapshot: dict) -> float:
D:\repository\fund\signal_scoring.py:129 |         + _trend_component(snapshot)
[Notice: 3 items displayed; complete=true; TruncatedBy: none; nextOffset=3; omitted=0; total=3; failed=0.]

<!-- MEMORY_FIELDS
{
  "event_name": "scoring_field_check",
  "goal": "Check scoring safety",
  "summary": "On 2026-12-07, code scans found `ma_slope_pct` in `signal_scoring.py:97` `_trend_component` and included in `compute_signal_strength` at :129, while `signal_enrich.py:26` imports `compute_signal_strength` and `detect_near_buy`; the assistant flagged that `ma_slope_pct` may affect scoring and needed an `is_buy` impact check before display cleanup.",
  "ranges": "135-179",
  "source_extraction_id": "8f5cac3b9b344d9db417ecad95d7c934",
  "version": 1,
  "memory_type": "events"
}
-->
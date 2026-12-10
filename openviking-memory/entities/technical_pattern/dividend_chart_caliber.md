# Dividend Index Chart vs Intraday Price Caliber Gap（记录）
In the fund backtest project, the HTML chart level is about twice the intraday suggestion-card price because the two displays use different index calibers, not because of a data error.

## Symptom And Root Cause
- On 2026-12-07 the user reported dividend index closing levels above 20000 versus intraday around 12000, a nearly 2x gap affecting all three dividend indices.
- Root cause: the chart plots the total-return index level (dividends reinvested) while the intraday card shows the price index level (excluding dividends); this is a normal caliber difference, not a data error.
- The intraday card shows 11,927.46, the real-time price index level from Tencent quote field[3] (backtest_html.py:1027-1041).
- The chart line shows 23,683.2, the total-return index level from the backtest baseline total_return_close merged in dividend_data.py:188-221.
- Index 930955 compounds roughly 5% annual dividends for over ten years, making its level about 2x the price index; H30269, 000922 and 930955 all have total-return codes configured.

## Code Chain
- Backtest valuation uses total return: attach_total_return_close fetches total-return history and renames it to total_return_close (dividend_data.py:215), used for trades and market value (backtest_trade_signals.py:561,574; buy_amount_ranking.py:129; backtest_break_even.py:151).
- Intraday price comes from the Tencent v_xxx quote string field 3 (current price), a pure price index level.
- The chart series reads row["close"] (backtest_html.py:307), which carries total-return magnitude; the exact line converting close to total-return level was not pinned down.
- price_col is "close" throughout _iter_backtest_configs (backtest_buy_signals.py:773,797,810); dividend panels go through cn_broad_panel -> build_cn_broad_valuation_history, and index_meta.py:50,76 call get_dividend_total_return_code.

## Decision And Status
- On 2026-12-07 the user decided to keep backtest computation data unchanged while the HTML chart must use live price-index data aligned with intraday real-time prices (see preference "回测面板展示口径对齐").
- To make the two comparable, only the chart side can be switched to price index; Tencent/market feeds have no real-time total-return level.
- This session only completed root-cause location and code exploration; no production code was changed yet.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "dividend_chart_caliber",
  "source_extraction_id": "7c04abc1087e4f2aacabae2b49dc4dab",
  "version": 1,
  "memory_type": "entities"
}
-->
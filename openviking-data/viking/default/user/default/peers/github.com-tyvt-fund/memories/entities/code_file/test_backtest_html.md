# test_backtest_html.py
tests/test_backtest_html.py is the pytest suite for generated fund backtest HTML and daily advice behavior.

## Coverage
- The file header imports `DAILY_ADVICE_END`, `DAILY_ADVICE_START`, `_advice_change_and_amount`, `_parse_conditions`, `_table_to_series`, `_write_block`, `build_advice_by_code`, `render_backtest_html`, and `render_daily_advice_block`; helper `_daily_frame` constructs daily frames from close lists with dates from 2020-01-01.
- Earlier tests parse realtime advice for 399006, check amount and multiplier, and validate `ma200` length and lookback semantics.
- On 2026-12-08, the test file was updated to import `build_advice_by_date`, rename the old hop1 test so it would not be collected, and append new date-based and HTML-hook assertions after an initial edit failed on reversible escapes.
- The plan required `build_advice_by_date` to be tested for first day, insufficient lookback, dual-innovation vs non-dual indices, and date key format.

## Verification
- On 2026-12-08, `pytest` reported 21 passed with one DeprecationWarning at `backtest_html.py:588` for an invalid escape sequence.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "test_backtest_html",
  "source_extraction_id": "d617b639fad84382a516af21d0e9c9c4",
  "version": 1,
  "memory_type": "entities"
}
-->
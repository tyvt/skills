# Fund Repository
D:\repository\fund is a Python investment-push project with backtests, trading-panel HTML artifacts, and tests.

## Project Identity
- Worktree `D:\repository\fund`; origin `https://github.com/tyvt/fund` via `wincred`; as of 2026-12-07 `master` tracked `origin/master`; `backtest_html.py` and `web/advice_engine.js` were tracked. On 2026-12-09 the generated backtest outputs under `output/` were ignored by `.gitignore:33`, and local commit `f7a10fb` changed `buy_amount_config.py` but push to `origin/master` failed because github.com:443 timed out.
- No build flow exists: no root `package.json`, npm build, Makefile, or packaging; the project is pure HTML/JS/Python.

## Index Configuration
- `config/indices.py`: price `H30269` CSI Dividend Low Vol, `000922` CSI Dividend, `930955` Dividend Low Vol 100; total-return `H20269`/`H00922`/`H20955` via `get_dividend_total_return_code`.
- `KC50_INDEX` is `000688` STAR 50; `CYB_INDEX` is `399006` ChiNext; `NDX_INDEX` is `NDX` Nasdaq-100 since 2010-01-01; `SPX_INDEX` is `SPX` S&P 500 since 2013-01-01.
- `CN_BROAD_INDICES` is STAR 50; `US_INDEX_KEYS` are `ndx` and `spx`.
- `select_indices(codes=None)` returns all `INDICES` with no codes, known items in request order otherwise, and raises `ValueError` for unknown codes.

## Signal Helpers
- `dividend_data.py:240-252` B gate uses only spread percentile and PE percentile; the price-position early return is skipped.
- `price_position.py:96` defines `pct_below_high=1-close/high_n` (0-1, larger means farther below the 252-day high); `price_position.py:256` defines `pct_below_high_for_simulated_close`.
- `sell_trailing.py:8` defines `row_field(row, name, default=None)`.
- On 2026-12-09 `buy_amount_config.py:resolve_simulate_amount` returns `base_amt` immediately for `NDX` and `SPX`, so those codes skip change scaling, the 0.5-2x multiplier, and annual-budget handling; other codes keep the prior scaling path.

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "fund_repository",
  "source_extraction_id": "e17b22a8d9f845d8b306d5cf106a1842",
  "peer_id": "github.com-tyvt-fund",
  "version": 57,
  "memory_type": "entities"
}
-->
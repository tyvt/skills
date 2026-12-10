# backtest html.py（实体记录）
backtest_html.py is the fund repository Python file at D:\repository\fund\backtest_html.py that generates backtest HTML pages with embedded advice snapshots.

## Advice And Rendering
- `build_advice_by_date(chart_payload: dict, inline_by_code: dict)` pre-generates snapshots by code/date containing `changePct`, `conditions`, and `addonMult`; HTML embeds data as `window.__ADVICE_INLINE__` and snapshots as `const ADVICE_BY_DATE`.
- `buildAdviceTipLines(code, date, close)` reads `ADVICE_BY_DATE[code][date]` and renders date, point, `changePct`, condition lines, and add-on line.
- Codes 399006 and 000688 save `addonMult` only when the D-day "drawdown add-on"/"回撤加码" condition detail yields a multiplier >1; >20% maps to 2, >30% maps to 3.
- Multipliers are displayed only for 399006/000688 when `addonMult` is finite and >1; integer multipliers show as integers, non-integers with two decimals; decimal multiplier suggestion logic in the add-on path was removed.
- Index options are ChiNext Index/创业板指 (399006), STAR 50/科创50 (000688), Nasdaq-100 (NDX), S&P 500 (SPX), CSI Dividend Low Volatility/中证红利低波动 (H30269), CSI Dividend/中证红利 (000922), and Dividend Low Volatility 100/红利低波100 (930955); period options are all, ytd, 1y, 3y, 5y, 10y, custom; granularity labels are year/month/day.

## Chart And Filters
- The generated chart uses `<div id="chart"></div>`; the legend says blue line is closing price, green dots are buys, red dots are sells, x-axis is days, and users can wheel-zoom, drag-pan, or filter by date.
- Defaults are `DEFAULT_GRANULARITY='day'` and `DEFAULT_PERIOD='ytd'`; `getSeriesStartDate` uses the first date or `DEFAULT_START`, `getSeriesEndDate` uses the last date or `DEFAULT_END`; ytd sets start to the end year plus `-01-01`, while 1y/3y/5y/10y call `shiftYears`.
- `_table_to_series(table)` returns `dates`, `closes`, `buys`, `sells`, `buy_amounts`, `ma200`, and `cond_by_date`; empty tables return empty lists and `{}`.
- It parses `cond_json` when present and ignores TypeError/ValueError, converts `close` to float or None, marks buys as `buy == "买入"`, marks sells as `sell in ("卖出", True)`, and records buy amounts only for actual buys.
- 200-day MA uses `rolling(200, min_periods=200).mean()`, so the first 199 values are None; `build_chart_payload(daily_tables)` keys each payload by `code` and adds `name`, `code`, and the series; `_ADVICE_CEIL_RE` matches `买入需≤` followed by a numeric amount.

<!-- MEMORY_FIELDS
{
  "category": "code_file",
  "name": "backtest_html_py",
  "source_extraction_id": "b718d6547ba340e4a87f1e0a5d425824",
  "peer_id": "github.com-tyvt-fund",
  "version": 4,
  "memory_type": "entities"
}
-->
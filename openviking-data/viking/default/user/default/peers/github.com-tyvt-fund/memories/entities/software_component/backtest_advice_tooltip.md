# Backtest Advice Tooltip
The backtest HTML advice tooltip pipeline stores per-day advice snapshots and renders tooltip lines from them in generated trade panels.

## Generation And Data Flow
- `backtest_html.py:476` `build_advice_by_date(chart_payload, inline_by_code)` pre-generates per-trading-day snapshots `{code: {date: {changePct, conditions, mult}}}` and imports `change_multiplier` from `buy_amount_change`.
- `backtest_html.py:604` calls `build_advice_by_date(payload, inline_by_code)`, JSON-serializes the result with `</` escaped as `<\/`, and injects `const ADVICE_BY_DATE = ...` at `:685`; `DEFAULT_GRANULARITY` is `day`.
- The reload path at `backtest_html.py:1450-1462` rebuilds `advice_by_date` and regex-replaces the single `const ADVICE_BY_DATE` block in generated HTML.
- `backtest_html.py:1160-1168` `buildAdviceTipLines(code, date)` reads `ADVICE_BY_DATE[code][date]`, emits `涨跌幅` from `card.changePct`, and then renders `card.conditions`.
- `backtest_html.py:5` imports `re`; `out["cond_json"]` appears near `:1050`, and the generated HTML was not tracked in the `TRACKED` check.

## Rendering And Labels
- Tooltip rows use pass marks `c.passed ? '✓' : '✗'`, the `建议倍数` line, multiline CSS `white-space:pre-line`, and `tipLines.join('\n')`.
- Index conditions differ: dividend uses `股息分位`/`PE分位`; STAR 50 uses `三角债分位`/`120日低`/`252日高`/`价格位置`/`PE分位`; ChiNext uses `PEG`/`30日低`/`PE分位`/`回撤加码`; US uses `趋势分位`/`趋势辅助`.
- `backtest_html.py:704` defines `GRANULARITY_LABELS = { year: '年', month: '月', day: '日' }`; `formatPeriodLabel(key, granularity)` at `:1044` returns `key + '年'` for year, `y + '年' + parseInt(m, 10) + '月'` for month, and raw `key` for day.
- `backtest_buy_signals.py:_criteria_to_rows` skips non-applicable criteria and flattens `display_rows` into `{name, passed, detail}` rows, using `detail` or `—` when absent.
- `backtest_html.py` writes `generatedAt`/`byCode` with parsed conditions in advice sidecars, prefers real D-day criteria with recompute fallback, and adds `mult` only for `399006`/`000688`.

## Tests And Legacy Path
- On 2026-12-09 `tests/test_backtest_html.py` has 469 lines: `_legacy_hop1_render_html_advice_tooltip_hooks` starts at `:353`, `test_build_advice_by_date_per_day` at `:381`, `test_build_advice_by_date_recompute_and_lookback` at `:404`, `test_build_advice_by_date_uses_daily_conditions` at `:424`, and `test_render_html_advice_tooltip_hooks_by_date` at `:453`.
- `test_build_advice_by_date_per_day` checks `399006` changePct `None`/`+10%`/`-10%` and mult `1.0`/`<1.0`/`>1.0`, with `000001` mult `None`.
- `test_build_advice_by_date_recompute_and_lookback` checks low-point recompute with lookback 2; `test_build_advice_by_date_uses_daily_conditions` checks daily-condition use.
- The by-date tooltip test asserts `const ADVICE_BY_DATE`, `tipLines: function (date)`, `buildAdviceTipLines(code, date)`, absence of `AE.getCurrentCard`, `涨跌幅`, pass marks, `code === '399006' || code === '000688'`, `建议倍数`, and `white-space:pre-line`.
- Legacy realtime facts remain historical: `web/advice_engine.js` had `computeCard` returning `{changePct(实时), mult, signal, conditions}`, `renderCard` writing DOM, `window.AdviceEngine` exposing load/refresh/computeCard/_state, and load running on DOMContentLoaded; `DAILY_ADVICE_BY_CODE` was only referenced in a `typeof` check while actual data came from `__ADVICE_INLINE__.basis`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_component",
  "name": "backtest_advice_tooltip",
  "source_extraction_id": "5041107f8a6541a483f48814d65cbed4",
  "version": 1,
  "memory_type": "entities"
}
-->
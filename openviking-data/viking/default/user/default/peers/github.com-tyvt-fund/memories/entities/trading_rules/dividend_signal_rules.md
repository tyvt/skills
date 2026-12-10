# Dividend Signal Rules（记录）
The dividend signal rules are the repository's dividend buying, add-on, and evaluation logic in `config/dividend.py` and `core.py`.

## Buy Thresholds
- `config/dividend.py` says dividend indices have buy thresholds but no sell point; thresholds were tuned with a 2016-2025 backtest.
- Default dividend buy thresholds include spread > 0.028, spread percentile >= 38, PE percentile <= 72, spread percentile window 756/min days 60, 10Y spread window 2520/min days 504/high percentile >= 75, history start 20150101, max above low 0.05, low lookback 90, high lookback 252, and min drawdown from high 0.12.
- As shown on 2026-12-07, `config/dividend.py` per-index defaults set `H30269`, `000922`, and `930955` to `buy_spread_percentile_min=40`, `buy_pe_percentile_max=74`, `buy_max_above_low_pct=None`, and `buy_min_drawdown_from_high_pct=0.10`; `None` makes `price_position_ok` always true for those indices.
- Comments say `000922` first-phase reuses the four `H30269` settings and `930955` first-phase reuses the four `000922` settings, both pending separate backtest tuning.
- These `get_dividend_signal_config` per-index thresholds supersede the older global values for those fields on the three configured dividend indices; they are distinct from the `B` gate thresholds.

## Gates And Env
- The 2026-12-06 locked B rule uses a short percentile gate with spread floor 20 and PE ceiling 90 on the 0-100 scale for `H30269`, `000922`, and `930955`; buy mode defaults to `B` with env overrides `DIVIDEND_<code>_BUY_GATE_MODE` and `DIVIDEND_BUY_GATE_MODE`.
- `get_dividend_signal_config(index_code)` resolves defaults plus env overrides in the order `DIVIDEND_<code>_<suffix>`, then `DIVIDEND_<suffix>`, with legacy aliases for spread and PE; `buy_low_lookback_days` and `buy_high_lookback_days` are the only integer keys.
- Sustainability guards shown on 2026-12-07 include `DIVIDEND_BUY_MAX_YIELD_SPIKE=1.50`, `DIVIDEND_YIELD_SPIKE_LOOKBACK_DAYS=252`, `DIVIDEND_BUY_MIN_PE=5.0`, `DIVIDEND_SUSTAINABILITY_ENABLED=True`, `DIVIDEND_BUY_NEAR_YEAR_LOW_SPREAD_MIN_RELAX=0.012`, `DIVIDEND_BUY_EXTREME_YEAR_LOW_RANGE_PCT=0.05`, and `DIVIDEND_YIELD_SPIKE_WAIVE_RANGE_PCT=0.10`.

## Add-Ons And Evaluation
- Add-on ladders use strict `>` thresholds: dividend `H30269`/`000922` are `>0.20→3.0` and `>0.10→2.0`, `930955` is `>0.08→2.0`, and dual innovation `399006`/`000688` are `>0.30→3.0` and `>0.20→2.0`; the 10x deep-pit heavy position was explicitly rejected on 2026-12-07, and `get_addon_ladder` returns `None` for other codes.
- `core.py` builds dividend signal evaluation through `build_dividend_signal_eval`, checks spread/PE percentiles and dividend sustainability, applies `describe_dividend_b_gate`, and uses that shared gate description for panel text and production decisions, with `veto` returned for non-whitelist or explicit veto mode.
- In the 2026-12-08 dividend evaluation code, `build_dividend_signal_eval` is called with `index_code`, `buy_eval`, `spread`, `spread_percentile`, and `pe_percentile`; `dividend_drop_to_buy` is called with `panel=buy_eval.get("panel")`; `effective_max_above_low_pct` uses `buy_max_above_low_pct`, `year_range_position`, near-year-low range/relax keys, and mid-range position/max-above-low keys; `effective_drawdown_threshold` uses `buy_min_drawdown_from_high_pct`, `year_range_position`, and near-year-low range; `build_buy_price_ceilings` uses `buy_max_year_range_pct` with low/high lookback defaults 60/252; `format_buy_trigger_line` uses `drop`, `signal_eval["is_buy"]`, rise breaks, close, and price ceilings, and its output is stored as `drop_to_buy_line` and `buy_trigger_line` alongside `drop_to_buy` and `rise_breaks_buy`.
- The dividend evaluation path imports `enrich_signal_buy_amount` from `buy_amount_config`, `is_buy_signal_row` from `dividend_data`, `format_live_meta_extra` from `live_snapshot`, and `build_section_dict`/`enrich_signal_eval` from `signal_enrich`; `_div_buy_eval_fn` filters out keys ending in `_live` before `is_buy_signal_row`, so only daily-frequency fields affect judgments, and `enrich_signal_eval(..., buy_eval_fn=_div_buy_eval_fn, row_snapshot_fn=lambda row: row)` is followed by `enrich_signal_buy_amount(index_code, buy_eval, signal_eval)`.

## 指数名称与卖出逻辑
- 三个红利指数名称：H30269=中证红利低波动、000922=中证红利、930955=红利低波100。
- `valuation_trend_sell.py` 文档说明旧「估值 + MA200 破位分批卖出」逻辑已删除（A 方案：三指数统一为单一粗移动止盈），该模块仅保留买入端 `drawdown_amount_multiplier`。

<!-- MEMORY_FIELDS
{
  "category": "trading_rules",
  "name": "dividend_signal_rules",
  "source_extraction_id": "c8363b4f7de544e6909a9d9be81aad50",
  "peer_id": "github.com-tyvt-fund",
  "version": 3,
  "memory_type": "entities"
}
-->
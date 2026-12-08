# Buy Amount Chain
The fund investment-push codebase decides buy amounts through live and backtest resolvers that combine allocation, ranking, baseline multipliers, and budget settings.

## Decision Order
- Live `get_buy_amount_reference()` uses alloc when `BUY_AMOUNT_POSITION_ALLOC_ENABLED` is enabled, otherwise ranking when enabled, otherwise `BUY_AMOUNT_BASE_BY_CODE`.
- Backtest `resolve_backtest_amounts()` uses position allocation when `position_alloc_mode` is enabled; it calls `compute_backtest_position_allocation(panels)` and returns by-code amounts, reference amounts, rows, and as-of metadata.
- If position allocation is not used, backtest `return_max_mode` defaults to `BUY_AMOUNT_RETURN_MAX`; when true it calls `_static_buy_amount_by_code()` and returns `return_max=True` with matching reference amounts.
- Backtest amount resolution is linked to `BUY_AMOUNT_RETURN_MAX`, `ANNUAL_INVESTMENT_BUDGET_ENABLED` budget scaling, and `buy_amount_tiers`.
- The earlier verification found `get_buy_amount_reference()` and `resolve_backtest_amounts()` in `fund/buy_amount_budget.py`, `config/buy_amount.py`, and `backtest_buy_signals.py`, with the decision chain matching the description.

## Constants
- `config/buy_amount.py` imports `_env_bool`, `_env_float`, `_env_float_any`, and `_build_annual_investment_budget_by_year` from `config.env`, plus `CN_BROAD_INDICES` and `INDICES` from `config.indices`.
- Base single-buy defaults are `CN_BROAD_BUY_AMOUNT=50`, `BACKTEST_OTHER_BUY_AMOUNT=50`, and `DIVIDEND_BUY_AMOUNT=100`.
- Budget defaults are `REMAINING_INVESTMENT_BUDGET=50000` with fallback to `ANNUAL_INVESTMENT_BUDGET`, `ANNUAL_INVESTMENT_TARGET=0`, `ANNUAL_INVESTMENT_BUDGET=REMAINING_INVESTMENT_BUDGET`, `BUY_AMOUNT_REFERENCE_ANNUAL_BUDGET=72577`, `ANNUAL_INVESTMENT_BUDGET_ENABLED=False`, and `ANNUAL_INVESTMENT_BUDGET_BY_YEAR` from `_build_annual_investment_budget_by_year()`.
- Change scaling is enabled by default with formula `amount = base * clamp(1 - sensitivity * daily_change_pct, min_mult, max_mult)`, sensitivity `10.0`, min multiplier `0.5`, and max multiplier `2.0`.
- `BUY_AMOUNT_POSITION_ALLOC_ENABLED=False`, `BUY_AMOUNT_RANKING_ENABLED=False`, and `BUY_AMOUNT_RETURN_MAX=True` by default.

## Overrides And Formatting
- `BUY_AMOUNT_DEFAULT=50`, and `BUY_AMOUNT_BASE_BY_CODE` covers `NDX`, `SPX`, `399006`, `000688`, `H30269`, `000922`, and `930955`, each overridable by `{CODE}_BUY_AMOUNT`.
- Single-index overrides use `{CODE}_BUY_AMOUNT` or `BACKTEST_{CODE}_BUY_AMOUNT`.
- `format_backtest_amount_note()` returns a note meaning only counts are included when amounts are `None`, and otherwise appends change scaling with sensitivity and min/max multipliers.
- When `get_addon_ladder("399006")` is active, the note adds a CYB drawdown add-on: near-252-day high drawdown above 20% gives 2x, above 30% gives 3x, using strict greater-than comparisons.
- For unified amounts it prints a per-buy yuan amount; for ranking it lists active positive codes and passes rows, excluded codes, excluded-bottom count, and as-of date to `format_ranking_note()`.

## Verification
- On 2026-12-08, `D:\repository\fund\config\buy_amount.py` was inspected from lines 1-250 of 272 at revision `b7885707b0aa2a11371006815e53508848c8293d20c3ff35f50964fd7e685706` and 11111 bytes.
- The earlier audit marked this chain valid on 2026-11-28T04:54:16+08:00.
- Earlier verification enumerated `config/buy_amount_*` and function responsibilities in session `d6b251df-a88c-464a-83c0-3070ff54e4e1`.
- Relevant files include `config.py`, `buy_amount_config.py`, `buy_amount_allocation.py`, `buy_amount_ranking.py`, `buy_amount_tiers.py`, `config/buy_amount.py`, and `backtest_buy_signals.py`.
- The project is the investment-push strategy repository.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_pattern",
  "name": "buy_amount_chain",
  "source_extraction_id": "661f95a435bc41a593b07d88595be359",
  "version": 1,
  "memory_type": "entities"
}
-->
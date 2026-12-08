# dividend buy rules
The dividend buy rules configure buy decisions for the dividend indices in the fund repository.

## Thresholds
- `config/dividend.py` says buy needs spread above a threshold, high spread percentile, low PE percentile, and limited rise above the N-day low; comments say modestly relaxing price position and drawdown raised buy frequency without obvious return loss.
- `DIVIDEND_BUY_NEAR_YEAR_LOW_SPREAD_MIN_RELAX=0.012` means a 1.2 percentage-point near-year-low absolute-spread relaxation.

## B Gate
- 2026-12-06 locked B rule for `H30269`/`000922`/`930955`: spread percentile floor 20 and PE percentile ceiling 90 on the 0-100 panel scale; buy mode defaults to `B` with env overrides `DIVIDEND_<code>_BUY_GATE_MODE` and `DIVIDEND_BUY_GATE_MODE`; `DIVIDEND_B_STOP_SPREAD_PCT_FLOOR=20.0` and `DIVIDEND_B_STOP_PE_PCT_CEIL=90.0` are configurable.
- `describe_dividend_b_gate` also exposes `pct_below_high_floor` from `DIVIDEND_B_BUY_MIN_PCT_BELOW_HIGH` (0.10); `dividend_data.py:256` stops when `pct_below_high < pct_below_high_floor`, and `core.py:build_dividend_signal_eval` B mode shows three criteria — spread percentile, PE percentile, and price retracement needing `>=10%` (failure text "insufficient retracement from 252-day high"); `tests/test_dividend_b_gate.py:87,167` assert the 0.10 floor and `>=10%` display.
- `dividend_data.py:is_buy_signal` applies the B gate before veto logic: in B mode it ignores absolute spread and stops when `spread_percentile < floor` or `pe_percentile > ceil` (or the price-retracement floor), treats NaN as not triggering; only the dividend three use B while other indices/modes use veto; near-year-low relaxes percentile and absolute spread thresholds, extreme-year-low can waive the absolute spread hard floor.
- `core.py` uses `describe_dividend_b_gate` for panel text and production decisions, returns `veto` for non-whitelist or explicit veto mode, and exposes `get_dividend_addon_ladder`, `get_addon_ladder`, `describe_dividend_b_gate`; `build_dividend_signal_eval` checks spread/PE percentiles and dividend sustainability.

## Add-Ons And Helpers
- Strict `>` add-on thresholds on `pct_below_high` (0-1 scale, matching backtest `ladder_mult`), confirmed 2026-12-07: `H30269`/`000922` `>0.20->3.0` and `>0.10->2.0`, `930955` `>0.08->2.0`, `399006`/`000688` `>0.30->3.0` and `>0.20->2.0`; the 10x deep-pit heavy position was explicitly rejected.
- `get_dividend_addon_ladder` returns `None` for non-dividend-three codes, `get_addon_ladder` returns `None` for other codes; `test_dividend_b_gate.py` covers B-gate stops, NaN not triggering, ignored absolute spread, and add-on display behavior.
- The ladder only multiplies buy amount and does not participate in buy judgment, so in B mode the active buy conditions for the dividend three are spread percentile floor 20, PE percentile ceiling 90, and price-retracement floor 0.10, while old veto checks (absolute spread, price position, drawdown, year range, dividend sustainability) do not run.
- `dividend_sustainability_ok` rejects yield spikes and extreme low PE; near-year-low range can waive the yield-spike check while retaining the PE floor; `is_buy_signal_row` reads row fields with `sell_trailing.row_field`.
- `evaluate_buy_signal` is cached by `dividend_eval:{index_code}` via `run_memo`, treats `pe`/dividend-yield inputs as compatibility-only, uses the history panel last row, and defaults `bond_history` to `get_gov_bond_yield_history()`; bond-yield lookup uses field `EMM00166466` with `RPTA_WEB_TREASURYIELD` params `sty=ALL`, `st=SOLAR_DATE`, `sr=-1`, `p=1`, `ps=1`, `pageNo=1`, `pageNum=1`.

<!-- MEMORY_FIELDS
{
  "category": "trading_rule",
  "name": "dividend_buy_rules",
  "source_extraction_id": "c8363b4f7de544e6909a9d9be81aad50",
  "peer_id": "github.com-tyvt-fund",
  "version": 3,
  "memory_type": "entities"
}
-->
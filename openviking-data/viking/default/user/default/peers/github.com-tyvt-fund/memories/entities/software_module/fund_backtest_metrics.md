# Fund Backtest Metrics
The fund repository's backtest code defines signal hooks and JavaScript risk metrics for trading panels.

## Signal Hooks
- `backtest_trade_signals.py:40` imports `is_buy_signal_row`; `:533` and `:965` define `buy_fn` lambdas calling `is_buy_signal_row(r, c)`.
- `backtest_trade_signals.py:971` gives the dividend trade-panel chart price-column position.

## Risk Metrics
- As of 2026-12-09 `backtest_html.py` has `RISK_FREE_RATE=0.024` and `TRADING_DAYS=252`; `simulateTradeStats` is published JS for drawdown stats around lines 834-986.
- `backtest_html.py` `simulateTradeStats` lines 855-899 compute `navMultiple=(cash+units*lastClose)/totalBought`, `capitalUtilPct=mean(units*close)/totalBought*100`, and `maxFloatLoss=max(costBasis-units*close)`.
- Lines 979-990 compute marginal 6/12-month returns via `fwdReturn(k, H6/H12)`, comparing add-on (`vAmt>baseline`) against baseline.
- `computeXirrPct` uses 80-iteration bisection (`lo=-0.999`, `hi=10`, 365.25-day years, needs both signs); `computeSharpe` needs at least 20 returns with `rfDaily=(1+RISK_FREE_RATE)^(1/TRADING_DAYS)-1` (lines 995-1032).

## Risk-Metric Inputs and CLI
- `backtest_trade_signals.py:743-751` passes `us_amt` and `us_buy` into `_attach_risk_metrics(...)`, with `None` as the following argument.
- `backtest_trade_signals.py:1340-1365` defines CLI options `--start`, `--end`, `--ranking`, `--no-html`, and `--amount`; `--amount` unconditionally overrides every index's single-buy amount in yuan.
- `--ranking` allocates buy amounts by full-history return and is marked as a future-function comparison.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_module",
  "name": "fund_backtest_metrics",
  "source_extraction_id": "f149cda2ea534446b64ba47855221454",
  "version": 1,
  "memory_type": "entities"
}
-->
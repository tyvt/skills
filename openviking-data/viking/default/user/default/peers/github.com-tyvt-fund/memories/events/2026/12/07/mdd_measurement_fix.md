# Summary
On 2026-12-07, the code showed that `simulate_nav_series` used `sell_fn`, not `valuation_sell_fn`, which explained earlier invariant MDD. Raw NAV drawdown also mixed cash flows, and an initial NAV-level maximum-drawdown check was invalid because buy deposits were double-counted. The measurement was changed to a cashflow-adjusted unitized NAV, and `CapitalTracker.record_buy` was aligned with the `simulate_nav_series` convention where buys add units and record deposits rather than reducing cash, producing sane MDD values.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...pct_change().dropna()
222 |
223 |
224 | def simulate_nav_series(
225 |     sample: pd.DataFrame,
226 |     amount: float,
227 |     val_col: str,
228 |     buy_fn,
229 |     sell_fn=None,
230 |     has_sell: bool = False,
231 | ):
232 |     """模拟策略每日市值与现金流，返回 (nav, cash_flows, trading_days)。"""
233 |     units = 0.0
234 |     cash = 0.0
235 |     navs = []
236 |     flows = []
237 |     prices = []
238 |
239 |     for tup in sample.itertuples(index=False, name=None):
240 |         row = dict(zip(sample.columns, tup))
241 |         price = float(row[val_col])
242 |         cf = 0.0
243 |         is_buy = buy_fn(row) if buy_fn else False
244 |         is_sell = sell_fn(row) if sell_fn and has_sell else False
245 |
246 |         if is_buy:
247 |             units += amount / price
248 |             cf = amount
249 |         elif is_sell and units > 0:
250 |             cash += units * price
251 |             units = 0.0
252 |
253 |         navs.append(cash + units * price)
254 |         flows.append(cf)
255 |         prices.append(price)
256 |
257 |     index = pd.DatetimeIndex(sample["_dt"].values)
258 |     return (
259 |         pd.Series(navs, index=index, dtype=float),
[Notice: 76 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=260; omitted=42; matched=301; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: `simulate_nav_series` builds NAV from `sell_fn` (not `valuation_sell_fn`)—that's why MDD was invariant. I'll re-run NAV drawdown with a PE-based `sell_fn`. First let me confirm how `buy_fn` is wired so the NAV sim matches the real backtest.
...
**assistant [peer=github.com-tyvt-fund]**: `simulate_nav_series` NAV includes deposits, so raw drawdown on it mixes cash flows. Let me check `_daily_returns_with_cash_flows` to build a cashflow-adjusted unitized NAV properly.
...
**assistant [peer=github.com-tyvt-fund]**: NAV drawdown must isolate the sell rule. I'll instrument `CapitalTracker` (which already records daily position value + buy deposits) via a thin subclass, run the exact trade sim for CYB/KC under each rule, and build a cashflow-adjusted unitized NAV. Let me confirm the helper names first.
...
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
baseline   399006 {'nav_mdd': -2979.12, 'buys': 879, 'sells': 0, 'xirr': 7.5}
baseline   000688 {'nav_mdd': -9292.5, 'buys': 320, 'sells': 2, 'xirr': 15.72}
no_sell    399006 {'nav_mdd': -2979.12, 'buys': 879, 'sells': 0, 'xirr': 7.5}
no_sell    000688 {'nav_mdd': -9292.5, 'buys': 320, 'sells': 0, 'xirr': 16.07}
or_85      399006 {'nav_mdd': -2979.12, 'buys': 879, 'sells': 3, 'xirr': 9.79}
or_85      000688 {'nav_mdd': -9292.5, 'buys': 320, 'sells': 1, 'xirr': 17.25}
or_90      399006 {'nav_mdd': -2979.12, 'buys': 879, 'sells': 3, 'xirr': 10.75}
or_90      000688 {'nav_mdd': -9292.5, 'buys': 320, 'sells': 1, 'xirr': 18.4}
or_95      399006 {'nav_mdd': -2979.12, 'buys': 879, 'sells': 2, 'xirr': 7.47}
or_95      000688 {'nav_mdd': -9292.5, 'buys': 320, 'sells': 1, 'xirr': 21.05}

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: NAV MDD is absurd (−2979%)—my cash accounting double-counted deposits. `simulate_nav_series` doesn't decrement cash on buy (deposit shows as NAV jump, removed via `cf`). Let me fix `record_buy` to match that exact convention.
**user [peer=github.com-tyvt-fund]**: The file C:\Users\Administrator\AppData\Local\Temp\fund_nav_dd.py has been updated successfully.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
baseline   399006 {'nav_mdd': -81.87, 'buys': 879, 'sells': 0, 'xirr': 7.5}
baseline   000688 {'nav_mdd': -17.98, 'buys': 320, 'sells': 2, 'xirr': 15.72}
no_sell    399006 {'nav_mdd': -81.87, 'buys': 879, 'sells': 0, 'xirr': 7.5}
no_sell    000688 {'nav_mdd': -45.58, 'buys': 320, 'sells': 0, 'xirr': 16.07}
or_85      399006 {'nav_mdd': -78.45, 'buys': 879, 'sells': 3, 'xirr': 9.79}
or_85      000688 {'nav_mdd': -17.98, 'buys': 320, 'sells': 1, 'xirr': 17.25}
or_90      399006 {'nav_mdd': -81.87, 'buys': 879, 'sells': 3, 'xirr': 10.75}
or_90      000688 {'nav_mdd': -17.98, 'buys': 320, 'sells': 1, 'xirr': 18.4}
or_95      399006 {'nav_mdd': -81.87, 'buys': 879, 'sells': 2, 'xirr': 7.47}
or_95      000688 {'nav_mdd': -19.27, 'buys': 320, 'sells': 1, 'xirr': 21.05}

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "mdd_measurement_fix",
  "goal": "fix nav drawdown accounting",
  "summary": "On 2026-12-07, the code showed that `simulate_nav_series` used `sell_fn`, not `valuation_sell_fn`, which explained earlier invariant MDD. Raw NAV drawdown also mixed cash flows, and an initial NAV-level maximum-drawdown check was invalid because buy deposits were double-counted. The measurement was changed to a cashflow-adjusted unitized NAV, and `CapitalTracker.record_buy` was aligned with the `simulate_nav_series` convention where buys add units and record deposits rather than reducing cash, producing sane MDD values.",
  "ranges": "19-30,59,73,83-95",
  "source_extraction_id": "922a8c6c01f54773b1dd9e9dfa27eb9c",
  "version": 1,
  "memory_type": "events"
}
-->
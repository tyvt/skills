# HTML Drawdown Metric（记录）
The HTML drawdown metric is the client-side maximum drawdown and recovery calculation in the generated backtest page.

## Calculation
- JS calculates max drawdown by tracking the rolling peak of `navs`; `mdd` is the minimum of `(nav - peak) / peak`, and `maxDrawdownPct = mdd * 100`.
- `navs` are built as `cash + units * c`, so injected buy capital is included in the drawdown series.

## Recovery And Display
- Recovery duration uses the first later `navs` index above the peak after the max-drawdown trough: `drawdownDays = recoverIdx - mddPeakIdx`.
- If the peak is never recovered, `drawdownUnrecovered` is true and `drawdownDaysToEnd = navs.length - 1 - mddPeakIdx`.
- The report displays maximum drawdown ("最大回撤") and drawdown duration ("回撤持续"), including unrecovered status and days to end when applicable.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "metric_concept",
  "name": "html_drawdown_metric",
  "source_extraction_id": "b718d6547ba340e4a87f1e0a5d425824",
  "version": 1,
  "memory_type": "entities"
}
-->
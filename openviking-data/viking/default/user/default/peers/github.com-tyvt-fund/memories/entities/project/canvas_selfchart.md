# Canvas Self-Chart
The fund repository's self-drawn Canvas chart replaced the ECharts CDN chart in the generated backtest panel.

## Implementation
- On 2026-12-07 the user reported `D:\repository\fund\web\chart_canvas.js` was created for the self-drawn Canvas chart module; the plan file `D:\plan\fund\20261207-1158-canvas-selfchart.md` was reported updated successfully.
- On 2026-12-07 `backtest_html.py` was edited to remove the chart CDN, inline the chart script, swap chart initialization and `setOption`, and update the legend; `output/backtest/trade_inception_present.html` was patched so its inline JavaScript matched the generator, with static checks reporting no ECharts/CDN/dataZoom leftovers and an exact 9,802-character inline match.

## Verification
- Generator verification passed `GENERATOR_RENDER_OK 50558`; browser validation reported canvas 1216×520 with a context, `hasSelfChart` as object, and `hasEcharts` undefined.
- Validated legend: blue line is closing price, green dots are buy signals, red dots are sell signals, x-axis is daily, with mouse-wheel zoom, drag panning, and date filtering; browser stats showed XIRR +18.5%, discount to holding cost +26.7%, max drawdown -25.5%, drawdown duration 306 days, and triggered/non-triggered follow-up difference +5.2% across 2,874 valid events.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "canvas_selfchart",
  "source_extraction_id": "1bb207f5d9c545d9914edb0eb54a3759",
  "version": 1,
  "memory_type": "entities"
}
-->
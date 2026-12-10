# Chart Tooltip Advice（记录）
The fund chart tooltip implementation uses SelfChart hover handling in `web/chart_canvas.js` and advice-card builders in `backtest_html.py`.

## Canvas Hover Rendering
- In `web/chart_canvas.js` lines 275-318, hover is handled only when `this.hover` exists and `this.drag` is false and the pointer is inside the plot rectangle.
- The hover index is computed with `Math.round(v0 + (hx - PAD.left) / plotW * span)`; out-of-range indexes hide the tooltip.
- The chart draws a dashed crosshair at the hovered x index and pointer y position.
- `tipLines` is set to `this.tipLines(labels[idx2])` only when `this.tipLines` is a function; when it is an array with entries, the tooltip text is `tipLines.join('\n')`.
- Without tip lines, the tooltip shows the date label, close as `toLocaleString('zh-CN')` or "无数据", and MA200 when finite; its position is clamped inside the canvas.

## Chart Series Details
- The MA200 line skips non-finite values, starts a new path after null gaps, does not connect the first 199 days, uses `ctx.strokeStyle = '#fa8c16'`, and has line width 1.3.
- The legend uses a blue line labeled "收盘价" and an orange line labeled "MA200".
- `drawPoints(points, sell)` ignores non-array items, short rows, non-finite values, and dates absent from `labels`; buy points are green circles and sell points are red triangles.

## Advice Lines And Multiplier
- `buildAdviceTipLines(code, date)` in `backtest_html.py:1160-1178` reads `ADVICE_BY_DATE[code][date]` with `byCode` and returns no lines when no card is found.
- Tooltip lines start with "日期" and "点位" for the hovered historical trading day, then "涨跌幅" with a signed `(cp * 100).toFixed(2)` percent or "—", then one line per condition using "✓" or "✗", the condition name, and detail when present.
- For 双创 codes `399006` and `000688`, the tooltip appends a "回撤加码" condition line showing current drawdown with strict rules ">20%→2倍、>30%→3倍（严格大于）" and ending in "当前 N倍" (for example "当前 2倍"); both the former decimal "建议倍数" row using `card.mult.toFixed(2)` and the separate integer "倍投 N倍" row were removed, so the multiplier appears only inside this detail row. US and dividend indices show no multiplier row.
- In `render()`, `chart.setOption` passes `tipLines: function (date) { return buildAdviceTipLines(code, date); }` alongside title, labels, closes, ma200, buyPoints, and sellPoints.
- `card.mult` comes from `_advice_change_and_amount`: it imports `change_multiplier` from `buy_amount_change` and `BUY_AMOUNT_DEFAULT` from `config`, parses realtime change with `_REALTIME_CHANGE_RE`, sets `change_pct = float(match.group(1)) / 100` or None, computes `mult = change_multiplier(change_pct)`, `amount = round(BUY_AMOUNT_DEFAULT * mult)`, and stores card fields including `signalClass`, `changePct`, `mult`, `amount`, and `reason` with default "按信号与仓位自行决策".

<!-- MEMORY_FIELDS
{
  "category": "codebase",
  "name": "chart_tooltip_advice",
  "source_extraction_id": "df83d3b6b0e8439f91913b4e3a119540",
  "peer_id": "github.com-tyvt-fund",
  "version": 3,
  "memory_type": "entities"
}
-->
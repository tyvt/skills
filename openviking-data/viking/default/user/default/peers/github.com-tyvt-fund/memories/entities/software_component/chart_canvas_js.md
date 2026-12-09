# chart_canvas.js
A pure Canvas backtest chart component with no third-party dependencies, initialized through SelfChart.init(el) and controlled through setOption and resize.

## Identity
- Located at `D:\repository\fund\web\chart_canvas.js` in the session context.
- Implemented as a `SelfChart` constructor attached to a DOM element.
- `SelfChart.init(el)` returns an object with `setOption` and `resize`.

## Data And Rendering
- Renders chart titles, labels, close prices, MA200 values, buy points, and sell points.
- `setOption` accepts `title`, `labels`, `closes`, `ma200`, `buyPoints`, `sellPoints`, and `tipLines`.
- `labels` and `closes` are truncated to their common length.
- Renders a Chinese empty-data message when no chart data is available.

## Interaction
- Uses a tooltip element with absolute positioning and an optional `tipLines` callback.
- Maintains `view.start` and `view.end` for the visible range.
- Supports drag interaction and hover state.
- Redraws the chart on `resize`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_component",
  "name": "chart_canvas_js",
  "source_extraction_id": "cb5922f518484dd4971b3ffb8cd55a62",
  "version": 1,
  "memory_type": "entities"
}
-->
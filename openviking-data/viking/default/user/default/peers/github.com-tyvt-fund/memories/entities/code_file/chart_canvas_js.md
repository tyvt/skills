# chart_canvas.js
chart_canvas.js is the custom Canvas chart script in `D:\repository\fund\web\chart_canvas.js` used by generated fund backtest HTML.

## Tooltip Hooks
- `tipLines` is stored at L39.
- In the 2026-12-08 historical daily metrics implementation, the hover block at L293-295 was changed from calling `this.tipLines()` with no date argument to passing the hovered label date `labels[idx2]`.
- `tipLines` becomes `function(date){...}` so it can look up date-specific advice metrics.

## Verification
- Generated HTML verification on 2026-12-08 found `tipLines: function (date)` once and no `AE.getCurrentCard` usage.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "chart_canvas_js",
  "source_extraction_id": "d617b639fad84382a516af21d0e9c9c4",
  "version": 1,
  "memory_type": "entities"
}
-->
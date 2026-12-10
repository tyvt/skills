# chart canvas.js（实体记录）
chart_canvas.js 是 `D:\repository\fund\web\chart_canvas.js` 中的自定义 Canvas 图表脚本，供生成的 fund backtest HTML 使用。

## Tooltip 钩子
- `tipLines` 存储在 L39。
- 在 2026-12-08 的 historical daily metrics 实现中，L293-295 的 hover block 从调用不带 date 参数的 `this.tipLines()` 改为传入悬停的 label date `labels[idx2]`。
- `tipLines` 变为 `function(date){...}`，以便查找 date-specific advice metrics。

## 验证
- 2026-12-08 的 Generated HTML 验证发现 `tipLines: function (date)` 出现一次，且没有 `AE.getCurrentCard` 的使用。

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
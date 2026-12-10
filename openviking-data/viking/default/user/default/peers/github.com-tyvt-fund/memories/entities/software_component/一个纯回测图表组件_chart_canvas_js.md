# chart canvas.js（实体记录）
一个纯 Canvas 回测图表组件，无第三方依赖，通过 SelfChart.init(el) 初始化，并通过 setOption 和 resize 控制。

## 身份
- 在会话上下文中位于 `D:\repository\fund\web\chart_canvas.js`。
- 实现为附加到 DOM 元素上的 `SelfChart` 构造函数。
- `SelfChart.init(el)` 返回一个带有 `setOption` 和 `resize` 的对象。

## 数据与渲染
- 渲染图表标题、labels、收盘价、MA200 值、买入点和卖出点。
- `setOption` 接受 `title`、`labels`、`closes`、`ma200`、`buyPoints`、`sellPoints` 和 `tipLines`。
- `labels` 和 `closes` 会被截断到共同长度。
- 没有可用图表数据时，渲染中文空数据提示。

## 交互
- 使用绝对定位的 tooltip 元素和可选的 `tipLines` 回调。
- 维护 `view.start` 和 `view.end` 表示可见范围。
- 支持拖拽交互和 hover 状态。
- 在 `resize` 时重绘图表。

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
---
audit_status: valid
last_checked: 2026-11-29T00:15:52+08:00
verdict_note: 园区物管2.0 chartRenderers.js 存在 syncTrendMixedUnitGraphics 且按 grid 矩形对齐『单位：万元』；grid.right 现值64为可调参数，机制属实。
---
- In trend mixed chart, change `grid.right` from `66` to `46` to expand plot area rightward and reduce whitespace.
- Unit "万元" is aligned to top of Y-axis by `syncTrendMixedUnitGraphics` in `finished` per grid rectangle.
- If it sticks to edge, adjust `grid.right` back to `50~54`.
- Verified from cursor session 3fb2025f-5558-4b3c-b155-b057ddc32224; related files: fundPanorama/index.vue, package.json.

## 验证与归属
- 所属项目：园区物管2.0
- 验证证据：extracted source=cursor project=园区物管2.0
- 来源会话：3fb2025f-5558-4b3c-b155-b057ddc32224

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "echarts_mixed_grid",
  "source_extraction_id": "df5493c7835e4a3caf5149b96826070c",
  "version": 1,
  "memory_type": "preferences"
}
-->
# Skeleton 行内模式
Skeleton 组件的可选 `inline` 显示模式，用于避免行内文本中的计数骨架触发换行。

## 实现
- `src/components/Skeleton.vue` 增加可选 `inline` prop，默认 `false`，不改变现有调用。
- `inline` 为真时 `.sk` 以 `inline-block` 显示；此前 `.sk` 为 `display:block`，嵌在筛选 chip 的括号计数文本中会迫使右括号换行。
- 2026-12-04 修复同时使用 `boxStyle` 设置行内样式；实机验证中计数骨架宽 24px。

## 使用场景
- `src/pages/history/index.vue:263/264/267` 三处计数骨架调用启用 `inline`，覆盖 `全部工单 (...)`、`救援工单 (...)`、`数据工单 (...)` 等筛选 chip。
- 骨架只覆盖动态计数区域，筛选 chip 与括号等静态结构保持可见。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "Skeleton行内模式",
  "source_extraction_id": "fa77b9f26e5f443a9947e23a13229f2b",
  "version": 1,
  "memory_type": "entities"
}
-->
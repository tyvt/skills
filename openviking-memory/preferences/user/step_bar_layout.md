---
audit_status: valid
last_checked: 2026-11-26T16:25:02+08:00
verdict_note: 步骤条布局偏好；all/src/components/StepBar/StepBar.vue 等命中 step-bar(6)、nowrap，flex-1/--after 做法与现状一致。
---

- 构建步骤条时，避免根容器使用会压缩 flex 子项的 `items-center`；给步骤条加 `w-full`，将 `.step` 设为 `flex:1`，并用伪元素绘制连接线。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "step_bar_layout",
  "source_extraction_id": "3bb0712c3896440ab28175df8082cca0",
  "version": 1,
  "memory_type": "preferences"
}
-->
# 防汛C端展开收起可见性优化 任务
苏住房防汛C端统计页 stats.vue 的一级「展开/收起」按钮可见性修复任务，计划把该按钮移到左侧粘性列。

## 背景与方案
- 根因：「展开/收起」按钮位于横向滚动区域最右侧，首屏不可见
- 方案：在 `stats.vue` 把一级「展开/收起」放到左侧粘性列
- 计划文件 `D:\plan\苏住房防汛C端\session-0ef37b1b-041a-45b9-81ae-4171dba5c9be.md`，plan_key `苏住房防汛C端/session-0ef37b1b-041a-45b9-81ae-4171dba5c9be.md`

## 进度（2026-12-11）
- 已用 todo_write 列出 3 pending / 1 in progress / 0 completed，并创建计划文件
- plan_review v1 verdict=pass、score=86、version=1，含 3 条 P1 问题及改进建议（首个 group 按钮展示、接口尺寸与渲染前状态、flex+sticky 对横向滚动/换行影响需验证）
- `bun run build:h5` 基线成功（build-h5-baseline，status=done、exitCode=0，2026-12-11T08:39:32~08:39:53+08:00）
- 当前状态：待用户确认是否按计划在 `stats.vue` 实施改动

## 约束
- 编码/样式改动必须先出计划再落盘；orchestrator-gate 全项目覆盖：任何项目、任何 cwd 首次落地改动前均须先出计划并用 todo_write 列出待办

<!-- MEMORY_FIELDS
{
  "category": "项目任务",
  "name": "防汛C端展开收起可见性优化",
  "source_extraction_id": "ca9dce51ab9d4baf8ad98c1ff869b610",
  "version": 1,
  "memory_type": "entities"
}
-->
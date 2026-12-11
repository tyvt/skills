# zhi1 表决延期确认弹窗
太仓物管 zhi1-web-admin 的多类表决详情页包含延期操作确认文案「您确定延期吗？每个表决只能延期一次」。

## 文案与规则
- 确认文案为 `<p>您确定延期吗？</p><p>每个表决只能延期一次</p>`。
- 文案通过 `$confirm` 或类似确认弹窗触发，提示每次表决只能延期一次。

## 代码位置
- `src/views/estate/ownerDecision/detail.vue` 第 992 行包含该文案。
- `src/views/estate/maintainDecision/detail.vue` 第 893 行包含该文案。
- `src/views/estate/generalDecision/detail.vue` 第 239 行在 `this.$confirm` 中包含该文案。
- `src/views/estate/sortDecison/detail.vue` 第 718 行包含该文案。
- `src/views/estate/optionDecision/detail.vue` 第 625 行包含该文案。

## 验证记录
- 2026-12-11 的项目检索共发现 5 处匹配，用于定位延期弹窗验证目标。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zhi1_delay_dialog",
  "source_extraction_ids": [
    "8b6e010b742341afbd2e7e365864bfc7",
    "90dab15087d2489ababfb0a53b711dad"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->
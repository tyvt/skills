
# 禅道 3021 户型图内边距统一
禅道任务 3021 是 2026-12-02 的链，涉及户型图内边距、ProcessFloorPlan 公共网格统一、构建恢复、六入口验证、确认、推送和禅道图片回写；P0 已完成，链已结束。

## 需求
- 用户最初称其为禅道任务 3201，涉及户型图组件统一、页面过紧以及检查所有页面；助手核实实际任务为 3021（统一户型图组件，已完成），3201 并不存在。
- 助手最初"组件未统一"的判断被更正为内边距问题；用户的表述要求整体内边距，并将缺失的独立组件统一为公共组件。
- 两项实施内容为以下文件中户型图视图的内边距： `contractMainInfo/index.vue`, `contractView/index.vue`, and `deposit/notice/index.vue`，以及将 ProcessFloorPlan 改造为 `UnifiedFloorPlanGrid`.

## 计划与验收
- 计划 `D:\plan\苏州市房地产监测V3\e708eecba770.md` 以 88/100、P0=0 通过并获得用户确认；P1 的扁平边界回退以及针对空数组、缺失字段和重复键的最小测试均被接受。
- 验收要求真实验证、用户确认、提交/推送以及禅道任务 3021 图片回写；chain_id 为 `zentao3021-floorplan-padding-unify`，hop=2，maxHops=10，第 4 节未完成项意味着继续，交接文档覆盖上下文冲突。


<!-- MEMORY_FIELDS
{
  "category": "zentao_task",
  "name": "zentao3021_padding_unify",
  "source_extraction_id": "9fc4bc9c4099418fb3cbee9369aedd7b",
  "version": 5,
  "memory_type": "entities"
}
-->
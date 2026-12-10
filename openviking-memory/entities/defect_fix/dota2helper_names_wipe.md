
# Dota2Helper 中文名称表清空事故
当 upsert_names 执行全表 DELETE 而非合并时，Dota2Helper 数据库丢失了原有的 3710 个中文名称。

## 根因
- upsert_names 采用全量 DELETE 语义，从数据库中删除了 127 个原有中文英雄名称（类别 hero）与 3583 条名称记录（类别 name）。
- .bad 备份数据库仍保留着原始名称，证实清空确实发生过。
- 清空后，name_map 只剩技能与物品 id 映射，不再有任何中文英雄名称。

## 修复
- 把 refresh_hero_builds 中的全删行为替换为 merge_names 语义，使刷新不会再清空名称表。
- 从备份恢复名称，总计 7440 条：3710 条原始名称加 3730 条 id 映射。
- 更新 GUI 下拉框，从 hero 类别读取中文名称；to_zh('Anti-Mage') 正确返回 敌法师，控制台乱码仅是编码显示问题。

## 项目背景
- 项目：Dota2Helper，位于 D:/plan/dota2-helper/，chain_id Dota2HelperHeroBuild。


<!-- MEMORY_FIELDS
{
  "category": "defect_fix",
  "name": "dota2helper_names_wipe",
  "source_extraction_id": "1168a8e0e0cc415f904e49a4bbf28ac3",
  "version": 1,
  "memory_type": "entities"
}
-->
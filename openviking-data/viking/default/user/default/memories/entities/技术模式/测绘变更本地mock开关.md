# 测绘变更本地Mock开关
`SurveyChangeHouseService.java` 与 `SurveyChangeServiceImpl.java` 位于 `zhi3-presale\src\main\java\com\zhishu\presale\surveyChange`，记录批量写入涉及房屋与本地 mock 数据源行为。

## 批量写入
- `SurveyChangeHouseService.java` 第 56 行注释：批量写入涉及房屋用于系统内部使用，即同步三方测绘/本系统 mock 时一次性写入子表，不走主表状态校验。

## 本地Mock分支
- `SurveyChangeServiceImpl.java` 第 100 行注释：本地 mock 开关为 true 时跳过三方测绘调用，直接用本系统已有房屋数据填充子表。
- 第 212 行与第 288 行注释均为本地 mock 分支：跳过三方，直接以本系统房屋作为子表数据源。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "测绘变更本地Mock开关",
  "source_extraction_id": "bb74b6b79a8b426888427fd5cd2b760e",
  "version": 1,
  "memory_type": "entities"
}
-->
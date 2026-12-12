# 字典SQL范式
苏州市房地产检测V3后端仓库字典插入走 `COMMON_FRAMEWORK.SYS_DICT_TYPE` 与 `SYS_DICT_DATA`；SQL 位于 `.../liquibase/presale/dm/sql/changelog/`，手工 SQL 另存 `manual/`。

## 注册方式
- `V3.0.0-20261014-001.sql:1-22` 采用 DELETE `SYS_DICT_TYPE`/`SYS_DICT_DATA` 后重建 INSERT，覆盖 14/18 列。
- 注册于 `liquibase/master.xml:228-238`，changeSet id 为 `changelog-presale-<日期>-001`，sqlFile path 为 `classpath:liquibase/presale/dm/sql/changelog/V3.0.0-<日期>-001.sql`。

## 已见脚本
- `V3.0.0-20261012-001.sql:340-342` 定义 `lessee_type`：个人=0（info、默认 Y）、单位=1（primary、默认 N）。
- `V3.0.0-20261012-001.sql:344-353` 注释 `DICT_NAME` 为「产权证类型」、`REMARK` 为「产权核验弹窗使用」，不动产证=0（primary、默认 Y）、房产证=1（info、默认 N），注释标签「不动产证」勿照抄。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "配置",
  "name": "字典SQL范式",
  "source_extraction_id": "9b521aad31b84e8f92c49dfed0851026",
  "version": 1,
  "memory_type": "entities"
}
-->
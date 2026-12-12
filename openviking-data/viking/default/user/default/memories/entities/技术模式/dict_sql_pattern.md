# 字典插入 SQL 模式（苏州市房地产监测V3 后端）
为页面字段接入字典时，字典配置写入 COMMON_FRAMEWORK.SYS_DICT_TYPE / SYS_DICT_DATA，插入 SQL 放在后端仓库 liquibase changelog 目录。

## 表与文件位置
- 字典表：`COMMON_FRAMEWORK.SYS_DICT_TYPE`（字典类型）与 `COMMON_FRAMEWORK.SYS_DICT_DATA`（字典项）。
- SQL 目录：`zhi3-presale/src/main/resources/liquibase/presale/dm/sql/changelog/`；手工 SQL 在同级 `sql/manual/`，如 `V3.0.0-20261211-backfill-applicant-type-mock.sql`。
- 后端仓库：`D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend`（git 仓库根，检索需收窄到具体目录）。

## SYS_DICT_TYPE 插入结构
- INSERT 列顺序：`(DICT_NAME,DICT_TYPE,STATUS,CREATE_USER,CREATE_TIME,UPDATE_USER,UPDATE_TIME,REMARK,VALID_DATE_FROM,VALID_DATE_TO,VERSION,INDEX_NO,PARENT_ID,FROM_FLAG)`。
- 样例文件 `V3.0.0-20261022-001.sql`：`('国有土地使用权证书类型','wq_land_use_certificate','0','admin','2026-10-22 10:40:04',NULL,...)`，STATUS 取 `'0'`。

## 行政区域字典样例
- `ECONOMIC_INSTITUTIONS_REGION`（经纪机构-行政区域，`V3.0.0-20261014-001.sql`）：全部=0、张家港市=1、常熟市=2、太仓市=3、昆山市=4、吴江区=5、吴中区=6、相城区=7、姑苏区=8、苏州工业园区=9、苏州高新区=10。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "dict_sql_pattern",
  "source_extraction_id": "24a6235f3f3243219fe903bb0edadf29",
  "version": 1,
  "memory_type": "entities"
}
-->
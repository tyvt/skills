# Dameng-dev2 字典环境
DBX/门户Dameng-dev2 是产权核验字典 SQL 核对与落库的目标环境。

## 数据库事实
- 数据库标识为 `b88a0070-0b16-4e5a-bf22-82392b8e7e70`。
- `ECONOMIC_INSTITUTIONS_REGION` 与 `real_estate_certType` 两个 dict_type 已存在且与前端映射一致；无需新建，SQL 只需幂等 DELETE+INSERT。
- DBX 查询 `SYS_DICT` 须带 schema 前缀 `COMMON_FRAMEWORK.` 且列加别名限定，否则报「有歧义的列名 [DICT_TYPE]」。

## SQL 约束
- 后端字典 SQL 目录为 `zhi3-presale\src\main\resources\liquibase\presale\dm\sql\changelog\`（或 manual/，待定）。
- 范式 `V3.0.0-20261014-001.sql`：SYS_DICT_TYPE 14 列、SYS_DICT_DATA 18 列，采用 DELETE+INSERT。


<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "dameng_dict_env",
  "source_extraction_id": "236f122116574f6384a6d87c0280d80b",
  "version": 1,
  "memory_type": "entities"
}
-->
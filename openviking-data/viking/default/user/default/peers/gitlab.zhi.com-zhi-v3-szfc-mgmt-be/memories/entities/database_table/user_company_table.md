
# T_SYS_USER_COMPANY 表
T_SYS_USER_COMPANY 是 COMMON_FRAMEWORK 的用户-公司关联表，包含以下十列。

## BIGINT 列
- ID、USER_ID、COMPANY_ID、COMPANY_RECORD_ID 和 DEPT_ID 为 BIGINT。

## 字符列
- IDENTITY_TYPES 和 ROLE_KEYS 为 VARCHAR。
- THE_STATE 和 DEL_FLAG 为 CHAR。

## 时间列
- LAST_ENTER_TIME 为 TIMESTAMP。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "database_table",
  "name": "user_company_table",
  "source_extraction_id": "d3fd653b046c4b94896d3b12722c9030",
  "version": 1,
  "memory_type": "entities"
}
-->

# SYS_CT_USER_REAL_NAME 表
SYS_CT_USER_REAL_NAME 是 COMMON_FRAMEWORK 的实名表，包含所查询的身份、地址、审计和时间戳列。

## 键与数字
- BIGINT 字段：PLATFORM_TENANT_ID、DEPT_ID、USER_REAL_NAME_ID、USER_ID。
- INT 字段：REAL_NAME_WAY、AUDIT_STATUS。

## 身份与审计状态字段
- VARCHAR 字段：REAL_NAME、COUNTRY、SUBDISTRICT、COMMUNITY、PHONE、ID_TYPE、ID_NUMBER、ID_NUMBER_OF_HOUSE。
- VARCHAR 审计状态字段：AUDIT_STATUS_TIME、AUDIT_REASON、IS_REPEAT、THE_STATE。

## 审计字段
- VARCHAR 审计/用户字段：CREATE_USER、UPDATE_USER、EXTERNAL_ID、FROM_FLAG。
- TIMESTAMP 字段：CREATE_TIME、UPDATE_TIME、REAL_NAME_DATE。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "database_table",
  "name": "user_realname_table",
  "source_extraction_id": "d3fd653b046c4b94896d3b12722c9030",
  "version": 1,
  "memory_type": "entities"
}
-->

# T_SYS_USER_LOGIN_ALIAS 表
T_SYS_USER_LOGIN_ALIAS 是 COMMON_FRAMEWORK 的登录别名表，包含以下九列。

## BIGINT 列
- ALIAS_ID、USER_ID 和 COMPANY_RECORD_ID 为 BIGINT。

## 字符列
- USER_NAME 和 REMARK 为 VARCHAR。
- ALIAS_TYPE、THE_STATE 和 DEL_FLAG 为 CHAR。

## 时间列
- CREATE_TIME 为 TIMESTAMP。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "database_table",
  "name": "login_alias_table",
  "source_extraction_id": "d3fd653b046c4b94896d3b12722c9030",
  "version": 1,
  "memory_type": "entities"
}
-->
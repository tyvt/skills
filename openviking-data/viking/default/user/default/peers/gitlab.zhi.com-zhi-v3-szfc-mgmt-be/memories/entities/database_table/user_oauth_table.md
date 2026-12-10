
# SYS_CT_USER_THIRD_OAUTH 表
SYS_CT_USER_THIRD_OAUTH 是 COMMON_FRAMEWORK 的第三方 OAuth 表，列有 14 个字段。

## 键与令牌
- BIGINT 字段：PLATFORM_TENANT_ID、DEPT_ID、OAUTH_ID、USER_ID。
- OAuth 字段：OAUTH_TYPE 和 OPEN_ID 为 VARCHAR；ACCESS_TOKEN 和 REFRESH_TOKEN 为 CLOB。
- 观察到的 OAUTH_TYPE 值为 wechat。

## 配置与审计字段
- SCOPE 和 THE_STATE 为 VARCHAR。
- CREATE_USER 和 UPDATE_USER 为 VARCHAR。
- CREATE_TIME 和 UPDATE_TIME 为 TIMESTAMP。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "database_table",
  "name": "user_oauth_table",
  "source_extraction_id": "d3fd653b046c4b94896d3b12722c9030",
  "version": 1,
  "memory_type": "entities"
}
-->
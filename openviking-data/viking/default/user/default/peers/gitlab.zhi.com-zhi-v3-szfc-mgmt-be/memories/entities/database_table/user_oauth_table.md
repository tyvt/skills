# SYS_CT_USER_THIRD_OAUTH Table
SYS_CT_USER_THIRD_OAUTH is a COMMON_FRAMEWORK third-party OAuth table with 14 listed columns.

## Keys And Tokens
- BIGINT fields: PLATFORM_TENANT_ID, DEPT_ID, OAUTH_ID, USER_ID.
- OAuth fields: OAUTH_TYPE and OPEN_ID are VARCHAR; ACCESS_TOKEN and REFRESH_TOKEN are CLOB.
- The observed OAUTH_TYPE value was wechat.

## Configuration And Audit Fields
- SCOPE and THE_STATE are VARCHAR.
- CREATE_USER and UPDATE_USER are VARCHAR.
- CREATE_TIME and UPDATE_TIME are TIMESTAMP.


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
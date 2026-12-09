# SYS_CT_USER_REAL_NAME Table
SYS_CT_USER_REAL_NAME is a COMMON_FRAMEWORK real-name table with the queried identity, address, audit, and timestamp columns.

## Keys And Numbers
- BIGINT fields: PLATFORM_TENANT_ID, DEPT_ID, USER_REAL_NAME_ID, USER_ID.
- INT fields: REAL_NAME_WAY, AUDIT_STATUS.

## Identity And Audit-Status Fields
- VARCHAR fields: REAL_NAME, COUNTRY, SUBDISTRICT, COMMUNITY, PHONE, ID_TYPE, ID_NUMBER, ID_NUMBER_OF_HOUSE.
- VARCHAR audit-status fields: AUDIT_STATUS_TIME, AUDIT_REASON, IS_REPEAT, THE_STATE.

## Audit Fields
- VARCHAR audit/user fields: CREATE_USER, UPDATE_USER, EXTERNAL_ID, FROM_FLAG.
- TIMESTAMP fields: CREATE_TIME, UPDATE_TIME, REAL_NAME_DATE.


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
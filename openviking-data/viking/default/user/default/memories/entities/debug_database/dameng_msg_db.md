# Dameng SYS_MSG Debug Database
A Dameng test database used to probe COMMON_FRAMEWORK.SYS_MSG msgUrl rows for 园区V2H5 zt1497 announcement testing.

## Connection
- JDBC URL: `jdbc:dm://dameng.v2.benefit.yuanqu.suzhou.dev.zhi.com:5236?SCHEMA=ZHISHU_PROPERTY&characterEncoding=utf-8`.
- Login user is SYSDBA; schema is ZHISHU_PROPERTY; target table is COMMON_FRAMEWORK.SYS_MSG.
- Driver is `DmJdbcDriver18-8.1.3.62.jar` under `C:\Users\Administrator\.m2\repository\com\dameng\DmJdbcDriver18\8.1.3.62\`.

## Probe Notes
- Harness `Zt1497SysMsg.java` lives in the system temp directory and reports MSG_TYPE/SOURCE_TYPE distribution plus rows with MSG_URL.
- Under Git Bash/MSYS the Java classpath must use a Windows-style path; a POSIX path raises `ClassNotFoundException: dm.jdbc.driver.DmDriver`.
- DBX has 20 tools installed but `dbx` was not callable as a command in this session.

<!-- MEMORY_FIELDS
{
  "category": "debug_database",
  "name": "dameng_msg_db",
  "source_extraction_id": "67a2e69681d442a0a0a003fda33558a7",
  "version": 1,
  "memory_type": "entities"
}
-->
# 摘要
# C-End Backend And Database Pitfalls
Verified backend compilation and database-query constraints for story1546 C-end leasing work.

## Backend Build
- Backend compilation requires JDK21 and a clean target: set `JAVA_HOME=D:/sdk/apps/temurin21-jdk/21.0.13-9.0`, run `rm -rf zhi3-presale/target`, then `mvn -pl zhi3-presale compile`; default JDK8 will fail.
- Some master.xml changelog parts are not registered; new scripts must add a changeSet to master with a columnExists guard.

## Database Checks
- In Dameng DBX, `USER_COL_COMMENTS` has no `DATA_TYPE` column; use `USER_TAB_COLUMNS` for column queries.
- DBX queries must include `connection_name`; Dameng column checks should use `ALL_TAB_COLUMNS`, and the `COMMENTS` column does not exist.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "tech_patterns",
  "name": "c_end_backend",
  "source_extraction_id": "d6feb231dbbe45b683c32518436f79a5",
  "version": 1,
  "memory_type": "entities"
}
-->
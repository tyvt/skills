# 摘要
# C-End Log And Query Triage
Verified log locations and query-handling rules for story1546 C-end leasing troubleshooting.

## Log Locations
- Worktree logs under LOG_PATH_IS_UNDEFINED/APP_NAME_IS_UNDEFINED were empty on 2026-12-09 because the logback path was unresolved; usable zhi3-presale logs were under D:/root/logs/zhi2/zhi3-presale.
- The zhi3-presale error.log was stale from 2026-10-25 and recorded Seata failures to 192.168.1.110:18091; use application.log for 2026-12-09 exceptions.
- On 2026-12-09, application.log recorded GlobalExceptionHandler entries for /leaseContract/c/detail, /leaseContract/c/propertyRightVerification, /leaseContract/c/verificationInfo, /leaseContract/c/certificate, and /leaseContract/c/extensionSave.

## Query Triage
- git grep output is easily truncated; query a specific file or narrow path.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "tech_patterns",
  "name": "c_end_logging",
  "source_extraction_id": "d6feb231dbbe45b683c32518436f79a5",
  "version": 1,
  "memory_type": "entities"
}
-->
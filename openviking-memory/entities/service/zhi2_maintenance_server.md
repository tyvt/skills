# zhi2 Maintenance Server（记录）
Backend maintenance service involved in fund-usage and miniapp account checks for 园区V2H5.

## Process
- Local `zhi2-maintenance-server.jar` ran as PID 23852.

## Endpoint Findings
- hop20 corrected the maintenance problem to stale `172.10.12.20:9605` missing `listProjectApplyByProjectId`, which the user removed.
- `maintenance/miniapp/account/dealPage` and `detail` returned 404.

<!-- MEMORY_FIELDS
{
  "category": "service",
  "name": "zhi2_maintenance_server",
  "source_extraction_ids": [
    "607894f853b14917bfb3efb737db2f55",
    "a43dadf8eea14218871cd4a86c4131e6"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->
# zhi2 Autonomy Server（记录）
Backend service involved in gateway routing and publicity-owner apply data for 园区V2H5.

## Instances and Code Path
- Nacos showed two healthy zhi2-autonomy instances `192.168.1.129:9606` and `172.10.12.20:9606`; the old remote instance caused gateway routing problems.
- In zhi2-autonomy `PublicityOwnerServiceImpl.java`, `listProjectApply(Long projectId)` is at line 110 and calls `remoteMaintenanceOwnerService.listProjectApplyByProjectId(projectId)` at line 114 via `RemoteMaintenanceOwnerService` at line 73.
- Local `zhi2-autonomy-server.jar` ran as PID 37408.

## Apply Result
- Interface B returned HTTP 200 with `data=[]`.
- `data=[]` was due to `listProjectApply` filters: same complexCode, project sortId plus subcategories, maintenanceProjectCode null, bizState FINISHED, theState VALID; project 64162 had no matching applies.

<!-- MEMORY_FIELDS
{
  "category": "service",
  "name": "zhi2_autonomy_server",
  "source_extraction_ids": [
    "607894f853b14917bfb3efb737db2f55",
    "a43dadf8eea14218871cd4a86c4131e6"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->
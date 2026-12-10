# zhi2-maintenance-api（实体记录）
zhi2-maintenance-api is a com.zhishu Maven API artifact used by zhi2-autonomy-server and maintenance clients in the 园区V2H5 system.

## Version Relations
- The maintenance POM shown on 2026-12-08 has parent version 2.5-SNAPSHOT.
- zhi2-autonomy-server expects zhi2-maintenance-api:2.6.1-SNAPSHOT.
- On 2026-12-08, the 园区 branch had zhi2-property at 2.6.1-SNAPSHOT and zhi2-maintenance on develop/v2.6.2-yuanqu-wg, while the 惠山 branch stack used 2.5-SNAPSHOT.
- On 2026-12-08, `RemoteMaintenanceOwnerService.java` in zhi2-maintenance-api declared `GET /miniapp/owner/listProjectApplyByProjectId` (lines 22-23), returning `JsonResult<List<OwnerProjectApplyVo>>` with `projectId: Long`.

## Build Checks
- On 2026-12-08, compiling maintenance-api and maintenance-server succeeded with EXIT=0.
- The required 2.6.1-SNAPSHOT dependency artifacts `com.zhishu:zhi2-property-api:jar:2.6.1-SNAPSHOT` and `com.zhishu:zhi2-external-api:jar:2.6.1-SNAPSHOT` were not found in nexus-zhi or nexus-zs at `http://nexus.zhi.com/repository/maven-public/`; the local repo had only `.lastUpdated` files for `zhi2-property-api-2.6.1-SNAPSHOT.jar` and `.pom`.
- On 2026-12-08, offline builds could not access nexus-zhi/nexus-zs because artifacts had not been downloaded, and the online build also failed to resolve those SNAPSHOTs.
- On 2026-12-08, the resolution direction was to build/install same-repository submodules locally and align all submodules to `develop/v2.6.2-yuanqu-wg`.

<!-- MEMORY_FIELDS
{
  "category": "software_module",
  "name": "zhi2_maintenance_api",
  "source_extraction_id": "4252a95ee8594ebfb71a4bd88c5d67a5",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->
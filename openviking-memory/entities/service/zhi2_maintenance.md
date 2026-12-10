# zhi2-maintenance（实体记录）
zhi2-maintenance is a Java Spring Boot backend service in the 园区V2H5 system providing maintenance APIs and owner-facing miniapp interfaces.

## Deployment
- On 2026-12-08, it ran on port 9605, used Spring profile `dev`, and registered in Nacos as `zhi2-maintenance` at `192.168.1.129:9605`, `DEFAULT_GROUP`, namespace `suzhou-yuanqu-benefit`.
- The local `zhi2-maintenance-server.jar` was repackaged successfully on 2026-12-08 14:19 with size 323151074 bytes; the 园区 branch jar is a fat jar, unlike the 惠山 branch thin jar.
- On 2026-12-08, the DM host resolved locally to `172.9.4.1` with DNS `192.168.1.80` and ping succeeded, but the dbx agent RPC timed out on connect, so verification moved to the browser flow.
- On 2026-12-08, a Feign call from autonomy first got a Spring 404 because an old remote maintenance instance was still registered in Nacos; it reached local 9605 after deregistration.

## Endpoints and Flow
- `MiniAppController.java` in `zhi2-maintenance-server` maps `/v2.0/maintenance/miniapp/`, exposes `GET /owner/listProjectApplyByProjectId` (lines 112-113) with Long `projectId`, and on 2026-12-08 `projectId=64162` returned HTTP 200, `code=200`, `data=[]`.
- A direct `projectId=156` call returned HTTP 400 with `维修项目不存在`, confirming the endpoint existed and 156 was not a valid maintenance project; test account `13451970351` used that projectId.
- `MiniAppController.java` also exposes `GET /owner/selectMaintenanceProjectPage` (lines 223-228) and `GET /owner/selectMaintenanceApplyPage` (lines 166-172), both requiring `houseCode`; direct calls with `H320571000211980` returned `total=0` for projects and applies.
- `MiniAppController.java:109,117,147` indicates the endpoint does not throw, reuses `listProjectApply` for category/publicity/decision filters, maps raw fields, avoids an exception by pre-querying the project, and calls `maintenanceApplyService.listProjectApply(projectId, null)`.
- `MaintenanceApplyController.java:49-52` exposes `GET /listProjectApply` with `id` and optional `keyWord`, delegating to `maintenanceApplyService.listProjectApply(projectId, keyWord)`, which `MaintenanceApplyService.java:45` declares.

## Apply Query Logic
- `MaintenanceApplyServiceImpl.java:212-246` validates the project, throws `ServiceException("维修项目不存在")` if absent, obtains categories and subcategories via `remoteFacilityDefinitionService.getAllSubDefinition(sortId)`, and includes the project `sortId`.
- The query filters applies to the same `complexCode`, matching `sortIds`, null `maintenanceProjectCode`, `bizState=FINISHED`, `theState=VALID`, `keyWord` in `maintenanceApplyNo` or `maintenanceName`, and, for emergency `declareType`, only the same `declareType`.
- For common `declareType`, the service calls `filterPublicity` and `filterDecision`; when `applyList` is empty, it returns an empty list before these filters.
- Configuration uses Dameng driver `dm.jdbc.driver.DmDriver` and URL `jdbc:dm://dameng.v2.benefit.yuanqu.suzhou.dev.zhi.com:5236?SCHEMA=ZHISHU_MAINTENANCE`, with `compatibleMode=oracle`, `columnNameUpperCase=false`, and `keyWords=MODEL`.
- SMTP configuration uses host `smtp.ym.163.com`, `licenseUrl https://zhishu.vip`, `url http://192.168.1.137:8887/EstateManagement`, and host `192.168.1.12`.

## Empty Apply List Root Cause
- On 2026-12-08 the filter constants were confirmed: `FlowableConstants.BizState.FINISHED = "2"` (`FlowableConstants.java:79` and `:116`) and `DataConstants.TheState.VALID = "0"` (`zhi2-maintenance-server DataConstants.java:23`).
- A 2026-12-08 database audit found zero UNLINKED applies with `biz_state=2/the_state=0`: every UNLINKED apply is `biz=0/the=1` (deleted), and every `biz=2/the=0` apply is LINKED, so no row satisfies `maintenance_project_code IS NULL` plus `bizState=2` plus `theState=0`.
- Therefore `maintenanceApplyService.listProjectApply` returns `[]` for any `projectId`; the "select application" branch reached from budget/final-account announcement deep links is structurally unreachable, not a project-64162-only issue.

## Configuration And Build
- Spring application name is zhi2-maintenance; bean definition overriding is allowed; config file extension is yml.
- Local startup requires `-Dfile.encoding=UTF-8` to avoid Nacos Chinese YAML `MalformedInputException`; Maven under MSYS requires `cmd.exe /c` because launching `mvn` through nohup failed with a Win32 error.
- Nacos discovery and config server address is `nacos.${spring.profiles.active}.zhi.com`; username is nacos and password is stored as a privacy credential reference.
- Nacos namespace for both discovery and config is `suzhou-yuanqu-benefit` on branch `develop/v2.6.2-yuanqu-wg`; branch `develop/v2.6.2-huishan` uses `wuxi-huishan-product`, which is wrong for the Suzhou Yuanqu benefit chain.
- Parent sets `spring-cloud.version=2021.0.0` and `spring-cloud-alibaba.version=2021.1`; Nacos config/discovery starters resolve to 2021.1 and `nacos-client` to 2.0.4.
- maven-jar-plugin adds a Class-Path manifest with `classpathPrefix=lib/` and `useUniqueVersions=false`; spring-boot-maven-plugin includes only dummy `nothing`, excluding normal JAR dependencies; maven-dependency-plugin copies dependencies to `${project.build.directory}/lib` during `prepare-package`.
- Shared config data IDs are `application`, `shared-druid`, `shared-redis`, `shared-seata`, and `shared-sms`, each suffixed with `.${spring.cloud.nacos.config.file-extension}`.
- Seata RPC logging level is error for `io.seata.core.rpc`; debug log path is `logs/${spring.application.name}/debug.log`.

<!-- MEMORY_FIELDS
{
  "category": "service",
  "name": "zhi2_maintenance",
  "source_extraction_id": "38695e9b739c4a668abb98a16a046383",
  "version": 7,
  "memory_type": "entities"
}
-->
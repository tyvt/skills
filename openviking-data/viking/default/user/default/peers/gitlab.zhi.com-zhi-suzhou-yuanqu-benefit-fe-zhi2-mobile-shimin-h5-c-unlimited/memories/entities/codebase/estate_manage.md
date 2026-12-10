# estate-manage（实体记录）
Backend monorepo used by the zt1497 deep-link chain, including autonomy, maintenance, property, and G-end push tooling.

## Branches and Builds
- Directory `D:/repository/estate-manage`; on 2026-12-08 all 14 estate-manage submodules were switched to `develop/v2.6.2-yuanqu-wg`.
- Previous maintenance/evaluation/external/credit/benefit-api/benefit-server/common-*/data-property/service-expand branches were `develop/v2.6.2-huishan` with namespace `wuxi-huishan-product`, which caused namespace and 2.5/2.6.1 version mixing.
- zhi2-autonomy was switched to `develop/v2.6.2-yuanqu-wg` based on origin with tracking; parent repo `develop/v2.6.2-yuanqu-wg @550b71c` was dirty=13. User instruction 2026-12-08: start two local services so Nacos shows them, the user would shut down other environment services, do not change nginx proxy, check whether branches are wrong, change yml if needed, zhi2-property must also switch, and `v2.6.2-yuanqu-wg` is the unified branch.
- Maintenance build `mvn -pl zhi2-maintenance/zhi2-maintenance-server clean install -DskipTests` succeeded with 323MB jar, `Started ZhishuMaintenanceApplication in 23.6s`, Nacos `zhi2-maintenance` at `192.168.1.129:9605`, and port 9605 listening PID 23852.
- Autonomy build `mvn -pl zhi2-autonomy/zhi2-autonomy-server -am install -DskipTests` succeeded 18/18 in 27.9s, finished 14:33:49, jar 309MB; `cmd.exe /c .task-state/run-autonomy.cmd` started `ZhishuAutonomyApplication in 18.772s`, registered `zhi2-autonomy 192.168.1.129:9606`, port 9606 listening PID 37408, with UTF-8 JVM flags.
- Nacos stale instances were later taken offline by the user; only `192.168.1.129:9606 healthy=True` for autonomy and `192.168.1.129:9605` for maintenance remained in `suzhou-yuanqu-benefit`. Startup scripts are `estate-manage/.task-state/{run-maint.cmd,run-autonomy.cmd}`; build logs include `autonomy-build3.log` and `maint-build*.log`.

## Backend Anchors and Fixes
- Backend change anchors are `zhi2-autonomy/.../PublicityMaintenanceCallBackServiceImpl.java:72-112`; new interface references include `PublicityOwnerController.java`, `MiniAppController.java`, `MaintenanceApplyServiceImpl.java`, `MaintenanceApplyController.java`, `RemoteMaintenanceService.java`, and `RemotePropertyContractService.java`.
- Push msgUrl anchors are `DecisionServiceImpl.java:1324-1353` (⑥elect, ⑩decision), `DecisionManageServiceImpl.java:1080-1103`, and `PublicityMaintenanceCallBackServiceImpl.java:76-87` (②③ `apply-list?stage=Y/J`).
- Deep-link anchors are `PublicityMaintenanceCallBackServiceImpl.java:85` writing `/pages_sinking_fund/apply-list?projectId=<relBusinessId>&stage=<stage>`, `MiniAppController.java:112` for `listProjectApplyByProjectId`, and `FundUsageController.java:83` for `owner/selectHousePage`.
- Maintenance `MiniAppController.java` was adapted to the园区 branch by resolving a stash-pop conflict: 惠山-only `MfAccountAuthHelper`/`RemoteCompanyRecordService` injection was replaced by inline `SecurityUtils.getUserId()` + `remoteCtUserService.getByUserId()` + `remoteHouseService.pageByCertNumber(1, Integer.MAX_VALUE, idNumber).getRows()`, with `CollUtil`/`RemoteHouseService` imports added and the orphan `MfAccountAuthHelper` import removed.
- A pre-existing园区 compile error was fixed: `OwnerCommitteeVersionServiceImpl.java:1307` called `remotePropertyContractService.getById(filing.getPropertyContractId())` (introduced by commit `f1624174`, task 1641, 2026-12-07), while `RemotePropertyContractService` only had `getByComplexId`/`getComplexCountByCompanyId`; `getById` was added at `zhi2-property-api/.../propertyContract/RemotePropertyContractService.java:31` aligned with `PropertyContractController.java:112 getInfo`, and fallback was added at `RemotePropertyContractFallbackFactory.java:31`.

## Data, Gateway, and Database
- Real projectId/complexId was 156 (东湖大郡花园一期), community 东湖大郡社区居委会; later tests used projectId 64162.
- `listProjectApply?projectId=156` first returned native 404 because zhi2-autonomy was not running (Nacos `172.10.12.20:9606`, direct 503; gateway and signing normal); after branch fix, localhost 8201 returned `{"code":401,"msg":"令牌不能为空"}`, and direct 9606 later returned `{"code":500,"msg":"服务器异常"}` from GlobalExceptionHandler FeignException because projectId=156 was not a maintenance project, so it was test data error.
- Correct data entry was fundusage `/maintenance/fundusage/owner/selectHousePage?pageNum=1&pageSize=100&complexId=156` (`FundUsageController.java:83`), which reached `pages_sinking_fund/index`; earlier miniapp `projectId=156`/`houseCode=H320571000211980` were empty.
- DBX dameng connections timed out; use JDBC direct `jdbc:dm://dameng.v2.benefit.yuanqu.suzhou.dev.zhi.com:5236?SCHEMA=ZHISHU_PROPERTY`, `SYSDBA/DaMeng_qZXhjHBFdEB8kInP`, driver `~/.m2/repository/com/dameng/DmJdbcDriver18/8.1.3.62/DmJdbcDriver18-8.1.3.62.jar` with Windows classpath `;%USERPROFILE%/...`; `SYS_MSG` owner is `COMMON_FRAMEWORK` (`MSG_URL/SOURCE_TYPE/SOURCE_ID`) and `T_MSG_READ_RECORD` owner is `ZHISHU_PROPERTY` with 10 rows.
- Gateway 401 `x-proxy-url: 172.10.12.20:8080` was associated with dual Nacos autonomy instances: `192.168.1.129:9606` good and `172.10.12.20:9606` old causing route/401; check the hit instance first. Zentao story 1497 latest note is in `zt_action` (new Zentao id `4027e274`, database `zentao`, DBX query): id=106206, long text via `SUBSTRING` segments `UNION ALL`.

## Local Property and Tooling
- Local property service restarted in hop19 from `D:/repository/estate-manage/zhi2-property/zhi2-property-server/target/zhi2-property-server.jar` using `java -Dfile.encoding=UTF-8 -Dspring.cloud.nacos.discovery.register=false -jar <jar> --server.port=9604`; log `$TEMP/property-local-hop18.log`, job `bash-40ccea0f591d4b2d`, and 9604 started with 404 on GET without params expected.
- Local property service does not provide `/property/msg/page` because it has no appMsg code and returns total=0; portal msg/page goes through the common-framework gateway, so do not restart or change this service for list data.
- G-end tools are `$TEMP/g_push.py` (`add <pid> <stage>` / `publish <msgId>`) and `$TEMP/g_custom.py` (`elect`/`decision` custom msgUrl); BASE is `unlimited.g.h5.admin...` and token is `$TEMP/g-token.txt` len=251.
- MSYS `nohup mvn` failed; use `.cmd` scripts (`call D:/sdk/apps/maven/current/bin/mvn.cmd ... > log 2>&1` plus `echo EXIT=%ERRORLEVEL%`) with `cmd.exe /c` and background mode. Fat-jar file locks require `taskkill /F /PID <pid>` before rebuild; after branch changes run `mvn clean` to clear stale target/classes.
- `ops_glob` pattern is an array; OpenViking is slow and should be replaced by grep on failure.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "codebase",
  "name": "estate_manage",
  "source_extraction_id": "dbf4ebdf811a4efa8b2aa3ccf1029680",
  "version": 1,
  "memory_type": "entities"
}
-->
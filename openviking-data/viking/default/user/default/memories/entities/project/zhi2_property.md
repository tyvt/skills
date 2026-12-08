# zhi2-property
zhi2-property is a backend real-estate submodule at `D:\repository\estate-manage\zhi2-property` used by the notice query of the 家园区一网通办 project.

## Structure
- Main submodule path: `D:\repository\estate-manage\zhi2-property`.
- Notice controller: `D:\repository\estate-manage\zhi2-property\zhi2-property-server\src\main\java\com\zhishu\property\msg\controller\MsgController.java`.
- Notice service: `D:\repository\estate-manage\zhi2-property\zhi2-property-server\src\main\java\com\zhishu\property\msg\service\impl\MsgServiceImpl.java`.
- VO `SysMsgVo` is at `D:\repository\estate-manage\common-framework\common-framework-api\src\main\java\com\zhishu\system\api\msg\domain\SysMsgVo.java`.

## Notice Endpoint
- `GET /v2.0/property/msg/page` returns `PageResult<SysMsgVo>` and delegates to `msgService.page(...)`.
- Endpoint parameters: `pageNum`, `pageSize`, `code`, `displayLocation`, `msgType`, `keyWord`, `startTime`, `endTime`, `isEffective`, and `msgBizType`.
- `MsgService.page` has the same parameter signature used by the controller.

## Query Behavior
- `MsgServiceImpl.page` checks `SecurityUtils.isLogin()`; if the user is not logged in, it returns an empty `PageResult`.
- When `code` is empty, the query calls `remoteNoticeService.listLastest(pageNum, pageSize, displayLocation, msgType, deptIds, keyWord, startTime, endTime, msgBizType)`.
- When `code` is provided, `deptId` is resolved by `displayLocation` through complex, community, or subdistrict, and the query calls `remoteNoticeService.list(pageNum, pageSize, displayLocation, msgType, keyWord, deptId, startTime, endTime, isEffective, msgBizType)`.
- `listComplexByUserId` searches valid audited identities, houses, buildings, and complex ranges; if houses, buildings, or complexes are missing, it logs a warning and returns an empty list to avoid HTTP 500.

## Message Read-Receipt Feature
- Goal (2026-12-08, task zt1497): backfill `readFlag` into announcement/message page result rows so clients know which messages a user has read.
- New Liquibase changelog `v2.6.2-zt1497-msg-read.sql` under `zhi2-property-server/src/main/resources/liquibase/dm/sql/changelog/`; `master.xml` was updated to register it.
- New files: `MsgReadRecord.java` (entity, `com.zhishu.property.msg.domain`), `MsgReadRecordMapper.java` (mapper, `com.zhishu.property.msg.mapper`), and `AnnouncementVo.java` (VO, `com.zhishu.property.msg.domain`).
- `MsgService.java` and `MsgServiceImpl.java` were modified to backfill `readFlag` in `page()`; as of 2026-12-08, the service implementation was still being restructured after an `else` block was opened.
- DDL followed Dameng conventions from `liquibase/dm/sql/changelog/知识库表新增.sql`; `BaseDO` (`com.zhishu.mybatis.domain`) supplies audit and `@TableLogic` fields, and `PageResult.getRows()`/`setRows()` is used to manipulate rows.

## Property Contract Feign Client
- `PropertyContractController` em `zhi2-property-server/.../propertyContract/controller/` expõe `GET /v2.0/property/propertyContract/{propertyContractId}` (getInfo) retornando `JsonResult<PropertyContractVo>`, além de `GET /getByComplexId/{complexId}`, `POST /getByComplexIds/` e `GET /getCurrent/{complexId}`.
- Em 2026-12-08 foi adicionado `getById(Long propertyContractId)` retornando `JsonResult<PropertyContractVo>` à interface Feign `RemotePropertyContractService` (`zhi2-property-api/.../propertyContract/`) e o override correspondente em `RemotePropertyContractFallbackFactory` retornando `JsonResult.fail(...)`.
- Causa raiz do erro de compilação: o commit f1624174 (task 1641 "业委会备案-字段增加", jiangxuezhe, 2026-12-07) adicionou a chamada `remotePropertyContractService.getById(filing.getPropertyContractId())` em `OwnerCommitteeVersionServiceImpl.java:1307` (zhi2-autonomy-server) sem o método Feign correspondente no submódulo zhi2-property; a branch huishan também não tinha `getById`.
- Build Maven do módulo autonomy: `mvn.cmd -pl zhi2-autonomy/zhi2-autonomy-server -am install -DskipTests`, com Maven em `D:\sdk\apps\maven\current\bin\mvn.cmd` e JDK Temurin8 em `D:\sdk\apps\temurin8-jdk\current\bin\java.exe`; scripts em `.task-state/autonomy-build.cmd` e `.task-state/run-autonomy.cmd`.

## Local Property Service Build and Startup (2026-12-08)
- Local property service JAR: D:/repository/estate-manage/zhi2-property/zhi2-property-server/target/zhi2-property-server.jar.
- Build with `mvn -pl zhi2-property-server -am clean package -DskipTests -q`; clean is mandatory because a stale target PubLedgerMapper.xml referenced the deleted class PubLedgerListDto and broke startup.
- Start with `java -Dfile.encoding=UTF-8 -Dspring.cloud.nacos.discovery.register=false -jar <jar> --server.port=9604`; adding `-Dliquibase.should-run=true -Dspring.liquibase.should-run=true` was ineffective.
- `-Dfile.encoding=UTF-8` is mandatory or Nacos config loading throws MalformedInputException; Nacos discovery must stay enabled with register=false or Feign cannot find common-framework and /page returns 503.
- Nacos dev was reachable at 192.168.1.71:8848 with readable config; on 2026-12-08 the JAR restarted in the background and started successfully (Tomcat http-nio-9604, ZhishuPropertyApplication in about 35s), and 404 on GET without params is expected.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi2_property",
  "source_extraction_id": "4f8a9a57b93943f38d03ab48fab0d31e",
  "version": 4,
  "source_extraction_ids": [
    "439179e3d85b4a9492e35ff8c9c1243f",
    "b34e5a0815994a718b457c7add92b74a"
  ],
  "memory_type": "entities"
}
-->
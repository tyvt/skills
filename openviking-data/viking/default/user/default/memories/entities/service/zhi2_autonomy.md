# zhi2-autonomy
zhi2-autonomy is the Java Spring Boot backend for the suzhou-yuanqu-benefit V2H5 property-management system, providing autonomy, decision, and publicity APIs.

## Deployment and Nacos
- It runs on port 9606 and registers to Nacos as `zhi2-autonomy` at `192.168.1.129:9606`.
- It uses Nacos namespace `suzhou-yuanqu-benefit` for discovery and configuration, Spring dev profile, and `nacos.dev.zhi.com`.
- Nacos credentials are referenced at `viking://~/privacy/credential/nacos-taicang-dev`.
- On 2026-12-08, after recompilation, 9606 restarted successfully in 18.7s and registered to `suzhou-yuanqu-benefit`; 9605 zhi2-maintenance stayed normal.
- On 2026-12-08, Nacos showed healthy instances `192.168.1.129:9606` and old `172.10.12.20:9606`; per handover, the user was responsible for taking other environments' instances offline.

## Local Startup and Redis
- A 2026-12-09 goal was to start locally on 9606, register to `wuxi-xishan-benefit` (`nacos.dev.zhi.com:8848`), and test visibility of `decisionId=2130548898501509120` to diagnose "deployed but still wrong".
- Nacos `shared-redis.yml` forced `spring.redis.port=6379`; `--spring.redis.port`, `-Dspring.redis.port`, and `SPRING_APPLICATION_JSON` overrides failed; `192.168.1.100:6379` was unreachable while `16379` was open.
- A portproxy `127.0.0.1:6379 -> 192.168.1.100:16379` was added and verified on 2026-12-09; hosts `redis` was pointed to `127.0.0.1`.
- A curl response was HTTP 200 with `decisionRangeIds:[]`; suspicion was old dev logic/instance, requiring checks of jar restart and gateway routing to old 9606.
- The earlier constraint was not to change shared Nacos config because `wuxi-xishan-benefit` is shared dev; no local redis-server/docker was available; hosts `192.168.1.100 redis` was to be rolled back if unused.

## Publicity Deep Links
- `PublicityMaintenanceCallBackServiceImpl.java` sends completion messages with `sourceType=MAINTENANCE`, `sourceId=publicityInfo.publicityId`, and stage from `getMaintenanceStage(publicityType)`.
- G-stage (budget estimate) msgUrl is `/pages_sinking_fund/detail?applyId={applyNo}&stage=G`; `applyNo` is `relBusinessCode` (application number).
- Budget/final-account msgUrl is `/pages_sinking_fund/apply-list?projectId={projectId}&stage={stage}` (`PublicityMaintenanceCallBackServiceImpl.java:85`); `projectId` is `relBusinessId` because after 2021 `relBusinessCode` was no longer a project ID (`PublicityApiImpl#listByStage`).

## API and Build Fixes
- `/v2.0/autonomy/publicity/owner/listProjectApply` is called through Feign client `RemoteMaintenanceOwnerService.listProjectApplyByProjectId(Long)` at `PublicityOwnerServiceImpl.java:114`; gateway 8201 requires signature/token, and tokenless direct access returned HTTP 401 `令牌不能为空`.
- On 2026-12-08, direct 9606 `listProjectApply?projectId=156` changed from native 404 to HTTP 400 business response `{"code":500,"msg":"服务器异常","data":null}`; gateway 8201 HAR showed `x-proxy-url` to `http://172.10.12.20:8080/v2.0/autonomy/publicity/owner/listProjectApply?projectId=156`, routing to an old remote instance that returned 404, and repeated requests returned `{"code":500,"msg":"内部服务器错误"}`.
- On 2026-12-08, commit `f1624174` (task 1641) added `remotePropertyContractService.getById()` at `OwnerCommitteeVersionServiceImpl.java:1307`, but Feign interface `RemotePropertyContractService` lacked that method; the error was pre-existing on the `yuanqu` branch.
- Minimal fix: add `getById` to `RemotePropertyContractService.java`, aligned with `GET /v2.0/property/propertyContract/{id}`, and add matching fallback in `RemotePropertyContractFallbackFactory.java` without changing the caller.
- On 2026-12-08, `mvn -pl zhi2-autonomy/zhi2-autonomy-server -am install -DskipTests` achieved `BUILD SUCCESS` (18 modules), and the jar was rebuilt at 14:33.

<!-- MEMORY_FIELDS
{
  "category": "service",
  "name": "zhi2_autonomy",
  "source_extraction_id": "ef3c0d627df648048cda27ad0dfa0f23",
  "version": 5,
  "memory_type": "entities"
}
-->
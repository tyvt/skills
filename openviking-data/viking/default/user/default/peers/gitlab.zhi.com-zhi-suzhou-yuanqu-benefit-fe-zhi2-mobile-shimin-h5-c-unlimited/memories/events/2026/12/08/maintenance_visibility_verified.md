# Summary
By 2026-12-08, the handoff recorded that MiniAppController.java had @RequestMapping("/v2.0/maintenance/miniapp/") and used SecurityUtils.getUserId and remoteCtUserService.getByUserId to obtain idNumber, returning an empty PageResult when unauthorized; RemoteMaintenanceService.java used @FeignClient with RemoteDepositNoticeFallbackFactory, and a newly created independent Feign client must not attach that fallback.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...17 | - hop3 已核实 7 条事实（继承，勿重查）：worktree 快照；`zhi2-autonomy-server/pom.xml:112` 已依赖 `zhi2-maintenance-api`；`PublicityOwnerController.java:31-35` 仅 `/detail`、`PublicityOwnerService.java:18` 仅 detail；`RemoteMaintenanceService.java:14-25` 仅两方法且 fallbackFactory 泛型 smell；`MiniAppController.java:86-110` 可见性范式；`MaintenanceApplyServiceImpl.java:226-259` projectId 空/查不到抛异常；common-framework 无通用 token 透传但 autonomy 可用 `SecurityUtils.getUserId()`。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...[Notice: revision=34f2ff90d4a1d891b4c0f2c81d3596336090c6d4ec7b902a6dd3299a42e20676; bytes=12118.]
21 |   3. `MiniAppController.java`（273行）`:56 @RequestMapping("/v2.0/maintenance/miniapp/")`；`:59-84` 注入（:62 remoteCtUserService、:64 maintenanceApplyService、:72 maintenanceProjectService）；可见性范式 `:91-101`（SecurityUtils.getUserId → remoteCtUserService.getByUserId → idNumber，空返回 PageResult）。
22 |   4. `RemoteMaintenanceService.java`（25行）`:14 @FeignClient(path="/v2.0/maintenance", value="${feign-service.maintenance:zhi2-maintenance}", fallbackFactory=RemoteDepositNoticeFallbackFactory.class)`；新建独立 Feign 时**不挂该 fallback**。...

<!-- MEMORY_FIELDS
{
  "event_name": "maintenance_visibility_verified",
  "goal": "Verify visibility pattern",
  "summary": "By 2026-12-08, the handoff recorded that MiniAppController.java had @RequestMapping(\"/v2.0/maintenance/miniapp/\") and used SecurityUtils.getUserId and remoteCtUserService.getByUserId to obtain idNumber, returning an empty PageResult when unauthorized; RemoteMaintenanceService.java used @FeignClient with RemoteDepositNoticeFallbackFactory, and a newly created independent Feign client must not attach that fallback.",
  "ranges": "15-18,50-54",
  "source_extraction_id": "632e910d388f4c1baa9abe6513848abd",
  "version": 1,
  "memory_type": "events"
}
-->
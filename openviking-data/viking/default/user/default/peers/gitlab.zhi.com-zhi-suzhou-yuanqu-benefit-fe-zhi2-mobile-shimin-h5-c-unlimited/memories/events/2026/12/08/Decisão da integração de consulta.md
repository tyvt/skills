# Decisão da integração de consulta（记录）
Em 2026-12-08, ficou decidido manter o endpoint externo em `zhi2-autonomy` (`PublicityOwnerController` e `PublicityOwnerServiceImpl`) e usar Feign para buscar os dados em `zhi2-maintenance`, preservando o local de implementação aprovado e evitando nova revisão do plano.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...relBusinessCode 不作 projectId（预算/决算用 relBusinessId）。
31 |
32 | ## 接手后端新接口：落点决策（Hop=2 已定，勿反复权衡）
33 | - **approved 计划第 3 步落点 = zhi2-autonomy 的 `PublicityOwnerController`/`PublicityOwnerServiceImpl`**（计划 E4、第三步表格）。为**不偏离落点、免重新 plan_review+用户确认**：保留该对外端点，内部用 **Feign** 取数。
34 | - 数据真相：`maintenance_apply` 表与 G 端 `listProjectApply` 均在 **zhi2-maintenance**，autonomy 无直查权限；`RemoteMaintenanceService`（`zhi2-maintenance-api/.../maintenance/RemoteMaintenanceService.java:14-25`，`@FeignClient(path="/v2.0/maintenance", value="${feign-service.maintenance:zhi2-maintenance}", fallbackFactory=RemoteDepositNoticeFallbackFactory.class)`）目前仅 qryOpenAccInfo/decisionResultCallback 两个方法，autonomy 已依赖该 api（如 `DecisionServiceImpl.java:96,256`）。
35 | - 推荐实现（保持落点，Hop=3 执行）：
36 |   1. `zhi2-maintenance-api` 新增共享 VO（如 `.../maintenance/domain/OwnerProjectApplyVo`）：applyNo / applyName / objectType(←sortName) / objectName(←facilityName)。
37 |   2. `RemoteMaintenanceService` 加方法 `@GetMapping("/miniapp/owner/listProjectApplyByProjectId")` 返回 `JsonResult<List<OwnerProjectApplyVo>>`，入参 `projectId`。**注意现有 fallbackFactory 是 `FallbackFactory<RemoteDepositNoticeService>` 却挂在 RemoteMaintenanceService 上（既有 design smell）；为避免 fallback 缺方法，建议新建一个独立 Feign 接口（如 `RemoteMaintenanceOwnerService`，不挂该 fallback 或自带正确 fallback）**。
38 |   3. `zhi2-maintenance-server` 的 `MiniAppController`（`/v2.0/maintenance/miniapp/`，已有 `SecurityUtils`+`remoteCtUserService` 取 idNumber 的业主可见性范式，见 `:86-110`）加 endpoint，内部 `maintenanceApplyService.listProjectApply(projectId, null)`（`MaintenanceApplyServiceImpl.java:226-259`，已做公示/表决过滤、只取未关联项目的申请），映射为 VO；projectId 空/查不到返回空列表不报错。
39 |   4. `PublicityOwnerServiceImpl` 注入 Feign，新增 `listProjectApply(projectId)` 调 Feign；`PublicityOwnerService` 加签名；`PublicityOwnerController` 加 `@GetMapping("/listProjectApply")` 返回 `JsonResult<List<VO>>`（业主登录态，无 @RequiresPermissions）。
40 |   5. 用户范围校验：优先复用 maintenance 侧按 idNumber/complexCode 过滤；若 plan 要求「projectId 校验当前用户所属小区/项目 dept 范围」，在 maintenance endpoint 用 `projectService.getById(projectId).getComplexCode()` 与当前用户可见 complexCode 比对，无权返回空列表。
41 | - **若 Hop=3 判定必须改落点到 zhi2-maintenance**：属偏离 approved 计划，须先 plan_review + 用户确认，不可静默改。
42 |
[Notice: 21 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=43; omitted=25; matched=67; failed=0.]

<!-- MEMORY_FIELDS
{
  "event_name": "Decisão da integração de consulta",
  "goal": "Definir integração",
  "summary": "Em 2026-12-08, ficou decidido manter o endpoint externo em `zhi2-autonomy` (`PublicityOwnerController` e `PublicityOwnerServiceImpl`) e usar Feign para buscar os dados em `zhi2-maintenance`, preservando o local de implementação aprovado e evitando nova revisão do plano.",
  "ranges": "55-69",
  "source_extraction_id": "d5cc84b3ecd746ebbcbc1abc80a7e721",
  "version": 1,
  "memory_type": "events"
}
-->
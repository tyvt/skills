# Summary
On 2026-12-08, the handoff recorded that the approved external landing point would remain in zhi2-autonomy PublicityOwnerController and PublicityOwnerServiceImpl, backed by an independent Feign client and a new maintenance endpoint; the plan required a shared VO, owner endpoint calls, and user-scope validation, and changing the landing point required plan_review plus renewed user confirmation.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...40 | - **落点决策（hop2 已定，勿反复权衡）**：approved 计划第 3 步对外落点=`zhi2-autonomy` 的 `PublicityOwnerController`/`PublicityOwnerServiceImpl`，内部用 Feign 取数。保持落点免重新 plan_review+用户确认。推荐 5 步（VO 字段按事实 8 修正）：
41 |   1. `zhi2-maintenance-api` 新增共享 VO（如 `api/maintenance/domain/OwnerProjectApplyVo`）：字段**用原始名** maintenanceApplyNo/applyName 或 maintenanceName/sortName/facilityName/displayState/applyTime；若前端要 applyName/objectType/objectName，则在 VO 上同时提供两套 getter 或直接在 Feign 映射成前端需要的键名（务必与 `mapApplyRow` 对齐，见事实 8）。
42 |   2. 新建独立 Feign（如 `RemoteMaintenanceOwnerService`，`@FeignClient(path="/v2.0/maintenance", value="${feign-service.maintenance:zhi2-maintenance}")`，不挂 fallbackFactory），加 `@GetMapping("/miniapp/owner/listProjectApplyByProjectId")` 返回 `JsonResult<List<OwnerProjectApplyVo>>`，入参 projectId（+可选 idNumber）。
43 |   3. `zhi2-maintenance-server` 的 `MiniAppController` 加 endpoint，内部 `maintenanceApplyService.listProjectApply(projectId, null)`；**projectId 空/查不到抛异常，须前置判空返回空列表**（复用 :86-110 范式取 idNumber）；用 BeanUtil 映射 VO（保留原始字段名）。
44 |   4. `PublicityOwnerServiceImpl` 注入 Feign，新增 `listProjectApply(projectId)`；Service 接口加签名；Controller 加 `@GetMapping("/listProjectApply")` 返回 `JsonResult<List<VO>>`（业主登录态，无 @RequiresPermissions）。
45 |   5. 用户范围校验：优先复用 maintenance 侧按 idNumber/complexCode 过滤；或 endpoint 用 `maintenanceProjectService.getById(projectId).getComplexCode()` 与当前用户可见 complexCode 比对，无权返回空列表。
46 | - 若判定必须改落点到 zhi2-maintenance：属偏离 approved 计划，须先 plan_review + 用户确认，不可静默改。...

<!-- MEMORY_FIELDS
{
  "event_name": "backend_landing_decided",
  "goal": "Fix backend landing point",
  "summary": "On 2026-12-08, the handoff recorded that the approved external landing point would remain in zhi2-autonomy PublicityOwnerController and PublicityOwnerServiceImpl, backed by an independent Feign client and a new maintenance endpoint; the plan required a shared VO, owner endpoint calls, and user-scope validation, and changing the landing point required plan_review plus renewed user confirmation.",
  "ranges": "71-80",
  "source_extraction_id": "632e910d388f4c1baa9abe6513848abd",
  "version": 1,
  "memory_type": "events"
}
-->
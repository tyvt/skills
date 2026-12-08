# Summary
By 2026-12-08, the handoff recorded that MaintenanceApplyServiceImpl.listProjectApply(projectId,keyWord) threw a service exception for empty or missing projectId, returned List<MaintenanceApply>, and filtered by public end date, passed vote, same community and category, and not linked to a project; MaintenanceApply included maintenanceApplyNo, complexCode, maintenanceName, sortId, sortName, and facilityName; the G-end controller used /listProjectApply and returned PageResult<MaintenanceApply>.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...17 | - hop3 已核实 7 条事实（继承，勿重查）：worktree 快照；`zhi2-autonomy-server/pom.xml:112` 已依赖 `zhi2-maintenance-api`；`PublicityOwnerController.java:31-35` 仅 `/detail`、`PublicityOwnerService.java:18` 仅 detail；`RemoteMaintenanceService.java:14-25` 仅两方法且 fallbackFactory 泛型 smell；`MiniAppController.java:86-110` 可见性范式；`MaintenanceApplyServiceImpl.java:226-259` projectId 空/查不到抛异常；common-framework 无通用 token 透传但 autonomy 可用 `SecurityUtils.getUserId()`。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...23 |   5. `MaintenanceApplyServiceImpl.java:226-260` `listProjectApply(projectId,keyWord)`：:227-230 projectId 空/查不到抛 `ServiceException("维修项目不存在")`；返回 `List<MaintenanceApply>`；已过滤公示结束日/表决通过/同小区同分类/未关联项目。
24 |   6. G 端参照 `MaintenanceApplyController.java:48-54`：`@GetMapping("/listProjectApply")` 返回 `PageResult<MaintenanceApply>`，内部 `maintenanceApplyService.listProjectApply(projectId, keyWord)`。
25 |   7. `MaintenanceApply.java`（401行）字段：`maintenanceApplyNo`(:44)、`complexCode`(:58)、`maintenanceName`(:93)、`sortId`(:192)、`sortName`(:199)、`facilityName`(:206)。maintenance-api 模块 `api/maintenance/` 下目前仅 `RemoteMaintenanceService.java`，无 `domain/` 子包；VO 范例见 `api/account/domain/BuildingAccountSummaryVo....

<!-- MEMORY_FIELDS
{
  "event_name": "application_query_verified",
  "goal": "Verify application query",
  "summary": "By 2026-12-08, the handoff recorded that MaintenanceApplyServiceImpl.listProjectApply(projectId,keyWord) threw a service exception for empty or missing projectId, returned List<MaintenanceApply>, and filtered by public end date, passed vote, same community and category, and not linked to a project; MaintenanceApply included maintenanceApplyNo, complexCode, maintenanceName, sortId, sortName, and facilityName; the G-end controller used /listProjectApply and returned PageResult<MaintenanceApply>.",
  "ranges": "15-18,55-59",
  "source_extraction_id": "632e910d388f4c1baa9abe6513848abd",
  "version": 1,
  "memory_type": "events"
}
-->
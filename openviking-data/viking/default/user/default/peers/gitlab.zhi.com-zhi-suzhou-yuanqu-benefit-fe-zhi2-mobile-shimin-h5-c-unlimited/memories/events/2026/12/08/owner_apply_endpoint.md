# Summary
On 2026-12-08, the `/owner/listProjectApplyByProjectId` endpoint was live with a business response instead of a 404; it uses owner login state without `@RequiresPermissions`, returns an empty list for null `projectId`, a nonexistent project, or missing project community permission, and reuses `listProjectApply` classification, publicity, and voting filters before mapping raw fields for the frontend.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...java:1208:            throw new ServiceException("维修项目不存在");
=== controller endpoint body ===
     * 无需 @RequiresPermissions，走业主登录态；projectId 空、项目不存在或当前用户无该项目所属小区权限时返回空列表，
     * 不抛异常。复用 listProjectApply 完成分类/公示/表决过滤，再映射为前端所需原始字段。
     */
    @ApiOperation("按维修项目查询可选维修申请(公告深链)")
    @GetMapping("/owner/listProjectApplyByProjectId")
    public JsonResult<List<OwnerProjectApplyVo>> listProjectApplyByProjectId(@RequestParam("projectId") Long projectId) {
        if (projectId == null) {
            return JsonResult.success(Collections.emptyList());
        }
        // 前置查询项目：projectId 查不到时 listProjectApply 会抛异常，这里先判空返回空列表
        MaintenanceProjectDto project = maintenanceProjectService.getById(projectId);
        if (project == null || project.getId() == null) {
            return JsonResult.success(Collections.emptyList());
        }
        // 用户范围校验：当前用户可见小区 complexCode 必须包含该项目所属小区
        Long userId = SecurityUtils.getUserId();
        if (userId == null || userId.equals(0L)) {
            return JsonResult.success(Collections.emptyList());

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: The endpoint is now live (business response, not 404). `projectId=156` simply isn't a valid 维修项目. Let me find a real projectId with applies via the database. First, let me discover the dbx tools.

<!-- MEMORY_FIELDS
{
  "event_name": "owner_apply_endpoint",
  "goal": "Confirm endpoint availability",
  "summary": "On 2026-12-08, the `/owner/listProjectApplyByProjectId` endpoint was live with a business response instead of a 404; it uses owner login state without `@RequiresPermissions`, returns an empty list for null `projectId`, a nonexistent project, or missing project community permission, and reuses `listProjectApply` classification, publicity, and voting filters before mapping raw fields for the frontend.",
  "ranges": "10-18",
  "source_extraction_id": "74a55a6b73d24c46817c1faa3097444b",
  "version": 1,
  "memory_type": "events"
}
-->
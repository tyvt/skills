# Summary
On 2026-12-09, a maintenance-module API `listProjectApplyByProjectId(@RequestParam("projectId") Long projectId)` returning `JsonResult<List<OwnerProjectApplyVo>>` was added for the C-end owner deep-link entry that selects a repair application from budget/final-account announcements. It runs on owner login state without @RequiresPermissions; an empty projectId, a nonexistent project, or lack of community permission returns an empty list without throwing exceptions. It reuses listProjectApply for classification/publicity/voting filtering, maps results to the front-end raw fields, and injects `RemoteHouseService`.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\无锡锡山业主决策H5"; cwdSource="workingDirectory"]
=== maintenance: added method signatures/comments ===
+    private RemoteHouseService remoteHouseService;
+     * C端（业主端）按维修项目查询可选维修申请（预算/决算公告深链选申请入口）。
+     * <p>
+     * 无需 @RequiresPermissions，走业主登录态；projectId 空、项目不存在或当前用户无该项目所属小区权限时返回空列表，
+     * 不抛异常。复用 listProjectApply 完成分类/公示/表决过滤，再映射为前端所需原始字段。
+     */
+    @ApiOperation("按维修项目查询可选维修申请(公告深链)")
+    public JsonResult<List<OwnerProjectApplyVo>> listProjectApplyByProjectId(@RequestParam("projectId") Long projectId) {...

<!-- MEMORY_FIELDS
{
  "event_name": "project_apply_api",
  "goal": "Add deep-link apply API",
  "summary": "On 2026-12-09, a maintenance-module API `listProjectApplyByProjectId(@RequestParam(\"projectId\") Long projectId)` returning `JsonResult<List<OwnerProjectApplyVo>>` was added for the C-end owner deep-link entry that selects a repair application from budget/final-account announcements. It runs on owner login state without @RequiresPermissions; an empty projectId, a nonexistent project, or lack of community permission returns an empty list without throwing exceptions. It reuses listProjectApply for classification/publicity/voting filtering, maps results to the front-end raw fields, and injects `RemoteHouseService`.",
  "ranges": "0-3",
  "source_extraction_id": "cccc667dd82a4027b3ac1b39a1b98944",
  "version": 1,
  "memory_type": "events"
}
-->
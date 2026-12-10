# Pendência da API de solicitações no backend（记录）
Em 2026-12-08, a API do lado C para consultar solicitações por projeto e usuário ainda não estava implementada; os dados deveriam ficar em `zhi2-maintenance` e o endpoint externo em `zhi2-autonomy`.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...getList 映射 `msgId`/`readFlag`、`date` 用 dayjs。
18 |
19 | ## 未完成
20 | 1. **后端新接口**（核心剩余）：C 端「按项目+用户查可选维修申请」，返回申请编号/名称/对象类别/名称。数据落点在 zhi2-maintenance（见「数据落点关键」）。
21 | 2. **后端编译验证**：zhi2-autonomy（msgUrl + 新接口 Feign 侧）、zhi2-maintenance（新 endpoint）、zhi2-property（已读改动）。缺依赖记「未执行+原因」。
22 | 3. **前端 build**：`node_modules` 为空（0 条，`@dcloudio`/`.bin/uni` 均缺失），`npm run build` 报 `'uni' is not recognized`。需先 `npm install`（长

[...]

e/miniapp/`，已有 `SecurityUtils`+`remoteCtUserService` 取 idNumber 的业主可见性范式，见 `:86-110`）加 endpoint，内部 `maintenanceApplyService.listProjectApply(projectId, null)`（`MaintenanceApplyServiceImpl.java:226-259`，已做公示/表决过滤、只取未关联项目的申请），映射为 VO；projectId 空/查不到返回空列表不报错。
39 |   4. `PublicityOwnerServiceImpl` 注入 Feign，新增 `listProjectApply(projectId)` 调 Feign；`PublicityOwnerService` 加签名；`PublicityOwnerController` 加 `@GetMapping("/listProjectApply")` 返回 `JsonResult<List<VO>>`（业主登录态，无 @RequiresPermissions）。
40 |   5. 用户范围校验：优先复用 maintenance 侧按 idNumber/complexCode 过滤；若 plan 要求「projectId 校验当前用户所属小区/项目 dept 范围」，在 maintenance endpoint 用 `projectService.getById(projectId).getComplexCode()` 与当前用户可见 complexCode 比对，无权返回空列表。
41 | - **若 Hop=3 判定必须改落点到 zhi2-maintenance**：属偏离 approved 计划，须先 plan_review + 用户确认，不可静默改。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...[Notice: revision=905690d40f70509f30ac7cc49df6f1de0c01c68bae5ba4eb1a15c8bbd3f83ab0; bytes=10348.]
22 | 3. **前端 build**：`node_modules` 为空（0 条，`@dcloudio`/`.bin/uni` 均缺失），`npm run build` 报 `'uni' is not recognized`。需先 `npm install`（长任务，后台+watchdog），再 build。**4 个前端文件已改但未验证编译。**
23 | 4. **前端验证门**：agent-browser 实机 → 截图证据 → 用户确认 → 提交推送 + 禅道 1497 回写附图 → 清理过程产物。
24 |
25 | ## 关键决策与约束
26 | - chain_id=zt1497预算决算深链, hop=3。完成判定=预算/决算公告点击→选申请→跳详情对应 tab + 公告已读 UI 生效 + build 通过 + 用户确认后提交回写。
27 | - 链路终止只以第 4 节「未完成」清空为准，与跳数无关；不设 maxHops、不标最后一跳。未完成非空且再次触顶 → 继续 hop+1 交接；清空 → 回报终止、不排程。
28 | - 计划已 approved/human_confirmed=true，用户已确认三项，**禁止再问**。禅道任务确认通过即默认提交推送+回写，禁止二次问。
29 | - 前端验证门 P0：实机截图+内嵌+用户确认前禁止提交/推送/回写；回写 comment 必须附图。
30 | - G 端前端零改动；概算深链逐字不变；...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...为**不偏离落点、免重新 plan_review+用户确认**：保留该对外端点，内部用 **Feign** 取数。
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
  "event_name": "Pendência da API de solicitações no backend",
  "goal": "Registrar pendência",
  "summary": "Em 2026-12-08, a API do lado C para consultar solicitações por projeto e usuário ainda não estava implementada; os dados deveriam ficar em `zhi2-maintenance` e o endpoint externo em `zhi2-autonomy`.",
  "ranges": "19-27,49-54,56-69",
  "source_extraction_id": "d5cc84b3ecd746ebbcbc1abc80a7e721",
  "version": 1,
  "memory_type": "events"
}
-->

# 访问日志追踪
访问日志追踪记录文章阅读的 PV/UV，并为 C 端 H5、小程序（MP）、SFB 和 G 端后台项目提供计数查询。

## 后端与接口
- 2026-12-09 之前，C 端 `src/api/visitLog.js:4` 调用 `POST /api/v2.0/article/visitLog/record?bizType&bizId`，`:11` 调用 `GET .../count`；`src/utils/syncVisitStat.js:5` 仅在 `publishState === '1'` 时上报，并使用 `catch(() => {})` 避免阻塞页面。
- 2026-12-09，C 端 `src/api/visitLog.js` 改为 `api.post('/article/visitLog/record', { bizType, bizId }, { ...silentReq })`，将 bizType/bizId 从查询参数移入 JSON 请求体，同时保留静默错误处理。
- 2026-12-09，G 端 `src/api/article/visitLog.js` 同样将 `recordVisit` 改为在请求体中提交 `{ bizType, bizId }`。
- 2026-12-09，后端新增 `service-expand-server/src/main/java/com/zhishu/article/visitLog/domain/VisitLogRecordDto.java`，并将 `VisitLogController.record` 改为 `@RequestBody @Validated VisitLogRecordDto dto`，传入 `dto.getBizType()`/`dto.getBizId()`。
- `/count` 仍为 `GET` 端点，使用 `@RequestParam("bizType") Integer bizType` 和 `@RequestParam("bizId") Long bizId`。

## 调用点与覆盖
- 调用点为 `detail.vue:36` 新闻、`PolicyDetail.vue:54` 政策、`QuestionDetail.vue:34` 问答和 `ClassDetail.vue:52` 视频；`visitBizType.js:11-38` 映射为 news=1、政策法规=2、指南=3、在线课程/视频=4、典型案例=5、FAQ=6。
- 2026-12-02 的覆盖情况：H5/MP 已有 visitLog，SFB/苏服务办缺失并完成了迁移，之后三者都具备 PV/UV 和 `getVisitCount`。
- 新闻 H5/SFB 位于 `src/pages/news/detail.vue`（`pages/news`，而非 `pages_main`），新闻小程序位于 `pages_main/news/detail.vue`，其余位于 `pages_my/onlineService/*` 下。
- 未提交的 `main-v2.1` 本地改动仅涉及访问日志、不含计数查询，已存入 stash `wip-main`；已提交的远端包含 `createVisitStatState` 和 `getVisitCount`；对比使用 `git show branch:path`，而非脏工作区；提交/推送结果见事件记忆。

## 验证与注意事项
- 2026-12-09，后端基线编译了 1294 个源文件，改动后的验证构建编译了 1295 个源文件，因新增 DTO 而多出一个。
- 2026-12-09，git diff 显示 `src/pages/news/components/ListDetail.vue` 和 `src/pages_my/onlineService/QuestionDetail.vue` 出现了意外的 C 端改动，删除了访问统计的展示与 CSS；助手标记这些改动，要求在提交前调查。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "category": "feature",
  "name": "visit_log_tracking",
  "source_extraction_id": "06f1f9392ce54dce99628f61462b27ff",
  "version": 1,
  "memory_type": "entities"
}
-->
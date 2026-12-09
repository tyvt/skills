# visit-log tracking
Visit-log tracking records article reading PV/UV and exposes count queries for C-end H5, MP, SFB, and G-end admin projects.

## Backend And Api
- Before 2026-12-09, C `src/api/visitLog.js:4` called `POST /api/v2.0/article/visitLog/record?bizType&bizId` and `:11` called `GET .../count`; `src/utils/syncVisitStat.js:5` reported only when `publishState === '1'` and used `catch(() => {})` to avoid blocking pages.
- On 2026-12-09, C `src/api/visitLog.js` changed to `api.post('/article/visitLog/record', { bizType, bizId }, { ...silentReq })`, moving bizType/bizId from query parameters into the JSON body while keeping silent error handling.
- On 2026-12-09, G `src/api/article/visitLog.js` likewise changed `recordVisit` to post `{ bizType, bizId }` in the request body.
- On 2026-12-09, backend added `service-expand-server/src/main/java/com/zhishu/article/visitLog/domain/VisitLogRecordDto.java` and changed `VisitLogController.record` to `@RequestBody @Validated VisitLogRecordDto dto`, passing `dto.getBizType()`/`dto.getBizId()`.
- `/count` remained a `GET` endpoint with `@RequestParam("bizType") Integer bizType` and `@RequestParam("bizId") Long bizId`.

## Call Sites And Coverage
- Call sites were `detail.vue:36` news, `PolicyDetail.vue:54` policy, `QuestionDetail.vue:34` question, and `ClassDetail.vue:52` video; `visitBizType.js:11-38` mapped news=1, policy regulations=2, guides=3, online course/video=4, typical case=5, FAQ=6.
- Coverage on 2026-12-02: H5/MP already had visitLog, SFB/Su Service Office was absent and migrated, and all three then had PV/UV and `getVisitCount`.
- News H5/SFB was at `src/pages/news/detail.vue` (`pages/news`, not `pages_main`), news MP at `pages_main/news/detail.vue`, and the rest under `pages_my/onlineService/*`.
- Uncommitted `main-v2.1` local changes were visit-log-only without count query and were saved in stash `wip-main`; committed remote had `createVisitStatState` plus `getVisitCount`; comparisons used `git show branch:path`, not the dirty worktree; commit/push results were in event memories.

## Verification And Cautions
- On 2026-12-09, the backend baseline compiled 1294 source files and the post-change verification build compiled 1295 source files, one more because of the new DTO.
- On 2026-12-09, a git diff showed unexpected C changes in `src/pages/news/components/ListDetail.vue` and `src/pages_my/onlineService/QuestionDetail.vue` that removed the visit-stat display and CSS; the assistant flagged them for investigation before commit.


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
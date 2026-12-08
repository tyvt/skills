# Summary
On 2026-12-07 the exact target matching the bug URL was traced to `src/stores/flood.ts:533-534` in `fetchTemplate`: `subjectParam = kind === 'pre' && subject ? subject : 'property'` forced `subject=property` for mid/post requests to `/v2.0/safety/flood/inspection/template?eventId=${ev}&inspectionStage=${stage}&subject=${subjectParam}`. `STAGE` maps pre/mid/post to 2/3/4 with `KIND_BY_STAGE` as its reverse, and `fetchStageEventOptions(kind, complexId?)` calls `/v2.0/safety/flood/event/options?inspectionStage=...[&complexId=...]`. The intended fix was to omit `subject` for mid/post.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: I found the exact target: `src/stores/flood.ts:533-534` in `fetchTemplate` hardcodes `subject=property` for all non-pre (汛中/汛后) kinds — matching the bug URL exactly. Let me check the deploy panel for reproduction access and check recent git context.
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: ...No stable continuation is available for an incomplete traversal.
D:\repository\苏住房防汛C端\src\pages\inspection\index.vue:17 | import { resolveMySubjects, normalizeSubject, DEFAULT_SUBJECT, type FloodSubjectCode } from '../../utils/floodSubject'
D:\repository\苏住房防汛C端\src\pages\inspection\index.vue:23 | const subject = ref<FloodSubjectCode>(DEFAULT_SUBJECT)
D:\repository\苏住房防汛C端\src\pages\inspection\index.vue:203 |   await loadTemplate(reqId)
D:\repository\苏住房防汛C端\src\pages\inspection\index.vue:211 | async function loadTemplate(reqId: number) {
D:\repository\苏住房防汛C端\src\pages\inspection\index.vue:215 |     const tpl = await store.fetchTemplate(kind.value, stageSelection.value?.eventId || undefined, subject.value)
D:\repository\苏住房防汛C端\src\pages\inspection\index.vue:277 |     subject.value = DEFAULT_SUBJECT
D:\repository\苏住房防汛C端\src\pages\inspection\index.vue:289 |       subject.value = DEFAULT_SUBJECT
D:\repository\苏住房防汛C端\src\pages\inspection\index.vue:301 |       subject.value = availableSubjects.value[0] ?? DEFAULT_SUBJECT
D:\repository\苏住房防汛C端\src\pages\inspection\index.vue:308 |   await loadTemplate(reqId)
D:\repository\苏住房防汛C端\src\stores\flood.ts:525 |     async function fetchTemplate(kind: InspectionType, eventId?: string, subject?: string): Promise<FloodTemplate> {
D:\repository\苏住房防汛C端\src\stores\flood.ts:565 |       login, logout, fetchEvents, fetchTemplate, searchComplex, fetchStageEventOptions, getRecordAsync,
D:\repository\苏住房防汛C端\src\utils\floodSubject.ts:30 | export const DEFAULT_SUBJECT: FloodSubjectCode = 'property'
D:\repository\苏住房防汛C端\src\utils\floodSubject.ts:106 |   return options.fallback ? [DEFAULT_SUBJECT] : []
[Notice: 13 items displayed; complete=false; TruncatedBy: none; nextOffset=13; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: I've confirmed the root cause. The bug URL maps exactly to `src/stores/flood.ts:533-534` in `fetchTemplate`: for non-pre (汛中/汛后) kinds, `subjectParam` is forced to `'property'` and appended to the template URL. The fix is to omit `subject` for mid/post.

Pre-plan reproduction is blocked (both local servers return 000, no registered login accounts, and the bug needs a specific B-end 社区 role + warning event), so I'll note the failure exit and proceed. Let me check the plan template and directory.

<!-- MEMORY_FIELDS
{
  "event_name": "template_subject_hardcoding",
  "goal": "Locate template subject bug",
  "summary": "On 2026-12-07 the exact target matching the bug URL was traced to `src/stores/flood.ts:533-534` in `fetchTemplate`: `subjectParam = kind === 'pre' && subject ? subject : 'property'` forced `subject=property` for mid/post requests to `/v2.0/safety/flood/inspection/template?eventId=${ev}&inspectionStage=${stage}&subject=${subjectParam}`. `STAGE` maps pre/mid/post to 2/3/4 with `KIND_BY_STAGE` as its reverse, and `fetchStageEventOptions(kind, complexId?)` calls `/v2.0/safety/flood/event/options?inspectionStage=...[&complexId=...]`. The intended fix was to omit `subject` for mid/post.",
  "ranges": "34,87-100",
  "source_extraction_id": "2f0a37c2c8ff42ffaa4987d0420e48a3",
  "version": 1,
  "memory_type": "events"
}
-->
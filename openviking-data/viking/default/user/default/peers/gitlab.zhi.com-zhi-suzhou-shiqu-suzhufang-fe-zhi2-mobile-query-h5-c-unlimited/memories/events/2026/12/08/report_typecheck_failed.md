# Summary
On 2026-12-08, the typecheck watchdog started and failed with exit code 2; reported errors included missing @ aliases/declarations, form.vue Event.detail errors at lines 191, 195, and 199, store persist typing, authInfo indexing, lodash declarations, request typing issues, responseDecrypt casting, and duplicate applyWatermark implementations.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
started background job bash-f60b6703a50d4a36 ("Run typecheck with watchdog")
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [watchdog] typecheck-7372 started at 2026-12-08T17:37:37.7400733+08:00 (pid=20740, log=D:\repository\苏住房防汛C端\.task-state\typecheck-7372.log)
src/api/monthlyReport.ts(1,25): error TS2307: Cannot find module '@/utils/index' or its corresponding type declarations.
src/pages/monthly-report/detail.vue(4,40): error TS2307: Cannot find module '@/api/monthlyReport' or its corresponding type declarations.
src/pages/monthly-report/form.vue(4,80): error TS2307: Cannot find module '@/api/monthlyReport' or its corresponding type declarations.
src/pages/monthly-report/form.vue(191,151): error TS2339: Property 'detail' does not exist on type 'Event'.
src/pages/monthly-report/form.vue(195,155): error TS2339: Property 'detail' does not exist on type 'Event'.
src/pages/monthly-report/form.vue(199,192): error TS2339: Property 'detail' does not exist on type 'Event'.
src/pages/monthly-report/index.vue(4,35): error TS2307: Cannot find module '@/api/monthlyReport' or its corresponding type declarations.
src/pages/monthly-report/index.vue(5,25): error TS2307: Cannot find module '@/utils/request' or its corresponding type declarations.
src/pages/monthly-report/index.vue(6,66): error TS2307: Cannot find module '@/utils/responseDecrypt' or its corresponding type declarations.
src/pages/monthly-report/stats.vue(4,67): error TS2307: Cannot find module '@/api/monthlyReport' or its corresponding type declarations.
src/store/user.ts(40,5): error TS2353: Object literal may only specify known properties, and 'persist' does not exist in type 'DefineSetupStoreOptions<"user", Pick<{ token: Ref<any>; setToken: (newToken: string) => void; userInfo: Ref<{ phone?: string | undefined; certificationState?: number | undefined; qrCode?: string | undefined; userName?: string | undefined; idNum?: string | undefined; idNumber?: string | undefined; }>; setUserInfo: (n...'.
src/utils/authInfo.ts(31,23): error TS7053: Element implicitly has an 'any' type because expression of type '"roles" | "roleKeys"' can't be used to index type '{ user?: unknown; data?: unknown; }'.
  Property 'roles' does not exist on type '{ user?: unknown; data?: unknown; }'.
src/utils/authInfo.ts(31,42): error TS7053: Element implicitly has an 'any' type because expression of type '"roles" | "roleKeys"' can't be used to index type '{ user?: unknown; data?: unknown; }'.
  Property 'roles' does not exist on type '{ user?: unknown; data?: unknown; }'.
src/utils/index.ts(1,22): error TS7016: Could not find a declaration file for module 'lodash.debounce'. 'D:/repository/苏住房防汛C端/node_modules/.bun/lodash.debounce@4.0.8/node_modules/lodash.debounce/index.js' implicitly has an 'any' type.
  Try `npm i --save-dev @types/lodash.debounce` if it exists or add a new declaration (.d.ts) file containing `declare module 'lodash.debounce';`
src/utils/index.ts(2,22): error

[...]

ntaining `declare module 'lodash.throttle';`
src/utils/index.ts(4,21): error TS2307: Cannot find module '@/env/index' or its corresponding type declarations.
src/utils/index.ts(5,30): error TS2307: Cannot find module '@/store/user' or its corresponding type declarations.
src/utils/index.ts(12,34): error TS7006: Parameter 'url' implicitly has an 'any' type.
src/utils/index.ts(34,22): error TS7006: Parameter 'url' implicitly has an 'any' type.
src/utils/index.ts(57,6): error TS2367: This comparison appears to be unintentional because the types '"GET" | "POST" | "PUT" | "DELETE" | "OPTIONS" | "HEAD" | "TRACE" | "CONNECT" | undefined' and '"file"' have no overlap.
src/utils/index.ts(61,21): error TS2339: Property 'files' does not exist on type 'RequestOptions'.
src/utils/index.ts(62,24): error TS2339: Property 'formData' does not exist on type 'RequestOptions'.
src/utils/index.ts(63,20): error TS2339: Property 'name' does not exist on type 'RequestOptions'.
src/utils/index.ts(64,24): error TS2339: Property 'filePath' does not exist on type 'RequestOptions'.
src/utils/index.ts(73,14): error TS2551: Property 'headers' does not exist on type 'RequestOptions'. Did you mean 'header'?
src/utils/index.ts(74,46): error TS2551: Property 'headers' does not exist on type 'RequestOptions'. Did you mean 'header'?
src/utils/index.ts(115,29): error TS7006: Parameter 'file' implicitly has an 'any' type.
src/utils/index.ts(123,20): error TS2304: Cannot find name 'BASE_URL'.
src/utils/index.ts(139,16): error TS2339: Property 'android' does not exist on type 'Window & typeof globalThis'.
src/utils/index.ts(141,7): error TS2304: Cannot find name 'openPDF'.
src/utils/index.ts(187,30): error TS7006: Parameter 'val' implicitly has an 'any' type.
src/utils/index.ts(187,35): error TS7006: Parameter 'options' implicitly has an 'any' type.
src/utils/index.ts(189,15): error TS7006: Parameter 'e' implicitly has an 'any' type.
src/utils/index.ts(190,11): error TS7006: Parameter 'item' implicitly has an 'any' type.
src/utils/responseDecrypt.ts(29,25): error TS2352: Conversion of type 'JSEncryptRSAKey' to type '{ d?: unknown; }' may be a mistake because neither type sufficiently overlaps with the other. If this was intentional, convert the expression to 'unknown' first.
  Property 'd' is protected in type 'JSEncryptRSAKey' but public in type '{ d?: unknown; }'.
src/utils/watermark.ts(15,23): error TS2323: Cannot redeclare exported variable 'applyWatermark'.
src/utils/watermark.ts(15,23): error TS2393: Duplicate function implementation.
src/utils/watermark.ts(61,17): error TS2323: Cannot redeclare exported variable 'applyWatermark'.
src/utils/watermark.ts(61,17): error TS2393: Duplicate function implementation.
[watchdog 17:37:43] typecheck-7372 failed exitCode=2 elapsed=6s
[status: completed, exit code: 2]

(Omitted 318 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-6CAIQG\session-cb00130f8875\ac519e26a7da-job_output.txt. Use read with offset/limit, or grep this path to search within it.)

<!-- MEMORY_FIELDS
{
  "event_name": "report_typecheck_failed",
  "goal": "Record typecheck failure",
  "summary": "On 2026-12-08, the typecheck watchdog started and failed with exit code 2; reported errors included missing @ aliases/declarations, form.vue Event.detail errors at lines 191, 195, and 199, store persist typing, authInfo indexing, lodash declarations, request typing issues, responseDecrypt casting, and duplicate applyWatermark implementations.",
  "ranges": "53,97-140",
  "source_extraction_id": "427a3e60bdb446b4941fb921f6924f49",
  "version": 1,
  "memory_type": "events"
}
-->
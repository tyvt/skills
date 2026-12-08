# Summary
On 2026-12-08 two eslint no-extra-parens errors in `src/api/index.js` (line 98 existing formatDateKey expression and line 168 newly added requestParams outer parentheses) were fixed with eslint --fix; the autofix removed only the unnecessary parentheses, behavior stayed unchanged, and re-running eslint on the five changed files returned 0 errors.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...js
   98:34  error  Unnecessary parentheses around expression  no-extra-parens
  168:7   error  Unnecessary parentheses around expression  no-extra-parens

✖ 2 problems (2 errors, 0 warnings)
  2 errors and 0 warnings potentially fixable with the `--fix` option.

[EXIT_CODE; effects: unknown; retry: after-input-change] Inspect the exit code and output, then correct the command or its inputs before retrying. Prior side effects may remain.
[exit code: 1]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Both are `no-extra-parens`, auto-fixable. I'll use eslint `--fix` (canonical fix for exactly these 2), then verify the diff and re-run lint.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
---FIX_EXIT=0---
diff --git a/src/api/index.js b/src/api/index.js
index 5517618..75fd003 100644
--- a/src/api/index.js
+++ b/src/api/index.js
@@ -57,7 +57,8 @@ const interceptorsRequest = (url, data, config, method) => {
         params = parseQueryString(data)
       }
     }
-    if (getType(data) == 'object') {
+    // 数组 body 经 uni 序列化后是 {"0":...}，网关按数字键验签，故数组也须纳入加签参数
+    if (getType(data) == 'object' || getType(data) == 'array') {
       for (const key in data) {
         if (Object.prototype.hasOwnProperty.call(data, key)) {
           const element = data[key]
@@ -94,7 +95,7 @@ const interceptorsRequest = (url, data, config, method) => {
 // 文件 part 不参与，故这里按剔除空值后的 formData 加签，与 parseMultipartParams 的取值口径保持一致。
 const interceptorsFileRequest = (url, data, config) => {
   // 后端需要的时间格式为yyyymmdd需转换
-  formatDateKey(config.params || (data && data.formData))
+  formatDateKey(config.params || data && data.formData)

   if (userStore.token) {
     config.headers = config.headers || {}
@@ -161,9 +162,12 @@ const interceptorsResponse = (response, config) => {
 const httpRequest = (url, data, config = {}, method) => {
   const _c = interceptorsRequest(url, data, config, method)
   const requestUrl = BASE + url
-  const requestParams = data && Object.keys(data)
-    .filter((key) => data[key] !== null && data[key] !== undefined && data[key] !== '')
-    .reduce((acc, key) => ({ ...acc, [key]: data[key] }), {}) || _c.params
+  // 数组 body 必须原样发送；网关按数字键验签，后端按 List 反序列化
+  const requestParams = Array.isArray(data)
+    ? data.filter((item) => item !== null && item !== undefined && item !== '')
+    : data && Object.keys(data)
+      .filter((key) => data[key] !== null && data[key] !== undefined && data[key] !== '')
+      .reduce((acc, key) => ({ ...acc, [key]: data[key] }), {}) || _c.params

   logApi('Request', {
     url: requestUrl,

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Both parens removed, behavior unchanged. Now re-run eslint on all 5 changed files to confirm 0 errors.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
---LINT_EXIT=0---

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "eslint_errors_fixed",
  "goal": "fix eslint errors",
  "summary": "On 2026-12-08 two eslint no-extra-parens errors in `src/api/index.js` (line 98 existing formatDateKey expression and line 168 newly added requestParams outer parentheses) were fixed with eslint --fix; the autofix removed only the unnecessary parentheses, behavior stayed unchanged, and re-running eslint on the five changed files returned 0 errors.",
  "ranges": "95-116",
  "source_extraction_id": "11d6a9c76c504a94b0e57460669b2e93",
  "version": 1,
  "memory_type": "events"
}
-->
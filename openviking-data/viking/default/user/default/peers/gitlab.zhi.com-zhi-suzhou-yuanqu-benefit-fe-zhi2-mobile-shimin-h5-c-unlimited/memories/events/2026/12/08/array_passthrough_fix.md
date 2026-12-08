# Summary
On 2026-12-08, frontend src/api/index.js:165-170 was changed so Array.isArray(data) passes the filtered array directly instead of reducing it into an object such as {0:msgId}, which caused backend @RequestBody List<Long> error 1104; node --check passed, but the fix remained unverified because local /page returned 500 before reaching /read.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...node --check 通过。
14 | 2. **数组 body 原样透传修复**：`src/api/index.js:165-170` 原 `Object.keys(data).reduce(...)` 把数组变成 `{"0":...}`，后端 `@RequestBody List<Long>` 报 1104；现 `Array.isArray(data)` 时 filter 后直接传数组。node --check 通过。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...直接本地 /read 在修复前为 1104，修复后未测。
46 | - 已读未读 UI：**失败/未验证** —— 页面显示「服务器异常」，`.unread-dot=0` 因列表未加载（截图 `zt1497-final-before-20261208-160220.png` 等 4 张均无效，勿作证据）。...

<!-- MEMORY_FIELDS
{
  "event_name": "array_passthrough_fix",
  "goal": "record passthrough fix",
  "summary": "On 2026-12-08, frontend src/api/index.js:165-170 was changed so Array.isArray(data) passes the filtered array directly instead of reducing it into an object such as {0:msgId}, which caused backend @RequestBody List<Long> error 1104; node --check passed, but the fix remained unverified because local /page returned 500 before reaching /read.",
  "ranges": "7-8,31",
  "source_extraction_id": "e5615bf70e654ae184accc5aa0c3b504",
  "version": 1,
  "memory_type": "events"
}
-->
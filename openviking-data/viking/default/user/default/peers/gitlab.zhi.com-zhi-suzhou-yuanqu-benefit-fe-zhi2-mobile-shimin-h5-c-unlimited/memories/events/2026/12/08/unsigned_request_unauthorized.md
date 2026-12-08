# Summary
On 2026-12-08, two bare unsigned curl attempts to the selectMaintenanceApplyPage endpoint returned HTTP 401 (attempt1: 401 time=0.216835; attempt2: 401 time=0.207534), showing the server was reachable but required a signature. The assistant concluded that signed replay timed out, the endpoint was stably hanging, fetchApplyList stayed pending, and the DOM showed only a title with no application list or error prompt.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
attempt1: 401 time=0.216835
attempt2: 401 time=0.207534

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 裸 curl 401（无签名），带签名重放 timeout/socket hang up——`selectMaintenanceApplyPage` 端点**稳定挂起**。结合 DOM 只有标题（无列表无错误提示），判定：`fetchApplyList()` 的 Promise 一直 pending。

已取得据实判定的关键证据，现出验证图（展示用户质疑的核心数据：selectHousePage 的1房屋10申请）。先导航回 fund home 并截图。

<!-- MEMORY_FIELDS
{
  "event_name": "unsigned_request_unauthorized",
  "goal": "Check unsigned access",
  "summary": "On 2026-12-08, two bare unsigned curl attempts to the selectMaintenanceApplyPage endpoint returned HTTP 401 (attempt1: 401 time=0.216835; attempt2: 401 time=0.207534), showing the server was reachable but required a signature. The assistant concluded that signed replay timed out, the endpoint was stably hanging, fetchApplyList stayed pending, and the DOM showed only a title with no application list or error prompt.",
  "ranges": "2-3",
  "source_extraction_id": "527cd5829d4c43fe959b08ff6987993c",
  "version": 1,
  "memory_type": "events"
}
-->
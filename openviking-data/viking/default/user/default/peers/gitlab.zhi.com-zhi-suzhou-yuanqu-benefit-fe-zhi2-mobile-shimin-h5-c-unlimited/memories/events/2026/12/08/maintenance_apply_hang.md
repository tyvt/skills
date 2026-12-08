# Summary
On 2026-12-08, the selectMaintenanceApplyPage request for the repair application list used houseId=2911802, pageNum=1, and pageSize=100, carried sign/nonce/timestamp/Authorization headers, and produced no status, proxy, or response; the page DOM only showed the maintenance application title and in-page application data was [].
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
STATUS 0 URL houseId=2911802&pageNum=1&pageSize=100
BODY

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: HAR 对 XHR body 抓不到。用 eval 直接从页面渲染的 DOM 读取申请列表（真实 UI 结果，最可信）。
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
"维修申请"

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
{"id":"33364.1939","method":"GET","proxy":""}
---DOM---
"维修申请"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 请求 `33364.1939` 无 status、无 proxy —— 说明请求发出后没有正常完成（可能签名失败或挂起）。这就是文档坑里的裸 fetch 问题？但这里走的是 api 实例。检查该请求详情的请求头字段（只看是否有 sign/nonce，不回显 token 值）与错误。
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
keys: headers,lifecycle,method,requestId,resourceType,timestamp,url
status: undefined failed: undefined error:
header_keys: Authorization,Referer,User-Agent,nonce,sec-ch-ua,sec-ch-ua-mobile,sec-ch-ua-platform,sign,timestamp

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
✓ HAR saved to C:\Users\Administrator\.agent-browser\tmp\har\har-1796722533174.har (21 requests)
---DOM---
"维修申请"

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
{"id":"33364.1965","proxy":""}

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 仍无 status/proxy——请求发出但网关未返回。检查 URL 完整路径，确认是否指向了未下线的陈旧实例。
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
URL http://localhost:8201/api/v2.0/maintenance/fundusage/owner/selectMaintenanceApplyPage?houseId=2911802&pageNum=1&pageSize=100
has_sign true has_nonce true has_ts true has_auth true
--- 直接curl测试网关 ---
401

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
lifecycle: {"effectiveLaunch":{"browserLaunched":true,"engine":"chrome","launchHash":17559524970822620000},"launched":false,"relaunchedBrowser":false,"restartedBackground":false,"restoreStatus":"not_configured","reused":true,"saveStatus":"not_attempted"}
resourceType: XHR

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 页面 UI 已触发带完整签名的 `selectMaintenanceApplyPage` 请求，但 CDP 未捕获响应体、DOM 也无数据。直接从 Vue 组件实例读取页面已加载的申请数据，判断这 10 个申请能否取到。
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
"[]"

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
===DOM===
"维修申请"
===REQ===
{"id":"33364.1965","proxy":""}
{"id":"33364.1992","proxy":""}

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 请求持续无响应（status 空、无 proxy）——`selectMaintenanceApplyPage` 在网关层挂起/无返回。这是关键新发现：即便 selectHousePage 有 10 个申请计数，申请列表页也拉不出这 10 条。

用 curl 带真实签名走一遍这个接口，确认是后端问题而非抓包问题。先看签名参数怎么生成——文档禁止重跑签名算法复现，但可以从页面已发出的请求直接重放。用 agent-browser 无法重放，改用数据库直查这 10 个申请，判断是否"数据存在但接口挂起"。先查 maintenance 服务日志定位挂起原因。

<!-- MEMORY_FIELDS
{
  "event_name": "maintenance_apply_hang",
  "goal": "Diagnose blank application list",
  "summary": "On 2026-12-08, the selectMaintenanceApplyPage request for the repair application list used houseId=2911802, pageNum=1, and pageSize=100, carried sign/nonce/timestamp/Authorization headers, and produced no status, proxy, or response; the page DOM only showed the maintenance application title and in-page application data was [].",
  "ranges": "4-6,8-11,13,15-18,20-22,28-29",
  "source_extraction_id": "185d785a32064d04970635398ccc4716",
  "version": 1,
  "memory_type": "events"
}
-->
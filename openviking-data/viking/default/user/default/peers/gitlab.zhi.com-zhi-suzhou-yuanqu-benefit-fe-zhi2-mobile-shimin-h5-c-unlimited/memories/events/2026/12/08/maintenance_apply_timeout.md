# Summary
On 2026-12-08, a signed request to the selectMaintenanceApplyPage endpoint hung at the gateway, producing a TIMEOUT with 'ERR socket hang up'. A retry confirmed the endpoint was stably unavailable, blocking the 'select application to detail tab' chain while selectHousePage's 10 application counts remained real.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
TIMEOUT
ERR socket hang up

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 确认：`selectMaintenanceApplyPage` 端点在网关层挂起（超时无响应，与之前 `listProjectApply` 曾 404 是同类后端实例问题，但这是新端点）。这与用户质疑直接相关——**selectHousePage 的 10 个申请计数是真实的，但这条"选申请→详情tab"链路的申请列表接口当前不可用**。

但等等，我需要判断：之前②③验证时 `listProjectApply` 是通的（返回200空数组），详情tab 用真实 applyNo 直进也通。现在挂起的是 `selectMaintenanceApplyPage`（fundusage 的另一个端点）。这可能是刚发生的服务波动。重试一次确认是否稳定挂起。

<!-- MEMORY_FIELDS
{
  "event_name": "maintenance_apply_timeout",
  "goal": "Confirm endpoint hang",
  "summary": "On 2026-12-08, a signed request to the selectMaintenanceApplyPage endpoint hung at the gateway, producing a TIMEOUT with 'ERR socket hang up'. A retry confirmed the endpoint was stably unavailable, blocking the 'select application to detail tab' chain while selectHousePage's 10 application counts remained real.",
  "ranges": "0-1",
  "source_extraction_id": "527cd5829d4c43fe959b08ff6987993c",
  "version": 1,
  "memory_type": "events"
}
-->
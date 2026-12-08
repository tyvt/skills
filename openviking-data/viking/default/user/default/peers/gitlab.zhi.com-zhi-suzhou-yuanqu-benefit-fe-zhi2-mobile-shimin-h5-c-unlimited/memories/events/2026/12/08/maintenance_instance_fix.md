# Summary
On 2026-12-08, the listProjectApply system exception was diagnosed as dual zhi2-maintenance instances, not the autonomy dual-instance cause assumed in the handover document: the request actually returned HTTP 400 with code 500 系统异常 (not 401), because stale 172.10.12.20:9605 lacked the listProjectApplyByProjectId endpoint (Feign 404) while local 192.168.1.129:9605 had it, so Feign failed about 50% of requests. The user deregistered 172.10.12.20, leaving only the local healthy instance in Nacos; four consecutive reloads then returned stable HTTP 200 and the budget/final-account pages stopped showing network errors.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Yes. It is the empty state of the 维修申请 (Repair Application) list page, with no network error shown.

Visible text:
- 维修申请
- 请选择维修申请查看预算信息
- 暂无维修申请记录

There is also a back arrow icon (`<`) at the far left of the header bar; it has no text label.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Yes. It's the 维修申请 list page, shows 决算信息 text, and has no network error — just an empty state.

Visible text:
1. 维修申请
2. 请选择维修申请查看决算信息
3. 暂无维修申请记录
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: **②③ 补验结论（根因与文档冲突，以实机证据为准）**：

- **文档假设**：`listProjectApply` 401 是 autonomy 双实例负载到老实例 `172.10.12.20:9606`。
- **实测真相**：请求实际是 **HTTP 400 / `{"code":500,"msg":"系统异常"}`**（非 401）。抓 autonomy 日志定位到真正根因是 **maintenance 双实例**：`172.10.12.20:9605`（陈旧、缺少 `listProjectApplyByProjectId` 端点 → Feign 404）与 `192.168.1.129:9605`（本地、有端点）。Feign 50% 概率命中陈旧实例报系统异常。
- **修复**：你已下线 `172.10.12.20`，Nacos 现只剩本地好实例；连续 reload 4 次 **稳定 HTTP 200**，②③ 页面不再"网络异常"，正常渲染预算/决算信息。
- **据实标注限制**：项目 64162 的 `listProjectApply` 返回 `data:[]`（暂无维修申请记录），因此"选申请→详情 tab"分支无真实数据可走；且备注要求跳"预算/决算**统计页面**"，本链实现是 apply-list→详情 tab（需求 1402 开发中，目标不一致）。这两点回写禅道时须据实说明。

两张截图已 magpie 自检有效非空、present + 内嵌（路径五项格式自检通过）。请确认验证门：

<!-- MEMORY_FIELDS
{
  "event_name": "maintenance_instance_fix",
  "goal": "Resolve repair-list system exceptions",
  "summary": "On 2026-12-08, the listProjectApply system exception was diagnosed as dual zhi2-maintenance instances, not the autonomy dual-instance cause assumed in the handover document: the request actually returned HTTP 400 with code 500 系统异常 (not 401), because stale 172.10.12.20:9605 lacked the listProjectApplyByProjectId endpoint (Feign 404) while local 192.168.1.129:9605 had it, so Feign failed about 50% of requests. The user deregistered 172.10.12.20, leaving only the local healthy instance in Nacos; four consecutive reloads then returned stable HTTP 200 and the budget/final-account pages stopped showing network errors.",
  "ranges": "11-13,18",
  "source_extraction_id": "5389b6fc3cdd4df49442d955c25066e2",
  "version": 1,
  "memory_type": "events"
}
-->
# Summary
On 2026-12-08, the user rejected the ②③ verification gate (selected '不通过，继续补验') and directed continued verification using a project with real repair-application records, because project 64162 returned data=[] and could not prove the select-application-to-details-tab branch; two limitations were flagged for Zentao write-back: no real data to walk that branch, and the implementation is apply-list to details tab while the requirement asks for a budget/final-account statistics page (requirement 1402 still in development).
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: **②③ 补验结论（根因与文档冲突，以实机证据为准）**：

- **文档假设**：`listProjectApply` 401 是 autonomy 双实例负载到老实例 `172.10.12.20:9606`。
- **实测真相**：请求实际是 **HTTP 400 / `{"code":500,"msg":"系统异常"}`**（非 401）。抓 autonomy 日志定位到真正根因是 **maintenance 双实例**：`172.10.12.20:9605`（陈旧、缺少 `listProjectApplyByProjectId` 端点 → Feign 404）与 `192.168.1.129:9605`（本地、有端点）。Feign 50% 概率命中陈旧实例报系统异常。
- **修复**：你已下线 `172.10.12.20`，Nacos 现只剩本地好实例；连续 reload 4 次 **稳定 HTTP 200**，②③ 页面不再"网络异常"，正常渲染预算/决算信息。
- **据实标注限制**：项目 64162 的 `listProjectApply` 返回 `data:[]`（暂无维修申请记录），因此"选申请→详情 tab"分支无真实数据可走；且备注要求跳"预算/决算**统计页面**"，本链实现是 apply-list→详情 tab（需求 1402 开发中，目标不一致）。这两点回写禅道时须据实说明。

两张截图已 magpie 自检有效非空、present + 内嵌（路径五项格式自检通过）。请确认验证门：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: {"answers":[{"id":"verify_gate","selected":["不通过，继续补验"]}]}
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 收到，继续补验。方向：换一个**有真实申请记录**的 projectId，取证"选申请→详情 tab"能否真正出预算/决算数据——64162 是空项目，不能证明该分支。先找候选项目（G 端已推送过的真实公告 msgUrl 里的 projectId），并看接口的数据条件。

<!-- MEMORY_FIELDS
{
  "event_name": "verification_gate_rejected",
  "goal": "Reject gate and continue verification",
  "summary": "On 2026-12-08, the user rejected the ②③ verification gate (selected '不通过，继续补验') and directed continued verification using a project with real repair-application records, because project 64162 returned data=[] and could not prove the select-application-to-details-tab branch; two limitations were flagged for Zentao write-back: no real data to walk that branch, and the implementation is apply-list to details tab while the requirement asks for a budget/final-account statistics page (requirement 1402 still in development).",
  "ranges": "18-20",
  "source_extraction_id": "5389b6fc3cdd4df49442d955c25066e2",
  "version": 1,
  "memory_type": "events"
}
-->
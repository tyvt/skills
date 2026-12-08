# Summary
On 2026-12-08, the tester used apply-list?projectId=64162&stage=Y with a listProjectApply mock returning one application, but the auto jump reached detail?applyId=WXSQ20260813000001 without stage=Y; a later direct open also lost stage, so detail defaulted to the 概算 tab.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 列表渲染出两条真实申请卡片。现在点第一条（applyNo=WXSQ20260813000001），带 stage=Y 跳详情——但需要 URL 带 stage。当前从 houseId 入口进列表没有 projectId/stage，点卡片 goDetail 不带 stage（默认 G 概算）。

为验证②③深链，直接构造深链 URL：`apply-list?projectId=64162&stage=Y`，配 listProjectApply mock 返回单条，自动直跳 detail?applyId=WXSQ...&stage=Y。先设 listProjectApply mock。
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
✓ Done
http://localhost:8201/#/pages_sinking_fund/detail?applyId=WXSQ20260813000001
===DOM===
"维修资金使用详情"

[exit code: 0]
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 重进详情页（这次带 stage=Y，用 URL 参数确保预算 tab）。注意之前 stage 丢了——因为 mock listProjectApply 单条直跳时 goDetail 拼了 stage，但 URL 显示没有。改用直接 open detail 页带完整参数。
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
===URL===
http://localhost:8201/#/pages_sinking_fund/detail?applyId=WXSQ20260813000001
===DOM===
"维修资金使用详情\n东湖大郡花园一期49幢维修工程\n进行中\n维修对象类别：房屋建筑\n维修对象名称：49幢1单元1101室\n概算\n预算\n决算\n概算总费用\n49,986.08 元\n维修费\n48,736.08 元\n审计费\n1,250.00 元\n分摊总费用\n0.00 元\n专户支付金额\n0.00 元\n自筹金额\n0.00 元\n我的分摊总费用\n0.00 元\n专户支付金额\n0.00 元\n自筹金额\n0.00 元\n概算表决\n概算公示\n相关文件"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 数据渲染出来了（49,986.08 = 48,736.08+1,250.00），但 tab 显示的是"概算"被选中（URL 的 stage=Y 被 hash 路由丢弃，currentStage 默认 G）。分摊数据 0 是因为 selectMyShareScopeDetail mock 没命中（可能路径带 query 匹配问题）——但核心金额对。

要让预算 tab 选中，直接在页面点"预算" tab。用 eval 点 tab，触发 loadStageFee('Y')（mock 会返回同样数据）。

<!-- MEMORY_FIELDS
{
  "event_name": "detail_stage_loss",
  "goal": "trace detail stage loss",
  "summary": "On 2026-12-08, the tester used apply-list?projectId=64162&stage=Y with a listProjectApply mock returning one application, but the auto jump reached detail?applyId=WXSQ20260813000001 without stage=Y; a later direct open also lost stage, so detail defaulted to the 概算 tab.",
  "ranges": "3-4,111-114",
  "source_extraction_id": "f84ca8ab2dd141bd8605058f895a6e49",
  "version": 1,
  "memory_type": "events"
}
-->
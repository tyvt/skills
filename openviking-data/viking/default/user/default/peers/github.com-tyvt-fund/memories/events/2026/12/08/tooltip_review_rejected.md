# Summary
On 2026-12-08, the plan fund/20261208-1417-chart-tooltip-all-metrics.md was reviewed and rejected with verdict reject and score 62/100 by auto/hy4flash-free; the P0 blocker was that the chart tooltip must show daily buy amount and suggested multiplier but the plan only added a changes field, did not pass buy_amounts to chart_canvas.js or setOption, and left the multiplier source/calculation undefined. Only the P0 item must be fixed to pass; P1 items cover verification coverage and boundary validation.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: {"plan_key":"fund/20261208-1417-chart-tooltip-all-metrics.md","approved_sha256":"c92647c705abf1a375c651f48908c6146a6956484d445767f09a038b00f04bf7","approved_version":1,"verdict":"reject"}
## 计划审核结果：❌ REJECT（打回修改）
- 评分：62/100
- 审核模型：auto/hy4flash-free

- P0 阻断项：1 个

### 问题（issues）
1. [P0] tooltip需显示当日买入金额/建议倍数，但计划只新增changes；buy_amounts未透传到chart_canvas.js，opt/setOption也无字段，建议倍数来源/计算未定义，按计划无法落地。
2. [P1] 验证未显式声明verify.kind；混合改动应声明unit+e2e+ui_screenshot，并明确hover数值断言，避免门禁难判断覆盖。
3. [P1] 边界验证不足：首日/空表/非买入日缺失值、涨跌幅异常值、tooltip右侧溢出未在验证中覆盖。

### 修改建议（suggestions）
1. 在day分支与setOption新增并透传buyAmounts及建议倍数字段，明确非买入日口径。
2. 补充建议倍数来源/公式；若由常量推导，写明chart_canvas.js读取时机。
3. 将验证写成verify.kind=unit+e2e+ui_screenshot，并加入首日、非买入日、右边界hover用例。

> 审核未通过：仅需修 P0 项即可通过，P1/P2 可在实施中处理。修完重新送审。

[Tokens] Prompt: 1432, Completion: 4096

<!-- MEMORY_FIELDS
{
  "event_name": "tooltip_review_rejected",
  "goal": "Record plan rejection outcome",
  "summary": "On 2026-12-08, the plan fund/20261208-1417-chart-tooltip-all-metrics.md was reviewed and rejected with verdict reject and score 62/100 by auto/hy4flash-free; the P0 blocker was that the chart tooltip must show daily buy amount and suggested multiplier but the plan only added a changes field, did not pass buy_amounts to chart_canvas.js or setOption, and left the multiplier source/calculation undefined. Only the P0 item must be fixed to pass; P1 items cover verification coverage and boundary validation.",
  "ranges": "58-64",
  "source_extraction_id": "90ffe048f64b46a4bbbc85987c2f543f",
  "version": 1,
  "memory_type": "events"
}
-->
# Summary
The user confirmed that the trend-fuse card label should use the plain wording '趋势熔断' instead of C3 and that the hover explanation should contain only '距近252日高点', with no extra rule text.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...11 | 2. 「C3是什么不能理解，可以不用这种缩写吗?」
12 | 3. 「只显示『距近252日高点』」
13 | 4. 验收口径：NDX/SPX 卡片去掉「收盘」「定投状态」两行；「C3 趋势熔断（距近252日高点）」改白话「趋势熔断」并加 hover 说明 icon，tooltip 仅显示「距近252日高点」；其余指数无重复行；hover 必须真实可用。
14 |
15 | ## 已完成
16 | - 计划：`D:\\plan\\fund\\dsh-session-b9162f4f-d0fb-4130-ac30-68498f5ea331.md`，verdict=pass / approved_version=3 / status=approved / human_confirmed=true / approved_sha256=35b44bcae45601ded96419975bf8d56e306a90c84c045eb8dcbf4520ff552ec6。
17 | - `us_index_signal.py:72-118`：display_rows 删「收盘」「定投状态」两行；用户可见文案 73/88/98/103 的 C3 改白话「趋势熔断」；detail 单串与 is_buy 判定未动。...
...
**user [peer=github.com-tyvt-fund]**: ...35 | - 用户已确认：tooltip 只写「距近252日高点」，不加规则补充；白话名「趋势熔断」去掉 C3。
36 | - P0 前端验证门：改动涉及 UI，必须 agent-browser 实机验证 + 截图内嵌 present + ask_user_question 确认通过后才提交推送；...

<!-- MEMORY_FIELDS
{
  "event_name": "trend_tooltip_confirmed",
  "goal": "Record confirmation scope",
  "summary": "The user confirmed that the trend-fuse card label should use the plain wording '趋势熔断' instead of C3 and that the hover explanation should contain only '距近252日高点', with no extra rule text.",
  "ranges": "6-8,21",
  "source_extraction_id": "620985e91c96493da70874475b933199",
  "version": 1,
  "memory_type": "events"
}
-->
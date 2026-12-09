# Summary
The approved chart tooltip daily-metrics plan `D:/plan/fund/20261208-1522-chart-tooltip-real-daily-metrics.md` had status approved and human_confirmed true, with approved_sha256=f1034de098acc445523c30ce0557d75c81cdab73e7476e17fb89aa5d43b8bb5c and approved_version=1; plan_review passed with 84/100, and the user instructed not to rerun plan_review or human confirmation.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...hop4「今天值原样回显」口径已作废。
14 |
15 | ## 已完成
16 | - hop1–hop7 存档，勿重跑。hop5 已批计划 `D:/plan/fund/20261208-1522-chart-tooltip-real-daily-metrics.md`（status approved / human_confirmed true / approved_sha256=f1034de098acc445523c30ce0557d75c81cdab73e7476e17fb89aa5d43b8bb5c / approved_version 1），plan_review verdict=pass（84/100）。...
...
**user [peer=github.com-tyvt-fund]**: ...验证门只管「是否允许提交」，不阻止如实交接，hop8 据此续接。
56 | - 当前代码状态：全部实施完成、测试全过、重生成完成；**未提交**。
57 |
58 | ## 已知坑与禁止重做
59 | - 禁止重跑 plan_review/人工确认（已批已确认）；禁止重跑已通过的 pytest/node --check/重生成/数据层核对。
60 | - 禁止沿用 hop4「无 recompute 项原样回显今天值」口径——用户明确否决，已改。
61 | - evaluator 签名不一：cn_broad keyword-only `buy_only`（本生成器不传 buy_only，取 criteria）；...

<!-- MEMORY_FIELDS
{
  "event_name": "plan_approval_confirmed",
  "goal": "Preserve approval",
  "summary": "The approved chart tooltip daily-metrics plan `D:/plan/fund/20261208-1522-chart-tooltip-real-daily-metrics.md` had status approved and human_confirmed true, with approved_sha256=f1034de098acc445523c30ce0557d75c81cdab73e7476e17fb89aa5d43b8bb5c and approved_version=1; plan_review passed with 84/100, and the user instructed not to rerun plan_review or human confirmation.",
  "ranges": "7-8,27-28",
  "source_extraction_id": "be9591c12d3d471eac3301d13fa60c33",
  "version": 1,
  "memory_type": "events"
}
-->
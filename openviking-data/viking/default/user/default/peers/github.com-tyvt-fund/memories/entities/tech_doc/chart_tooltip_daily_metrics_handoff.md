# 图表 hover 当日指标交接链
记录 fund 仓库 2026-12-08 图表 hover 历史交易日显示真实当日指标任务的 P0 交接（hop6）与已批计划。

## 链路与状态
- chain_id=fund-chart-tooltip-daily-metrics，hop=6/maxHops=10；第4节未完成项非空且 hop<10，链路继续。
- 交接文档 `D:/plan/fund/HANDOFF-CHAIN-fund-chart-tooltip-daily-metrics-hop6-20261208-1529.md` 共9节；新会话先读第5节 chain 元信息、先回报目标与待办、文档与上下文冲突以文档为准。
- 本会话已读文档并回报目标与待办，准备读已批计划第③节并核对工作树。

## 目标与验收
- 原目标逐字：「图表上面鼠标移入时，要显示当日的指标，所有指标都要显示在里面，每个指标一行」「每个指数指标不一样的，不是同一套标准，美股和红利类没有倍投逻辑，只有双创有」「历史的日期要显示历史那一天的值」「我需要展示当时的指标数值，比如那天买入了，肯定是条件都符合了」。
- 验收：hover 历史交易日 D 显示 D 日真实指标读数（各指数不同）+ D 日达标状态（买入日显示当时符合）+ D 日涨跌幅 + D 日双创倍数（仅 399006/000688，红利/美股无倍数行）。

## 计划与决策
- 新计划 `D:/plan/fund/20261208-1522-chart-tooltip-real-daily-metrics.md` 已 approved+human_confirmed，approved_sha256=f1034de098acc445523c30ce0557d75c81cdab73e7476e17fb89aa5d43b8bb5c，version=1；直接实施，勿重跑 plan_review/人工确认。
- hop4「今天值原样回显」口径被用户否决、作废，禁止沿用；三项早期口径（各指数指标不同/红利美股无倍数/历史当日真值）已确认，禁止重复问。
- 前端验证门硬约束：先出图+用户确认→再提交；无禅道链接，确认通过即提交推送，不弹二次提交问。等效成本 >150k、连续多步 output >3k 触顶，处于干净步骤边界故可交接。

## 待办与坑
- 待办（新计划第③节6步）：①新增逐日 criteria 生成器（evaluator 签名不一）②打通数据通道（daily table 增 cond_json 列→chart payload 透出）③改 build_advice_by_date 优先用逐日 criteria、缺失回退 recompute ④pytest+node --check ⑤python backtest.py -m trade 重生成 ⑥前端验证门+提交+清理。
- evaluator 签名不一：cn_broad 有 buy_only，cyb/us 无；红利 is_buy_signal_row 仅 bool，detail 需从 panel 行自组，勿统一传 buy_only。
- 数据通道缺口：build_daily_table_range 仅产出 date/close/buy/buy_amount；_table_to_series 丢弃其余列；__ADVICE_INLINE__ 结构是 basis 非 byCode。
- hop4 已改代码未提交；agent-browser screenshot --full 丢 hover tooltip，用 viewport 截图，落 $env:TEMP 带时间戳、确认前勿删；禁止全仓 grep/整读大文件（trade_inception_present.html 2.7MB 只窄 grep）。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "chart_tooltip_daily_metrics_handoff",
  "source_extraction_id": "e53176f0f2d946e08d4bc56cc99fd5d9",
  "version": 1,
  "memory_type": "entities"
}
-->
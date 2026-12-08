# 图表 hover 历史当日指标交接链
记录 fund 仓库 2026-12-08 图表 hover 历史交易日显示该日建议指标的口径重定义、hop1 被否决与 hop2 重新规划状态。

## 链路与目标
- chain_id=fund-chart-tooltip-daily-metrics，hop=2/maxHops=10；第4节未完成项6条非空，链路继续；会话时间 2026-12-08 06:51-06:52，cwd=`D:\repository\fund`。
- 交接文档 `D:/plan/fund/HANDOFF-CHAIN-fund-chart-tooltip-daily-metrics-hop2-20261208-1449.md`。
- 原始目标逐字：「图表上面鼠标移入时，要显示当日的指标，所有指标都要显示在里面，每个指标一行」；纠错「每个指数指标不一样的，不是同一套标准」「美股和红利类没有倍投逻辑，只有双创有」。
- 最新口径（用户否决旧口径后重定义，优先）：hover 历史交易日 D，tooltip 显示 D 那天的建议指标（每指标一行）+ D 那天双创倍数 + D 那天涨跌幅，随 hover 日期变化；不是今天实时卡片。

## 关键约束
- `web/advice_engine.js::computeCard` 的指标来自 `base.conditions` 经 `recomputeCondition(c, code, live.price, baseClose)`，依赖实时价 + 固定 basis。
- `recomputeCondition`(L48-78) 依赖 `entry.recompute`（high/low/threshold/lookback，Python 导出时按基准日算好写死）；前端用任意历史日收盘价无法重算那天的 high/low/分位/PEG/涨跌幅。
- 结论：必须 Python 导出预生成 `adviceByDate[code][date]`（截至该日历史窗口算指标/涨跌幅/倍数）内联，前端 hover 按日期查表；禁止用无日期参数的 `getCurrentCard()` 当历史日指标。

## 已完成（hop1，勿重跑）
- 旧口径（今天实时卡片）实现完成：advice_engine.js 加 `getCurrentCard()`/lastCard；chart_canvas.js tip 加 pre-line/tipLines；backtest_html.py 加 `buildAdviceTipLines`；pytest 19 passed；`python backtest.py -m trade` exit 0。
- 但口径被否决：旧计划 `D:/plan/fund/20261208-1417-chart-tooltip-all-metrics.md` 作废（旧 sha `0f17943edd...`、`153128ccd0...` 不可回填）；旧截图 `chart-tooltip-hover-20261208-144616.png`、`chart-tooltip-verify-20261208-142824.png` 仅存档；部分旧改动已 git checkout 回退，残余代码待按新口径改造。

## 待办与坑
- 待办6项：①先问用户确认数据方案（Python 导出 adviceByDate 可行性与口径细节）②重写新口径计划→`orchestrate op:plan_review`(plan_path)取新 sha→置 approved③实施④pytest+node --check⑤重生成+agent-browser 多历史日期 hover 截图验证+用户确认⑥确认后提交/推送+清理产物。
- 计划放 `D:/plan/fund/` 不写工作区 `.plan`；任何 edit/write 前须有 approved+human_confirmed 计划；用户确认后才提交/推送。
- 禁止全仓 grep/整读大文件；产物 `output/backtest/trade_inception_present.html` 1.1MB，只窄 grep 或 read offset/limit。
- 验证 hover 用 viewport 截图（不加 --full，会丢 tooltip）；截图落 `$env:TEMP` 带时间戳，内嵌用正斜杠绝对路径。
- `DAILY_ADVICE_BY_CODE` 未定义是事实勿再排查；不用 AdviceEngine 之外的数据源；无 task-watchdog.ps1，长任务用 ops_bash run_in_background + job_output。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "tooltip_daily_metrics",
  "source_extraction_id": "b82a7be71e9a42f1b9aa98c13da3b5e2",
  "version": 1,
  "memory_type": "entities"
}
-->
# fund
A Python project located at D:/repository/fund used for fund signal and advice export work.

## Configuration
- `config/__init__.py` wildcard-imports `config.dividend`, making symbols from `config.dividend` available through `config`.
- `DIVIDEND_B_GATE_INDEX_CODES` is ("H30269", "000922", "930955").
- `config/buy_amount.py` calls `get_addon_ladder("399006")` for the double-innovation ladder.

## Ladder Behavior
- Drawdown add-on ladders in `cn_broad_signal.py` and `cyb_signal.py` are display-only and do not participate in scoring or buy decisions.
- The double-innovation ladder is >20% → 2x and >30% → 3x.
- `export_advice_sqlite.py` sends the double-innovation ladder to the frontend for consistent real-time amount recalculation.

## 建议卡片与图表渲染
- 实时建议卡片由 `web/advice_engine.js` 驱动：`computeCard`(L123-173) 返回 `{changePct(实时), mult, signal, conditions}`；`renderCard`(L175-202) 写 DOM；`window.AdviceEngine`(L258-264) 暴露 load/refresh/computeCard/_state；`AdviceEngine.load` 在 DOMContentLoaded 时调用。
- 生成的 HTML 中 `DAILY_ADVICE_BY_CODE` 仅被引用未定义（typeof 检查），实际建议数据来自 `advice_engine.js` 的 `__ADVICE_INLINE__.basis`；不要往 `DAILY_ADVICE_BY_CODE` 方向排查。
- 各指数 conditions 不同：红利=股息分位/PE分位；科创50=三角债分位/120日低/252日高/价格位置/PE分位；创业板=PEG/30日低/PE分位/回撤加码；美股=趋势分位/趋势辅助。
- 倍投/建议倍数仅对双创（399006/000688）显示，红利与美股不适用。

## 工作约束与已知坑
- 任何 edit/write 前须有 approved + human_confirmed 计划；计划放 `D:/plan/fund/`，不写工作区 `.plan`；`plan_review` 用 `plan_path`，旧 sha `153128ccd0...` 已作废。
- P0 前端验证门：提交/推送前须 agent-browser 实机 + 截图证据入会话（present + 内嵌正斜杠绝对路径）+ 用户确认；未确认禁止提交。
- 禁止沿用历史日期口径（涨跌幅取上一年某日、买入金额/倍数套所有指数），用户已明确否决。
- 避免全仓 grep / 整读大文件；`output/backtest/trade_inception_present.html` 约 1.1MB，只窄 grep 或 read offset/limit；`agent-browser screenshot` 相对路径会解析到 workdir，需先在项目内生成再 mv 到 `$env:TEMP`，或 cd 到 TEMP 用绝对路径。

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "fund",
  "peer_id": "github.com-tyvt-fund",
  "source_extraction_id": "28ceb5f2f9814ffd9b65f9d5dc14b6b5",
  "version": 2,
  "memory_type": "entities"
}
-->
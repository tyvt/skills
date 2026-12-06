# 回测面板买卖条件展示改造
投资推送项目于 2026-12-05 启动回测面板改造：移除圈出冗余文案，改为展示每个指数对应的买入/卖出条件、是否达标与当前值；截至 2026-12-06 已补跑带刷新的面板生成并带出新条件。

## 需求与范围
- 圈出内容为页面标题「自基准日指数买卖回测」、头部 meta「固定基准金额 + 涨跌幅…」行、「当日买卖建议」小标题，以及「生成时间… 单次基准 50 元 × 越跌越买倍率 · 交易时段每5s刷新行情」行。
- 范围决策：保留实时行情刷新与价格行（卡片下方独立功能），仅删除上述描述性文字；条件数据来自信号模型 criteria（name/passed/detail），每条含条件名、是否达标与阈值明细，已确认存在于 section 文本中，可解析而无需改信号模块。
- 边界处理：用 split(':', 1) 解析含冒号的 detail、HTML 转义、空条件回退。

## 实现状态
- 计划经 plan_review PASS（86/100）并经用户人工确认，approved SHA 已回填计划文件；py_compile 通过，改动前基线 tests/test_backtest_html.py 12 passed。
- backtest_html.py 已落地：新增条件解析 _parse_conditions，build_advice_by_code 携带 conditions，卡片改为逐条条件渲染并加 CSS；已删除圈出 4 处文字及 pageTitle/pageMeta/生成时间/金额倍率相关 JS。
- 条件自动带出机制：「大盘PE分位」criterion 默认 applicable=True，渲染格式 `{mark} {name}: {detail}` 与面板 _parse_conditions 的 _CONDITION_LINE_RE 匹配，刷新面板即自动带出，无需改面板代码。
- 坑点：`--no-refresh-panel` 曾只重建回测图表数据（gate60 口径），会跳过当日建议面板 DAILY_ADVICE_BY_CODE 导致新条件不进面板；当时须走 push.refresh_panel() 补跑。该 flag 已于 2026-12-06 移除（见「强制生成HTML开关移除」），此后每次回测成功均强制刷新 HTML。

## 验证与交接
- 截至交接时未提交、未推送；按前端任务验证门，须待下一跳验证与用户确认后才提交。
- 成本计量触发交接：等效成本 1.01M > 1.00M（档位 mid，上限 10 跳）。
- 载荷 D:/plan/fund/HANDOFF-CHAIN-fund-advice-conditions-hop1-20261205-1012.md，chain_id=fund-advice-conditions，hop=1/10。
- 下一跳 schedule-89c70ccd-e57a-4ac3-89b4-bbb25c135b8c（new_once，本地 2026-12-05 10:12:30 触发），会话 session-04633890-7d46-4ecd-85cd-ce8139f1e95f。

## 关联与待办
- 项目：投资推送；主文件 backtest_html.py；生成产物 output/backtest/trade_inception_present.html（gitignored）。
- 待办：改 :128 刷新文案断言并补 conditions 断言、跑 pytest 全绿；python push.py 重生成 HTML/sidecar；agent-browser 实机验证 + 截图入会话 + 用户确认后才提交。
- 与 2026-12-04 文案精简（backtest_panel_cleanup）、5s 刷新（fund_5s_trading）为不同工作项。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "fund_advice_conditions",
  "source_extraction_id": "3481e5c1d2524ef4a77d8182ecbb706a",
  "peer_id": "github.com-tyvt-fund",
  "version": 4,
  "memory_type": "entities"
}
-->
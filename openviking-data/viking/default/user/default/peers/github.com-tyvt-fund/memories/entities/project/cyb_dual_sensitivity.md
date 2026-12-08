# 双指数敏感性分析计划（2026-12-08）
`fund/session-cyb-dual-sensitivity-20261208.md` 是面向 399006 与 000688 的参数敏感性扫描计划，覆盖买入侧参数档位与卖出侧 patch 隔离验证。

## 文件与审核状态
- plan_key `fund/session-cyb-dual-sensitivity-20261208.md`，本地路径 `D:\plan\fund\session-cyb-dual-sensitivity-20261208.md`。
- 2026-12-08 审核通过：version=2，approved_sha256=782585eb35b3a3db3367ab27d311d9764fe9dbe24527074f7a116f405553e08c（86/100，P0=0）；需人工确认后设 status: approved / human_confirmed: true 并绑定该 sha256 与 version。

## 买入侧参数
- 扫描区间 / 中段 / 趋势斜率各 3-4 档，趋势斜率档位为 -.05 / -.02 / 0 / .02。
- 399006 趋势斜率基线为 -.015；E4 列出 000688 buy_min_drawdown_from_high_pct=0.14。

## 卖出侧与验证
- 卖出侧 `_UNIFIED_SELL_TRAILING` 为两指数共用模块级 dict，计划要求一次只动一个指数且两指数一并跑，存在分指数 patch/隔离与卖出归因问题。
- 验证依赖 --quick / 全量产出，并补 case 构造、env 覆盖、patch 隔离、基线一致、NaN 与子任务/worker 失败退出断言，以及 E7 指标口径。

## Implementation Status (2026-12-08)
- On 2026-12-08 the user confirmed implementation and selected the commit-only submission method; the plan file's approved status was backfilled and implementation started.
- The review's P1 requires confirming env keys exist before scanning; verified in config/price_position.py: BUY_MAX_YEAR_RANGE_PCT=0.58, BUY_NEAR_YEAR_LOW_RANGE_PCT=0.20, BUY_MID_RANGE_POSITION_PCT=0.45, BUY_TREND_MIN_MA_SLOPE_PCT=-0.02.
- Reusable helpers in scripts/ablation_cyb_dual.py: _cyb_snapshot(row), _cn_broad_snapshot(row, code) delegating to backtest_trade_signals._cn_broad_row_snapshot, _run_one(case, start, end, tmpdir) running a worker subprocess that writes JSON, and _fmt/_fmt_delta/_render for report output.
- backtest_all at backtest_trade_signals.py:510 has signature backtest_all(start_date=DEFAULT_START, end_date=None, amounts=None, panels=None).

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "cyb_dual_sensitivity",
  "source_extraction_id": "25f4460b3fd742f1b0f2207844c26aa1",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->
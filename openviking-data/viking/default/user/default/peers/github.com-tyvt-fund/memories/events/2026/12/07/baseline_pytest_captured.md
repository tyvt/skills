# Summary
On 2026-12-07, a background pytest baseline for the fund repository was captured before cleanup and showed five collection errors: scripts/incremental_capital_test.py, tests/test_alphapurify_bridge.py, tests/test_factor_quantile_diagnosis.py, tests/test_vectorbt_workbench.py, and tests/test_volatility_quantile_backtest.py; missing dependencies included vectorbt, nbformat, and data.parquet_loader, and the job completed with exit code 0.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: I have a reliable dependency map now. Before deleting anything, let me capture a test baseline in the background (so I can distinguish pre-existing failures), then walk you through the candidates group by group.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
started background job bash-821c96c8ccd24e38 ("Run baseline pytest suite in background")
**assistant [peer=github.com-tyvt-fund]**: I've mapped the codebase with a corrected full-dotted import resolver and cross-checked dynamic loads and doc/script references. Here's what I found.

## 保留（面板链路，55 个 .py）
`backtest*.py`(trade/metrics/html/buy_signals + **break_even**，注意它是 `backtest.py:11` 动态加载的 `--mode`)、`push.py`、`report.py`、`daily_sync_and_regen.py`、`sync_*.py`、`core.py`、`*_data.py`/`*_signal.py`、`buy_amount_*.py`、大部分 `config/*.py`、`web/advice_engine.js`、`data/market.duckdb`。

## 待清理候选（按簇分组，逐个请你确认）

**A. AlphaPurify 因子诊断子系统（17 + 1 + 1）**
`alphapurify_bridge/`（全部 17 个）、`config/alphapurify/__init__.py`、`tests/test_alphapurify_bridge.py` — 仅因子正交/诊断用，面板链路零引用。

**B. VectorBT 工作台**
`vbt/`、`config/vectorbt/__init__.py`、`requirements-vectorbt.txt`、`tests/test_vectorbt_workbench.py` — 独立研究环境。

**C. 因子研究脚本 + 兼容入口**
`factor_loader.py`、`factor_snapshot_loader.py`、`scripts/` 下 16 个 `factor_*`/`compute_*`/`scan_fusion*`/`run_factor_diagnosis*` 等，以及 `tests/test_factor_quantile_diagnosis.py`。

**D. 其他独立研究脚本**
`duckdb_market.py`、`scripts/` 下 16 个（walk_forward / volatility_quantile / rqalpha / verify_* / backtest_excluding_year 等）、`tests/test_walk_forward.py`、`tests/test_volatility_quantile_backtest.py`。

**E. 独立根模块**
`notify.py`（微信推送已下线）、`signal_backtest_overlay.py`、`signal_param_catalog.py`。

**F. 文档与过程产物**
`notebooks/`、`docs/stockdb_vs_rqalpha.md`、`docs/duckdb.md`、`perf_baseline.json`、`perf_after_optimization.json`、`_review.json`、`docs/backtest_validation.md`。

> 注：`tests/` 里其余 8 个测的是面板链路模块（如 `test_backtest_html`、`test_dividend_b_gate`、`test_us_trend_fuse_dca`），**默认保留**。已删除的 `.cursor/rules/*.mdc` 是工作区既有状态，我不动。

基线 pytest 正在后台跑。请逐簇确认（可点「删除整组」或「保留整组」，需要保留组内个别文件直接告诉我）：
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"cluster_a","selected":["删除整组"]},{"id":"cluster_b","selected":["删除整组"]},{"id":"cluster_c","selected":["删除整组"]},{"id":"cluster_d","selected":["删除整组"]},{"id":"cluster_e","selected":["删除整组"]},{"id":"cluster_f","selected":["删除整组"]}]}
**assistant [peer=github.com-tyvt-fund]**: All six clusters confirmed for deletion. Let me collect the baseline test result first.
**user [peer=github.com-tyvt-fund]**: E   ModuleNotFoundError: No module named 'vectorbt'
__________ ERROR collecting tests/test_factor_quantile_diagnosis.py ___________
ImportError while importing test module 'D:\repository\fund\tests\test_factor_quantile_diagnosis.py'.
Hint: make sure your test modules/packages have valid Python names.
Traceback:
C:\Program Files\Python310\lib\importlib\__init__.py:126: in import_module
    return _bootstrap._gcd_import(name[level:], package, level)
tests\test_factor_quantile_diagnosis.py:4: in <module>
    from scripts.factor_quantile_diagnosis import (
scripts\factor_quantile_diagnosis.py:23: in <module>
    from data.parquet_loader import load_trade_calendar
E   ModuleNotFoundError: No module named 'data.parquet_loader'
______________ ERROR collecting tests/test_vectorbt_workbench.py ______________
ImportError while importing test module 'D:\repository\fund\tests\test_vectorbt_workbench.py'.
Hint: make sure your test modules/packages have valid Python names.
Traceback:
C:\Program Files\Python310\lib\importlib\__init__.py:126: in import_module
    return _bootstrap._gcd_import(name[level:], package, level)
tests\test_vectorbt_workbench.py:4: in <module>
    import nbformat
E   ModuleNotFoundError: No module named 'nbformat'
_________ ERROR collecting tests/test_volatility_quantile_backtest.py _________
ImportError while importing test module 'D:\repository\fund\tests\test_volatility_quantile_backtest.py'.
Hint: make sure your test modules/packages have valid Python names.
Traceback:
C:\Program Files\Python310\lib\importlib\__init__.py:126: in import_module
    return _bootstrap._gcd_import(name[level:], package, level)
tests\test_volatility_quantile_backtest.py:7: in <module>
    from scripts.backtest_volatility_quantiles import (
scripts\backtest_volatility_quantiles.py:28: in <module>
    from data.parquet_loader import load_trade_calendar
E   ModuleNotFoundError: No module named 'data.parquet_loader'
=========================== short test summary info ===========================
ERROR scripts/incremental_capital_test.py
ERROR tests/test_alphapurify_bridge.py
ERROR tests/test_factor_quantile_diagnosis.py
ERROR tests/test_vectorbt_workbench.py
ERROR tests/test_volatility_quantile_backtest.py
!!!!!!!!!!!!!!!!!!! Interrupted: 5 errors during collection !!!!!!!!!!!!!!!!!!!
5 errors in 1.31s
[status: completed, exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: Baseline captured — it already fails on exactly the clusters you're deleting (vectorbt, alphapurify, factor-diagnosis, volatility-quantile, incremental-capital: missing `vectorbt`/`nbformat`/`data.parquet_loader`). So cleanup will remove pre-existing collection errors, not create new ones.

Per the workspace rule, destructive changes need an approved plan on record before I delete. Let me set that up.

<!-- MEMORY_FIELDS
{
  "event_name": "baseline_pytest_captured",
  "goal": "capture pytest baseline",
  "summary": "On 2026-12-07, a background pytest baseline for the fund repository was captured before cleanup and showed five collection errors: scripts/incremental_capital_test.py, tests/test_alphapurify_bridge.py, tests/test_factor_quantile_diagnosis.py, tests/test_vectorbt_workbench.py, and tests/test_volatility_quantile_backtest.py; missing dependencies included vectorbt, nbformat, and data.parquet_loader, and the job completed with exit code 0.",
  "ranges": "80-103",
  "source_extraction_id": "3be5bf0b399d47a6831fc5428069b975",
  "version": 1,
  "memory_type": "events"
}
-->
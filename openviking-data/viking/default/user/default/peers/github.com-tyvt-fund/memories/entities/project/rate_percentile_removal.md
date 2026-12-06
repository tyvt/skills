# 美股指数利率分位买点阈值移除
投资推送项目在 2026-12-05 从 NDX 与 SPX 两个指数永久移除 10Y 利率分位买点阈值条件，完成实现、回测验证并本地提交 `773f4ce`（仅提交、未推送）。

## 需求与范围
- 用户要求两个指数（NDX/SPX）都永久移除该指标，即 10Y 利率分位买点阈值条件。
- 会话 session id 来自本次 spill 路径 `4dba60c8e1df`。
- 保留项：21 日利率升幅 ≤40bp 的 slope 过滤；`signal_scoring.py` 的利率分位评分（作为评分而非买点门槛）。

## 实现与计划
- 计划审核 84/100 通过，P1 意见已在计划中处理：E5 保留 `signal_scoring` 评分，E6 保留 slope 过滤。
- 用户确认：实现 + 提交，且仅本地提交、不推送；approved hash 已回填计划。
- `us_index_signal.py`：删除 `rate_pct` / `rate_ok` 判定、分位 criterion，`is_buy` 去掉 `and rate_ok`。
- `config/us.py`：删除两个 `*_BUY_RATE_PERCENTILE_MAX` 与两个 `*_NEAR_YEAR_LOW_RATE_RELAX`，注释更新。
- `push.example.env` / `README.md`：清理对应示例与阈值表述。

## 验证与提交
- `py_compile` 通过；grep 无 `rate_ok` / `BUY_RATE_PERCENTILE_MAX` 等残留。
- 重跑回测指标与 A/B「移除后」完全一致：NDX 575 次 / XIRR 19.32% / 折价率 35.32%；SPX 551 次 / 13.78% / 22.94%。
- 本地提交 `773f4ce`，4 文件 4 insertions / 27 deletions，仅提交未推送。
- 仓库中其他 8 个预存未提交改动未纳入本次提交。
- 与 backtest_nine_metrics、fund_advice_conditions、backtest_panel_cleanup 为 2026-12-05/04 不同工作项。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "rate_percentile_removal",
  "source_extraction_id": "b3fbc9f33c7e40f8b80efa2d2ac69112",
  "version": 1,
  "memory_type": "entities"
}
-->
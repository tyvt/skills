# fund 回测项目
一个用于按指数执行买入/卖出策略回测并生成建议面板 HTML 的项目。
## 位置与命令
- 代码仓库路径为 `D:\repository\fund`，Windows Bash 路径为 `/d/repository/fund`。
- 回测重生成命令为 `python backtest.py --mode trade`。
- 主要产物包括 `output/backtest/trade_inception_present.html`、`output/backtest/trade_inception_present_advice.json` 和 `output/backtest/trade_inception_present.md`，`output/backtest/*` 受 gitignore。
## 关键文件
- `price_position.py:284/317/350` 对应区间、高点、低点三类 detail 文案位置。
- `web/advice_engine.js:89-101/113` 负责建议面板 detail 拼接，并新增 `extractDerivation` 保留推导后缀。
## 约束
- 修改买入上限文案时不改变阈值、买入判定和配置数值，且实时价重算后推导说明不能丢失。
- 不修改 US 侧「恢复买入线/买入上限」（已于 2026-12-06 改过）。
- 回测等长任务需要后台运行、保留日志并进行可观测监听，禁止前台裸跑。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "量化回测项目",
  "name": "fund 回测项目",
  "source_extraction_id": "96690dc303cf491c98311bc36c2549dd",
  "version": 1,
  "memory_type": "entities"
}
-->
# Fund 5s 交易时段门控
基金投资推送任务将交易时段内的实时行情刷新改为每五秒一次，并增加了非交易时段门控。

## 需求
- 2026-12-04：用户要求交易时段行情每 5s 刷新一次；验收要求面板刷新从 60s 改为 5s，显示非交易时段暂停消息，并提供可读的 YYYY-MM-DD HH:MM:SS 时间戳。
- 用户拒绝了 hop1，因为未观察到 5s 刷新，且时间戳 20261204135236 不可读。
- 交易窗口为 13:00-15:00；北京时间 2026-12-04 14:17 和 14:20 被视为交易时段内。
- 刷新通过 JSONP 请求 qt.gtimg.cn，并受交易时间门控。
- 原始 backtest_html.py:968 使用 setInterval(liveRefresh, 60000)，没有交易时间检查，UI 的 60s 刷新标签也必须更改。

## 实现
- 改动位于 backtest_html.py:158、:909-917（isTradingTime）、:919-972（liveRefresh）、:994（setInterval(liveRefresh, 5000)），以及 tests/test_backtest_html.py；包括重入标志、超时回退、节假日边界和非交易暂停文本。
- 主要文件：backtest_html.py、tests/test_backtest_html.py 和 output/backtest/trade_inception_present.html；output/ 为 gitignored 状态。
- 产品由 backtest_trade_signals.py 通过 save_backtest_html 生成，保留旧的 advice 区块，同时从模板重新生成 JS；python backtest_trade_signals.py 在 job bash-f12e732956644645 中使用本地 data/market.duckdb（26M）且无网络，退出码为 0。
- 重新生成问题：hop2 产物 :624 仍是 60000；hop3 产物 mtime 11:13，源码 13:43，git dirty=2 且仍为 60000；14:08 重新生成后，setInterval(liveRefresh, 5000) 位于 :650，advice JS 也已就位。

## 验证
- py_compile 通过；时间戳格式化生效后，tests/test_backtest_html.py 从 9 个通过（7 个基线 + 2 个新增）变为 10 个通过；完整 pytest 有 4 个既有收集错误，来自缺失的 nbformat 和 data.parquet_loader。
- hop1 浏览器自检两次看到约 10 秒的 loader，以及正常的非交易暂停文本和盘中价格；截图 C:/Users/Administrator/AppData/Local/Temp/fund-quote-5s-verify-20261204-135239.png（1256x978）已展示但被拒绝。
- 使用 file:// 时，NDX 显示盘中 27,610.99（0.89%），时间为 2026-12-03 17:15:59；由于该 feed 时间冻结，且按北京时间美国市场休市，下拉框切换到 CSI 300 (000300)。
- #advice-live-line 上的 MutationObserver 捕获了七个约相隔 5s 的样本（deltas 为 4338/4988/5025/4987/5010/4982 ms）；时间戳从 2026-12-04 14:23:51 移动到 14:24:21，并在 14:23:54、14:24:03、14:24:06 和 14:24:12 出现可读变化。
- 截图 C:/Users/Administrator/AppData/Local/Temp/fund-quote-5s-verify-20261204-142443.png（1256x997，159846 bytes）带有红框 "5s REFRESH VERIFY - CSI 300 (000300)"，尽管 image analysis 超时，仍通过了人工 read_image 自检；静态单帧截图被拒绝，因为验收要求动态多采样，以及至少两次连续的可读时间戳变化且间隔约 5s。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "fund_5s_trading",
  "source_extraction_id": "917472e9af4e4a3d9810e5f923349ae1",
  "peer_id": "github.com-tyvt-fund",
  "version": 8,
  "memory_type": "entities"
}
-->
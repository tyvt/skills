# 基金实时行情5秒刷新与交易时段门控
基金投资推送回测/实时行情任务将交易时段刷新改为5秒，并把时间戳改为可读格式。

## 需求与设计
- 2026-12-04 用户要求交易时段实时行情每5秒更新；验收：回测面板盘中刷新60s→5s、非交易时段暂停提示、时间戳 `YYYY-MM-DD HH:MM:SS`。
- 用户拒绝 hop1 验证：未观察到5秒刷新，尾部时间 `20261204135236` 不可读。
- 交易窗口 13:00–15:00；2026-12-04 14:17、14:20 北京时间均为盘中；刷新通过 JSONP 到 `qt.gtimg.cn` 且受交易时段门控。
- 原 `backtest_html.py:968` 为 `setInterval(liveRefresh, 60000)` 且无交易时间检查，UI 60秒刷新标签已改；改动在 `backtest_html.py:158`、`:909-917`（`isTradingTime`）、`:919-972`（`liveRefresh`）、`:994`（`setInterval(liveRefresh, 5000)`）及 `tests/test_backtest_html.py`，含重入标志、超时回退、节假日边界、非交易暂停文案。

## 实现与产物
- 主文件：`backtest_html.py`、`tests/test_backtest_html.py`、`output/backtest/trade_inception_present.html`；`output/` 被 gitignore。
- 时间戳源为腾讯 feed 字段30（`parsed.time = fields[30]`，`backtest_html.py:906`/`:966`）；hop6 仍见 `time: fields[30] || ''`，产物 `:563` 正则 `(\d{4})...`、`:564` 拼接 `YYYY-MM-DD HH:MM:SS`、`:653` `setInterval(liveRefresh, 5000)`，行号较旧文档 +3。
- 产物由 `backtest_trade_signals.py` 通过 `save_backtest_html` 生成，保留旧建议块并从模板重生成 JS；`python backtest_trade_signals.py` 退出0，使用本地 `data/market.duckdb`（26M）且无网络，job `bash-f12e732956644645` 退出0。
- 根因与修复：hop2 产物 `:624` 仍为 `60000`；hop3 产物 mtime 11:13、源码 13:43、git dirty=2 且仍 `60000`；14:08 重生成后 `setInterval(liveRefresh, 5000)` 在 `:650`，建议 JS 就位。
- 测试：`py_compile` 通过，`tests/test_backtest_html.py` 初期 9 passed（7 基线 + 2 新），时间戳格式工作后 10 passed；pytest 全量有 4 个预先存在 collection errors，缺 `nbformat` 与 `data.parquet_loader`。

## 验证记录
- hop1 浏览器自检约10秒 loader 2次，非交易暂停文案与盘中价格正常；截图 `C:/Users/Administrator/AppData/Local/Temp/fund-quote-5s-verify-20261204-135239.png`（1256×978）已展示但被拒绝。
- 产物通过 `file://` 打开；NDX 行显示盘中 27,610.99（0.89%），时间 `2026-12-03 17:15:59`；该 feed 时间戳在北京时间美股休市时冻结，因此下拉切到沪深300（000300）。
- `#advice-live-line` 上 `MutationObserver` 捕获7个约5秒间隔样本（Δ 4338/4988/5025/4987/5010/4982 ms）；时间戳从 `2026-12-04 14:23:51→14:24:21`，连续变化在 `14:23:54`、`14:24:03`、`14:24:06`、`14:24:12`，格式 `YYYY-MM-DD HH:MM:SS`。
- 截图 `fund-quote-5s-verify-20261204-142443.png` 存于 `$env:TEMP`；`read_image` 自检为有效 PNG（1256×997，159846 bytes），含红框 `5s REFRESH VERIFY · CSI 300 (000300)`；图像分析超时但人工自检成功。
- 静态单帧证据被拒绝；验收要求动态多采样且至少两个连续可读时间戳变化在约5秒间隔。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "fund_5s_trading",
  "source_extraction_id": "1cc31d72c20e448096b8246311e94638",
  "peer_id": "github.com-tyvt-fund",
  "version": 7,
  "memory_type": "entities"
}
-->
# 指数 DCA 策略

D:\repository\fund 中的指数 DCA 策略根据估值分位数、股债利差、价格位置及类似指标生成买入/观察/卖出信号，并提供本地报告、定时微信推送和回测；DCA 指由估值和价格条件驱动的分阶段投资，而非固定日期扣款。

## 项目范围与入口
- 涵盖 5 个指数：2 个宽基、1 个 ChiNext 和 2 个美股指数；README 表格列出了 000688 STAR 50、399006 ChiNext、NDX Nasdaq-100 和 SPX S&P 500。
- 要求 Python 3.10+，并依赖 pandas、akshare、requests、beautifulsoup4、curl_cffi、lxml、duckdb 和 pyarrow。
- 主要入口：report.py 用于本地报告，push.py 用于微信推送，setup_task.bat 用于工作日 14:00 的定时任务，backtest_trade_signals.py 用于买入/卖出回测。
- 微信推送使用 ServerChan，密钥在 push.env 中配置为 SERVERCHAN_SENDKEY。

## 数据源与同步
- DATA_SOURCES.md 保存完整的数据源列表；data_sources.py 保存 URL 注册表，包括 China Securities、East Money、FRED 和 Sina。
- sync_data_cache.py 会将六个指数和估值历史拉取到 cache/，支持 --check-local，并支持 FUND_OFFLINE 只读本地缓存模式。
- sync_market_duckdb.py 负责 DuckDB 同步；scripts/validate_data_baostock.py 交叉验证包括 baostock、政府债券、ETF 和 US PE 在内的数据源。
- 美股估值指数价格来自 FRED 以及 akshare 的 Sina 美股指数数据；10 年期美国国债收益率来自 FRED DGS10，并以 akshare 作为备份。

## 估值与回测架构
- PE/PB 百分位窗口约为 10 年，即 2520 个交易日；买入侧使用最近 252 个交易日的价格位置过滤器。
- 美股估值使用 Forward PE，并按 PEG 回退逻辑处理：显式配置、隐含增长、5 年历史增长，最后是 NDX 19% 回退。
- VectorBT 向量化回测使用独立的 .venv-vectorbt，固定 vectorbt==0.28.5，并将结果写入 output/vectorbt/。
- 本地 Parquet 数据湖将 StockDB 日 K 线和估值数据与 RQAlpha bundle 元数据合并，例如交易日历、涨跌停、分红和拆股，并且不依赖 market.duckdb。

## 买入阈值
- 回测 HTML 工具提示显示 US/NDX 阈值：trend fuse 必须至少为 5%，且投资前 close 必须低于或等于 buy cap。
- ChiNext A 股阈值：5 年 PEG 必须 <=2.0，这是在 2026-12-09 观察到由 commit 3f8251e 从 2.2 收紧而来；市场 PE 分位数必须 <=60；接近 30 日低点的买入值必须 <=该低点乘以 1.06，即高于低点不超过 6%；drawdown add-on 使用严格条件 >20% -> 2x 和 >30% -> 3x；估值极端卖点已关闭。

<!-- MEMORY_FIELDS
{
  "category": "程序",
  "name": "fund",
  "source_extraction_id": "e17b22a8d9f845d8b306d5cf106a1842",
  "peer_id": "github.com-tyvt-fund",
  "version": 3,
  "memory_type": "entities"
}
-->
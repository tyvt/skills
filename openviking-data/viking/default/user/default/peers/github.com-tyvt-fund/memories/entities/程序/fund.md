# 指数定投策略（fund 仓库）
D:\repository\fund 中的指数定投策略项目，基于估值分位、股债利差、价格位置等指标生成买入/观望/卖出信号，支持本地报告、微信定时推送与回测；"定投"指估值与价格条件驱动的分批投入，不是固定日期扣款。

## 项目范围与入口
- 覆盖 5 只指数（宽基 2 + 创业板 1 + 美股 2）；README 表格列出 000688 科创50、399006 创业板指、NDX 纳斯达克100、SPX 标普500
- 环境要求 Python 3.10+，依赖 pandas、akshare、requests、beautifulsoup4、curl_cffi、lxml、duckdb、pyarrow
- 主要入口：report.py（本地报告）、push.py（微信推送）、setup_task.bat（工作日 14:00 定时任务）、backtest_trade_signals.py（买卖口径回测）
- 微信推送用 Server酱，密钥配置在 push.env 的 SERVERCHAN_SENDKEY

## 数据源与同步
- 完整数据源清单见 DATA_SOURCES.md；URL 注册表见 data_sources.py（中证、东财、FRED、新浪等）
- sync_data_cache.py 拉取六只指数及估值所需历史数据到 cache/，支持 --check-local 检查与 FUND_OFFLINE 只读本地缓存模式
- sync_market_duckdb.py 负责 DuckDB 数据同步；scripts/validate_data_baostock.py 做数据源交叉验证（baostock/国债/ETF/美股 PE）
- 美股估值：指数价格取 FRED + akshare 新浪美股指数，10Y 美债取 FRED DGS10 + akshare 备用

## 估值与回测架构
- PE/PB 分位窗口约 10 年（2520 交易日）；买入侧用近 252 交易日价格位置过滤
- 美股用 Forward PE，配 PEG 回退逻辑（显式配置→隐含增速→5 年历史增速→兜底 NDX 19%）
- VectorBT 向量化回测用独立 .venv-vectorbt，固定 vectorbt==0.28.5，结果输出到 output/vectorbt/
- 本地 Parquet 数据湖合并 StockDB 日 K/估值与 RQAlpha bundle 的交易日历、涨跌停、分红送转等元数据，不依赖 market.duckdb

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "程序",
  "name": "fund",
  "source_extraction_id": "dd4453932a004efb8cc0c85f798c46ba",
  "version": 1,
  "memory_type": "entities"
}
-->
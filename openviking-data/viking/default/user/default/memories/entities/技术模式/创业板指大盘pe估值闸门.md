# 创业板指大盘PE估值闸门
创业板指买入此前只看自身 PEG 和自身价格；现新增「大盘绝对估值」一票否决：仅当 000906 中证全指 PE 分位 ≤60%（gate60）时允许买入，防个股/板块独跌导致的误买。

## 闸门规则
- 采纳 gate60：000906 中证全指 PE 分位 ≤60% 才买，否则否决；大盘估值分位缺失时按否决处理
- 逻辑：创业板跌但大盘仍贵视为内部结构问题、不买；两者都便宜才是系统性底部、胜率更高
- 阈值通过闸门开关控制，阈值 ≤0 视为闸门关闭、分位列仍生成但不否决
- 原提案为沪深300 PE 分位 ≤60%/70%；repo 无沪深300 (000300) 数据，改用 000906 中证全指（标注「全市场 PE」）代理万得全A/沪深300
- 大盘 PE 分位由 000906 的 rolling_pe 经仓库 rolling_percentile_series 按日期拼接

## 落地实现
- 2026-12-06 按 approved v3 计划完成并落地代码，4 文件改动，本地 commit c3ff246、未推送；chain_id=创业板指大盘PE闸门落地，hop=1，链路终止无 hop2
- config/cyb.py:24 新增 CYB_BUY_MARKET_PE_PCT_MAX=60.0（≤0 关闸），并保留 CYB_BUY_LOW_LOOKBACK_DAYS 90→30（属已验证状态）
- cyb_data.py:4 补模块级 import numpy as np（原 np 仅函数内 import，helper 用 np.nan 会 NameError；交接文档待办①未提及，据实补齐）；:289 新增 000906 分位 helper；:344 attach_percentiles 接入且列无条件生成；:412 快照加 market_pe_percentile 字段
- cyb_signal.py:115 加大盘判定（阈值≤0 关闸/缺值-NaN-超标否决）+ criterion，并硬与进 is_buy
- backtest_trade_signals.py:317 回测行字典加 market_pe_percentile 字段

## 验证与收尾
- A/B 用 env 覆盖 + TEMP 脚本 + signal_backtest_overlay.py 运行时 monkeypatch（不改 repo 文件），三条通过标准：fwdGap6 提升、XIRR ≥ 基线−0.5pp、折价率 ≥ 基线−1pp
- py_compile 通过；定向用例 22 项全过（59/60 放行、61/None/NaN 否决、env=0/负数关闸、criterion 口径；关闸时 applicable=False 的 criterion 被过滤、不在展示列表属正确行为）
- 全量回测四指标与 A/B gate60 精确一致：买入 762 / XIRR +13.8% / 折价率 20.3567 / fwdGap6 +3.7576
- TEMP 产物（含 A/B 脚本）与回测日志已删；预存 dirty 两项（_review.json、docs/backtest_validation.md）非本任务、未纳入提交
- 与交接文档冲突一处：文档待办①未提 numpy import，实测必须补；所属项目：投资推送；来源会话：2026-12-06

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "创业板指大盘PE估值闸门",
  "source_extraction_id": "6c32a7a3432948b2a2118f028dd8ff8a",
  "version": 2,
  "memory_type": "entities"
}
-->
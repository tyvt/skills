# Summary
On 2026-12-07, the trade_inception_present regeneration finished without errors: a 2015-01-01-to-2026-12-04 backtest using fixed benchmark amounts, sensitivity 10, and 0.5-2x scaling was saved to D:\repository\fund\output\backtest\trade_inception_present.md, the line-chart HTML to D:\repository\fund\output\backtest\trade_inception_present.html, the daily advice panel was refreshed, and real-time quotes were fetched for 000688, 000922, 399006, 930955, H30269, NDX, and SPX. The run reported 8,581 buys, 4 sells, 653,513 invested, and +89.5% total return.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: C:\Users\Administrator\AppData\Local\Temp\fund-regen-20261207.log (Lines 1-44 of 44) ===
[Notice: revision=4c35d98c3e42ca94688032a481721d4c5a61107f33bc76b44d31213974eab978; bytes=3634.]
1 |
2 | === 2015-01-01 至 最新 分指数买卖回测 （固定基准金额 + 涨跌缩放（敏感度 10，0.5–2×）：000688 **50**；000922 **50**；399006 **50**；930955 **50**；H30269 **50**；NDX **50**；SPX **50**，截至 2026-12-04） ===
3 | 指数             代码       策略          买入    卖出       投入       收益     夏普       回撤
4 | ----------------------------------------------------------------------------------------
5 | 中证红利低波动        H30269   仅买        1861     0   165953  +102.0%   0.40   -15.0%
6 | 中证红利           000922   仅买        2046     0   180729   +76.4%   0.40   -37.7%
7 | 红利低波100        930955   仅买        1763     0   133590   +63.3%   0.39   -12.8%
8 | 科创50           000688   买卖         320     2    25184   +56.3%   0.17   -46.2%
9 | 创业板指           399006   买卖         762     2    51059   +41.6%   0.18   -48.2%
10 | 纳斯达克100        NDX      买卖        1005     0    54877  +190.5%   0.71   -25.5%
11 | 标普500          SPX      买卖         824     0    42121  +126.7%   0.60   -29.6%
12 | ----------------------------------------------------------------------------------------
13 | 合计             —        —         8581     4   653513   +89.5%      —        —
14 | ----------------------------------------------------------------------------------------
15 | 指数             代码            XIRR
16 | ----------------------------------------------------------------------------------------
17 | 中证红利低波动        H30269      +10.0%
18 | 中证红利           000922       +8.1%
19 | 红利低波100        930955       +8.8%
20 | 科创50           000688      +15.8%
21 | 创业板指           399006       +8.2%
22 | 纳斯达克100        NDX         +18.6%
23 | 标普500          SPX         +13.7%
24 | ----------------------------------------------------------------------------------------
25 |
26 | 回测结果已保存: D:\\repository\\fund\\output\\backtest\\trade_inception_present.md
27 | 折线图已保存: D:\\repository\\fund\\output\\backtest\\trade_inception_present.html
28 | 实时行情已获取: 000688、000922、399006、930955、H30269、NDX、SPX（7 只）
29 | 正在拉取 创业板指 (399006) ...
30 | 正在拉取 纳斯达克100 (NDX) ...
31 | 正在拉取 标普500 (SPX) ...
32 | 正在拉取 科创50 (000688) ...
33 | 正在拉取 中证红利低波动 (H30269) ...
34 | 正在拉取 中证红利 (000922) ...
35 | 正在拉取 红利低波100 (930955) ...
36 | 中证红利低波动 (H30269) 就绪 | 数据截至 2026-12-04 | 历史 2013-12-05 至 2026-12-04（3163 个交易日） | 实时 11,346.98 +0.05% 20261207113603
37 | 科创50 (000688) 就绪 | 数据截至 2026-12-04 | 历史 2020-07-23 至 2026-12-04（1546 个交易日） | 实时 1,352.65 -0.62% 20261207113600
38 | 中证红利 (000922) 就绪 | 数据截至 2026-12-04 | 历史 2011-06-28 至 2026-12-04（3686 个交易日） | 实时 5,476.68 +0.81% 20261207113603
39 | 红利低波100 (930955) 就绪 | 数据截至 2026-12-04 | 历史 2017-05-05 至 2026-12-04（2330 个交易日） | 实时 11,875.13 +1.15% 20261207113603
40 | 创业板指 (399006) 就绪 | 数据截至 2026-12-04 | 历史 2010-06-30 至 2026-12-04（3992 个交易日） | 实时 2,318.08 -1.53% 20261207113515
41 | 纳斯达克100 (NDX) 就绪 | 数据截至 2026-12-04 | 历史 2010-01-04 至 2026-12-04（4258 个交易日） | 实时 26,895.39 -2.59% 2026-12-04 17:15:59
42 | 标普500 (SPX) 就绪 | 数据截至 2026-12-04 | 历史 2013-01-02 至 2026-12-04（3504 个交易日） | 实时 7,297.07 -1.47% 2026-12-04 16:45:25
43 |
44 | 已自动刷新当日建议面板：D:\\repository\\fund\\output\\backtest\\trade_inception_present.html
[Notice: 3 rendered line(s) use reversible escapes; ops_edit_file matches oldText as raw bytes first, then as this displayed form decoded.]
[Notice: 44 items displayed; complete=true; TruncatedBy: none; nextOffset=45; omitted=0; matched=44; failed=0.]

<!-- MEMORY_FIELDS
{
  "event_name": "trade_backtest_regenerated",
  "goal": "Confirm regeneration outputs",
  "summary": "On 2026-12-07, the trade_inception_present regeneration finished without errors: a 2015-01-01-to-2026-12-04 backtest using fixed benchmark amounts, sensitivity 10, and 0.5-2x scaling was saved to D:\\repository\\fund\\output\\backtest\\trade_inception_present.md, the line-chart HTML to D:\\repository\\fund\\output\\backtest\\trade_inception_present.html, the daily advice panel was refreshed, and real-time quotes were fetched for 000688, 000922, 399006, 930955, H30269, NDX, and SPX. The run reported 8,581 buys, 4 sells, 653,513 invested, and +89.5% total return.",
  "ranges": "0-24",
  "source_extraction_id": "509404e12684423c9e4494444db8691b",
  "version": 1,
  "memory_type": "events"
}
-->
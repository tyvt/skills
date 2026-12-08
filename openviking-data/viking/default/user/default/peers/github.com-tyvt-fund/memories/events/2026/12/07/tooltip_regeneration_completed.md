# Summary
On 2026-12-07, the assistant fully regenerated `trade_inception_present.html` with `python backtest.py --mode trade`; the job completed successfully with backtest data through 2026-12-04, and the generated HTML contained the CSS hover rule and `data-tip` template.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: Confirmed stale: no `cond-info:hover::after` rule and no `data-tip` in the HTML — so regeneration is genuinely needed. Kicking it off in the background.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
started background job bash-bbc04ed6770841d1 ("Full regeneration of backtest HTML with new CSS tooltip")
...
**user [peer=github.com-tyvt-fund]**: === 2015-01-01 至 最新 分指数买卖回测 （固定基准金额 + 涨跌缩放（敏感度 10，0.5–2×）：000688 **50**；000922 **50**；399006 **50**；930955 **50**；H30269 **50**；NDX **50**；SPX **50**，截至 2026-12-04） ===
指数             代码       策略          买入    卖出       投入       收益     夏普       回撤
----------------------------------------------------------------------------------------
中证红利低波动        H30269   仅买        1861     0   165953  +102.0%   0.40   -15.0%
中证红利           000922   仅买        2046     0   180729   +76.4%   0.40   -37.7%
红利低波100        930955   仅买        1763     0   133590   +63.3%   0.39   -12.8%
科创50           000688   买卖         320     2    25184   +56.3%   0.17   -46.2%
创业板指           399006   买卖         762     2    51059   +41.6%   0.18   -48.2%
纳斯达克100        NDX      买卖        1005     0    54877  +190.5%   0.71   -25.5%
标普500          SPX      买卖         824     0    42121  +126.7%   0.60   -29.6%
----------------------------------------------------------------------------------------
合计             —        —         8581     4   653513   +89.5%      —        —
----------------------------------------------------------------------------------------
指数             代码            XIRR
----------------------------------------------------------------------------------------
中证红利低波动        H30269      +10.0%
中证红利           000922       +8.1%
红利低波100        930955       +8.8%
科创50           000688      +15.8%
创业板指           399006       +8.2%
纳斯达克100        NDX         +18.6%
标普500          SPX         +13.7%
----------------------------------------------------------------------------------------

回测结果已保存: D:\repository\fund\output\backtest\trade_inception_present.md
折线图已保存: D:\repository\fund\output\backtest\trade_inception_present.html
实时行情已获取: 000688、000922、399006、930955、H30269、NDX、SPX（7 只）
正在拉取 创业板指 (399006) ...
正在拉取 标普500 (SPX) ...
正在拉取 纳斯达克100 (NDX) ...
正在拉取 中证红利低波动 (H30269) ...
正在拉取 科创50 (000688) ...
正在拉取 中证红利 (000922) ...
正在拉取 红利低波100 (930955) ...
中证红利低波动 (H30269) 就绪 | 数据截至 2026-12-04 | 历史 2013-12-05 至 2026-12-04（3163 个交易日） | 实时 11,341.04 +0.50% 20261204161444
科创50 (000688) 就绪 | 数据截至 2026-12-04 | 历史 2020-07-23 至 2026-12-04（1546 个交易日） | 实时 1,361.08 -1.60% 20261204161409
中证红利 (000922) 就绪 | 数据截至 2026-12-04 | 历史 2011-06-28 至 2026-12-04（3686 个交易日） | 实时 5,432.61 -0.46% 20261204161449
红利低波100 (930955) 就绪 | 数据截至 2026-12-04 | 历史 2017-05-05 至 2026-12-04（2330 个交易日） | 实时 11,739.67 +0.34% 20261204161444
创业板指 (399006) 就绪 | 数据截至 2026-12-04 | 历史 2010-06-30 至 2026-12-04（3992 个交易日） | 实时 2,354.09 -4.48% 20261204161430
纳斯达克100 (NDX) 就绪 | 数据截至 2026-12-04 | 历史 2010-01-04 至 2026-12-04（4258 个交易日） | 实时 26,895.39 -2.59% 2026-12-04 17:15:59
标普500 (SPX) 就绪 | 数据截至 2026-12-04 | 历史 2013-01-02 至 2026-12-04（3504 个交易日） | 实时 7,297.07 -1.47% 2026-12-04 16:45:25

已自动刷新当日建议面板：D:\repository\fund\output\backtest\trade_inception_present.html
[status: completed, exit code: 0]
...
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
hover rule: 1
cond-info spans: 1
--- data-tip values ---
      1 data-tip="${tip}"

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "tooltip_regeneration_completed",
  "goal": "Record HTML regeneration",
  "summary": "On 2026-12-07, the assistant fully regenerated `trade_inception_present.html` with `python backtest.py --mode trade`; the job completed successfully with backtest data through 2026-12-04, and the generated HTML contained the CSS hover rule and `data-tip` template.",
  "ranges": "65-66,85-106,108",
  "source_extraction_id": "620985e91c96493da70874475b933199",
  "version": 1,
  "memory_type": "events"
}
-->
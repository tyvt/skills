# Summary
On 2026-12-09, background job bash-3da885cb8c6045b6 regenerated the fund backtest outputs for 2015-01-01 through 2026-12-08 and saved trade_inception_present.md and trade_inception_present.html under D:\repository\fund\output\backtest. The report showed 5680 buys, 3 sells, 348,067 invested, and +107.2% total return; XIRRs were +10.1% H30269, +8.4% 000922, +9.6% 930955, +18.3% 000688, +15.2% 399006, +18.2% NDX, and +13.7% SPX.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
started background job bash-3da885cb8c6045b6 ("Regenerate backtest outputs in background")
...
**user [peer=github.com-tyvt-fund]**: === 2015-01-01 至 最新 分指数买卖回测 （固定基准金额 + 涨跌缩放（敏感度 10，0.5–2×） + 双创回撤加码（近252日高点回撤>20%→2倍、>30%→3倍，严格大于）：000688 **50**；000922 **50**；399006 **50**；930955 **50**；H30269 **50**；NDX **50**；SPX **50**，截至 2026-12-08） ===
指数             代码       策略          买入    卖出       投入       收益     夏普       回撤
----------------------------------------------------------------------------------------
中证红利低波动        H30269   仅买        1049     0    52825  +107.1%   0.40   -27.8%
中证红利           000922   仅买        1148     0    57803   +84.2%   0.32   -27.1%
红利低波100        930955   仅买         660     0    33305   +81.8%   0.41   -21.2%
科创50           000688   买卖         320     1    39302   +68.3%   0.18   -48.5%
创业板指           399006   买卖         673     2    73332   +90.8%   0.65   -26.2%
纳斯达克100        NDX      买卖        1006     0    50300  +189.8%   0.71   -35.6%
标普500          SPX      买卖         824     0    41200  +125.9%   0.60   -33.9%
----------------------------------------------------------------------------------------
合计             —        —         5680     3   348067  +107.2%      —        —
----------------------------------------------------------------------------------------
指数             代码            XIRR
----------------------------------------------------------------------------------------
中证红利低波动        H30269      +10.1%
中证红利           000922       +8.4%
红利低波100        930955       +9.6%
科创50           000688      +18.3%
创业板指           399006      +15.2%
纳斯达克100        NDX         +18.2%
标普500          SPX         +13.7%
----------------------------------------------------------------------------------------

回测结果已保存: D:\repository\fund\output\backtest\trade_inception_present.md
折线图已保存: D:\repository\fund\output\backtest\trade_inception_present.html
[status: completed, exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "backtest_outputs_regenerated",
  "goal": "Regenerate backtest outputs",
  "summary": "On 2026-12-09, background job bash-3da885cb8c6045b6 regenerated the fund backtest outputs for 2015-01-01 through 2026-12-08 and saved trade_inception_present.md and trade_inception_present.html under D:\\repository\\fund\\output\\backtest. The report showed 5680 buys, 3 sells, 348,067 invested, and +107.2% total return; XIRRs were +10.1% H30269, +8.4% 000922, +9.6% 930955, +18.3% 000688, +15.2% 399006, +18.2% NDX, and +13.7% SPX.",
  "ranges": "1,7-19",
  "source_extraction_id": "e17b22a8d9f845d8b306d5cf106a1842",
  "version": 1,
  "memory_type": "events"
}
-->
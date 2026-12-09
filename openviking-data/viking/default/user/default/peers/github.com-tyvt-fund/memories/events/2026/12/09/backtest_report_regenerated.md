# Summary
On 2026-12-09, the user reported background job `bash-78e932b79ab942ee` regenerating the backtest HTML through watchdog job `fund-dd-html`, which completed at 11:07:06 with exit code 0 after 21s and saved `D:\repository\fund\output\backtest\trade_inception_present.md` and `D:\repository\fund\output\backtest\trade_inception_present.html`. The report covered 2015-01-01 through 2026-12-08 with a fixed benchmark amount of 50 for H30269, 000922, 930955, 000688, 399006, NDX, and SPX. Results: H30269 buy-only had 1049 buys, 0 sells, 52825 invested, +107.1% return, 0.40 Sharpe, -27.8% MDD, +10.1% XIRR; 000922 buy-only had 1148 buys, 0 sells, 57803 invested, +84.2% return, 0.32 Sharpe, -27.1% MDD, +8.4% XIRR; 930955 buy-only had 660 buys, 0 sells, 33305 invested, +81.8% return, 0.41 Sharpe, -21.2% MDD, +9.6% XIRR; 000688 buy/sell had 320 buys, 1 sell, 39302 invested, +68.3% return, 0.18 Sharpe, -48.5% MDD, +18.3% XIRR; 399006 buy/sell had 764 buys, 2 sells, 80625 invested, +87.3% return, 0.52 Sharpe, -35.8% MDD, +14.6% XIRR; NDX buy/sell had 1006 buys, 0 sells, 54935 invested, +185.6% return, 0.71 Sharpe, -35.6% MDD, +18.3% XIRR; SPX buy/sell had 824 buys, 0 sells, 42121 invested, +126.7% return, 0.60 Sharpe, -33.9% MDD, +13.7% XIRR; combined totals were 5771 buys, 3 sells, 360916 invested, and +106.7% return. MDD values changed, and no before/after git diff was available.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
started background job bash-78e932b79ab942ee ("Regenerate backtest HTML with watchdog in background")
...
**assistant [peer=github.com-tyvt-fund]**: The HTML regeneration finished. Let me collect it and fix the JS harness variable collision.
**user [peer=github.com-tyvt-fund]**: [watchdog] fund-dd-html started at 2026-12-09T11:06:45.3192672+08:00 (pid=37560, log=C:\Users\Administrator\AppData\Local\Temp\fund-dd-html.log)
[watchdog 11:07:05] fund-dd-html running 20s

=== 2015-01-01 至 最新 分指数买卖回测 （固定基准金额 + 涨跌缩放（敏感度 10，0.5–2×） + 双创回撤加码（近252日高点回撤>20%→2倍、>30%→3倍，严格大于）：000688 **50**；000922 **50**；399006 **50**；930955 **50**；H30269 **50**；NDX **50**；SPX **50**，截至 2026-12-08） ===
指数             代码       策略          买入    卖出       投入       收益     夏普       回撤
----------------------------------------------------------------------------------------
中证红利低波动        H30269   仅买        1049     0    52825  +107.1%   0.40   -27.8%
中证红利           000922   仅买        1148     0    57803   +84.2%   0.32   -27.1%
红利低波100        930955   仅买         660     0    33305   +81.8%   0.41   -21.2%
科创50           000688   买卖         320     1    39302   +68.3%   0.18   -48.5%
创业板指           399006   买卖         764     2    80625   +87.3%   0.52   -35.8%
纳斯达克100        NDX      买卖        1006     0    54935  +185.6%   0.71   -35.6%
标普500          SPX      买卖         824     0    42121  +126.7%   0.60   -33.9%
----------------------------------------------------------------------------------------
合计             —        —         5771     3   360916  +106.7%      —        —
----------------------------------------------------------------------------------------
指数             代码            XIRR
----------------------------------------------------------------------------------------
中证红利低波动        H30269      +10.1%
中证红利           000922       +8.4%
红利低波100        930955       +9.6%
科创50           000688      +18.3%
创业板指           399006      +14.6%
纳斯达克100        NDX         +18.3%
标普500          SPX         +13.7%
----------------------------------------------------------------------------------------

回测结果已保存: D:\repository\fund\output\backtest\trade_inception_present.md
折线图已保存: D:\repository\fund\output\backtest\trade_inception_present.html
[watchdog 11:07:06] fund-dd-html done exitCode=0 elapsed=21s
[status: completed, exit code: 0]
**user [peer=github.com-tyvt-fund]**: The file C:\Users\Administrator\AppData\Local\Temp\extract_dd_js.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: MDD values changed in the regenerated report. Let me verify the JS numerically and compare before/after via git diff.
...
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
--- status ---
--- ignored? ---
.gitignore:33:output/	output/backtest/trade_inception_present.md
--- prev MDD in git HEAD ---

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "backtest_report_regenerated",
  "goal": "Regenerate report",
  "summary": "On 2026-12-09, the user reported background job `bash-78e932b79ab942ee` regenerating the backtest HTML through watchdog job `fund-dd-html`, which completed at 11:07:06 with exit code 0 after 21s and saved `D:\\repository\\fund\\output\\backtest\\trade_inception_present.md` and `D:\\repository\\fund\\output\\backtest\\trade_inception_present.html`. The report covered 2015-01-01 through 2026-12-08 with a fixed benchmark amount of 50 for H30269, 000922, 930955, 000688, 399006, NDX, and SPX. Results: H30269 buy-only had 1049 buys, 0 sells, 52825 invested, +107.1% return, 0.40 Sharpe, -27.8% MDD, +10.1% XIRR; 000922 buy-only had 1148 buys, 0 sells, 57803 invested, +84.2% return, 0.32 Sharpe, -27.1% MDD, +8.4% XIRR; 930955 buy-only had 660 buys, 0 sells, 33305 invested, +81.8% return, 0.41 Sharpe, -21.2% MDD, +9.6% XIRR; 000688 buy/sell had 320 buys, 1 sell, 39302 invested, +68.3% return, 0.18 Sharpe, -48.5% MDD, +18.3% XIRR; 399006 buy/sell had 764 buys, 2 sells, 80625 invested, +87.3% return, 0.52 Sharpe, -35.8% MDD, +14.6% XIRR; NDX buy/sell had 1006 buys, 0 sells, 54935 invested, +185.6% return, 0.71 Sharpe, -35.6% MDD, +18.3% XIRR; SPX buy/sell had 824 buys, 0 sells, 42121 invested, +126.7% return, 0.60 Sharpe, -33.9% MDD, +13.7% XIRR; combined totals were 5771 buys, 3 sells, 360916 invested, and +106.7% return. MDD values changed, and no before/after git diff was available.",
  "ranges": "52,84-100,112-113",
  "source_extraction_id": "898a4d8ef5bc4a6794aee59b68e8ab2c",
  "version": 1,
  "memory_type": "events"
}
-->
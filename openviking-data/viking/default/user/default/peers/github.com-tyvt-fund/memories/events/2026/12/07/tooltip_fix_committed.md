# Summary
On 2026-12-07, the fix was committed locally as `a01bad9` with message `fix(backtest): 美股建议卡片去重并将 C3 说明改为 CSS hover tooltip`; three task files changed with 30 insertions and 15 deletions, while unrelated untracked `_review.json` and `docs/backtest_validation.md` were excluded.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\_review.json (Lines 1-1 of 1) ===
[Notice: revision=6f26f2a813b8549e189d56f22f2ea7bc0fcc661fa3af63ff4468ec59eb29d0dc; bytes=307.]
1 | {"verified": false, "session_id": "session-5aefd4ad-4cbc-4670-98da-0f8311d9a54c", "run_ts": 1796522129.862556, "paths": ["docs/backtest_validation.md"], "content_sha": "f3b1b3b02cb63cc9117648af1d8b317a593110957e677e6a48d5f48bf62eddde", "reason": "无验证证据，fail-closed", "gaps": ["无验证证据"]}
[Notice: 1 item displayed; complete=true; TruncatedBy: none; nextOffset=2; omitted=0; matched=1; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\docs\backtest_validation.md (Lines 1-30 of 57) ===
[Notice: revision=ceba6b760168a7cf231ff9e860dc103903c175546d44ffd2e3b90c66cfdbed5c; bytes=4045.]
1 | # 回测验证结论（2026-12-05）
2 |
3 | 本文件固化 fund 投资推送项目回测面板九项指标改造后的验证结论。所有数值从 `output/backtest/trade_inception_present.html` 内嵌 `ALL_DATA` 复现，回撤口径与 `backtest_html.py:628-644`（买入转份额、卖出转现金的 NAV 序列）一致。**本文件为纯分析结论，不涉及代码改动**；下次回测或调参前先读本文件，避免重复排查。
4 |
5 | ## 一、6 指数最大回撤 / 回撤持续时间（统一 NAV 口径）
6 |
7 | | 指数 | 代码 | 最大回撤 | 峰值日 | 谷值日 | 回撤持续 | 状态 |
8 | |---|---|---:|---|---|---|---|
9 | | 中证红利低波 | H30269 | -16.15% | 2021-09-13 | 2021-11-05 | 102 日 | 已收复 |
10 | | 中证红利 | 000922 | -18.65% | 2019-04-10 | 2020-02-03 | 288 日 | 已收复 |
11 | | 科创50 | 000688 | -17.98% | 2025-02-26 | 2025-04-07 | 120 日 | 已收复 |
12 | | 创业板指 | 399006 | -20.32% | 2019-04-04 | 2019-06-06 | 171 日 | 已收复 |
13 | | 纳斯达克100 | NDX | -25.80% | 2020-02-19 | 2020-03-16 | 55 日 | 已收复 |
14 | | 标普500 | SPX | -26.79% | 2020-02-19 | 2020-03-23 | 49 日 | 已收复 |
15 |
16 | 口径说明（跨指数对比必须统一）：
17 |
18 | - NAV = 现金 + 份额 × 收盘价；买入金额全额转份额（不计现金），卖出时份额转现金并清零。
19 | - 最大回撤 = NAV 相对历史峰值的最大跌幅；回撤持续 = 峰值日到首次收复日的交易日数，未收复则记峰值日至样本末。
20 | - 不要用「收盘价买入持有」口径或含调仓的策略表口径做跨指数对比。
21 | - 曾出现的 -13.01% / 187 日是脚本把买入现金重复计入 NAV 的 bug 结果，已作废。
22 |
23 | ## 二、系统 vs 普通日定投 vs 一次性买入（同区间、同总投入 XIRR）
24 |
25 | | 指数 | 系统 XIRR | 普通日定投 XIRR | 系统超额 | 一次性买入 XIRR |
26 | |---|---:|---:|---:|---:|
27 | | 中证红利低波 H30269 | 10.63% | 9.32% | +1.31pp | 8.64% |
28 | | 中证红利 000922 | 8.85% | 7.44% | +1.42pp | 8.09% |
29 | | 科创50 000688 | 12.74% | 6.62% | +6.12pp | -1.45% |
30 | | 创业板指 399006 | 13.58% | 1.52% | +12.05pp | 4.06% |
[Notice: 30 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=31; omitted=27; matched=57; failed=0.]
...
**assistant [peer=github.com-tyvt-fund]**: `_review.json` and `docs/backtest_validation.md` are untracked leftovers from a previous session (different session_id, dated 2026-12-05) — not part of this task, so I'll leave them out of the commit. Let me run the worktree snapshot.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
# D:\repository\fund
D:/repository/fund | master | dirty=5 | 683be53a71ac

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: On `master`, single worktree (not detached). Checking ahead/behind before commit via the wrapper script.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
ahead=0 behind=0 upstream=origin/master raw=0	0

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: In sync (`ahead=0 behind=0`). Committing only the 3 task files.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
[master a01bad9] fix(backtest): 美股建议卡片去重并将 C3 说明改为 CSS hover tooltip
 3 files changed, 30 insertions(+), 15 deletions(-)
[stderr]
warning: in the working copy of 'tests/test_us_trend_fuse_dca.py', LF will be replaced by CRLF the next time Git touches it

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "tooltip_fix_committed",
  "goal": "Commit tooltip fix",
  "summary": "On 2026-12-07, the fix was committed locally as `a01bad9` with message `fix(backtest): 美股建议卡片去重并将 C3 说明改为 CSS hover tooltip`; three task files changed with 30 insertions and 15 deletions, while unrelated untracked `_review.json` and `docs/backtest_validation.md` were excluded.",
  "ranges": "71-90,97-103",
  "source_extraction_id": "27f6f35e0acb47dfa160a69ed05fb86d",
  "version": 1,
  "memory_type": "events"
}
-->
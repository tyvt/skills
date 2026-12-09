# Summary
On 2026-12-09, after the user verified that the fund chart tooltip showed the drawdown multiplier only inside the 回撤加码 detail row as "当前 N倍" with no standalone 倍投 line, the fix was committed as d4823b1 with message "fix(backtest): 去除 tooltip 中与回撤加码明细重复的独立倍投行" and pushed to origin/master.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"verify-confirm","selected":["验证通过，提交并推送"]}]}
...
**assistant [peer=github.com-tyvt-fund]**: Diff is clean. Committing and pushing.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
[master d4823b1] fix(backtest): 去除 tooltip 中与回撤加码明细重复的独立倍投行
 2 files changed, 4 insertions(+), 11 deletions(-)
=== push ===
To https://github.com/tyvt/fund
   a4d9eaa..d4823b1  master -> master
=== verify ===
d4823b1 fix(backtest): 去除 tooltip 中与回撤加码明细重复的独立倍投行

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "tooltip_fix_committed",
  "goal": "Commit and push tooltip fix",
  "summary": "On 2026-12-09, after the user verified that the fund chart tooltip showed the drawdown multiplier only inside the 回撤加码 detail row as \"当前 N倍\" with no standalone 倍投 line, the fix was committed as d4823b1 with message \"fix(backtest): 去除 tooltip 中与回撤加码明细重复的独立倍投行\" and pushed to origin/master.",
  "ranges": "51,77-80",
  "source_extraction_id": "df83d3b6b0e8439f91913b4e3a119540",
  "version": 1,
  "memory_type": "events"
}
-->
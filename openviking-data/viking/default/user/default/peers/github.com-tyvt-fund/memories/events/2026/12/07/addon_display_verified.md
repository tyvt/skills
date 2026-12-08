# Summary
On 2026-12-07, a static verification page generated from production build_advice_by_code confirmed the expected drawdown add-on row display behavior in the fund backtest daily advice cards. In three scenarios: a non-buy signal (spread 19.9%, drawdown 25%) showed Watch with zero drawdown add-on rows; a buy signal at 1x (spread 45%, drawdown 5%) showed one drawdown add-on row marked failed; a buy signal at 3x (spread 45%, drawdown 25%) showed one drawdown add-on row marked passed. The drawdown add-on rule is drawdown >20% gives 3x and >10% gives 2x.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
written: C:\Users\Administrator\AppData\Local\Temp\addon-verify-static.html
SCENARIO_A | 回撤加码行数= 0 | passed= []
SCENARIO_B | 回撤加码行数= 1 | passed= [False]
SCENARIO_C | 回撤加码行数= 1 | passed= [True]

[exit code: 0]
...
**user [peer=github.com-tyvt-fund]**: ...✓ 回撤加码行显示口径 · 三场景验证
  file:///C:/Users/Administrator/AppData/Local/Temp/addon-verify-static.html
---SNAPSHOT---
- heading "回撤加码行显示口径修正 · 三场景验证" [level=1, ref=e1]
- paragraph
  - StaticText "数据由生产函数 build_advice_by_code() 生成；卡片模板与生产 renderAdviceCard 一致；黄底高亮=回撤加码行"
- heading "非买入信号（spread 19.9%，回撤25%）" [level=2, ref=e2]
- article
  - StaticText "非买入信号（spread 19.9%，回撤25%）"
  - StaticText "观望"
  - list
    - listitem [level=1]
      - StaticText "✗"
      - StaticText "利差分位"
      - StaticText "19.9%（需≥20%）"
    - listitem [level=1]
      - StaticText "✓"
      - StaticText "PE 分位"
      - StaticText "30.0%（需≤90%）"
- heading "买入信号 · 1倍（spread 45%，回撤5%）" [level=2, ref=e3]
- article
  - StaticText "买入信号 · 1倍（spread 45%，回撤5%）"
  - StaticText "买入"
  - list
    - listitem [level=1]
      - StaticText "✓"
      - StaticText "利差分位"
      - StaticText "45.0%（需≥20%）"
    - listitem [level=1]
      - StaticText "✓"
      - StaticText "PE 分位"
      - StaticText "30.0%（需≤90%）"
    - listitem [level=1]
      - StaticText "✗"
      - StaticText "回撤加码"
      - StaticText "回撤>20%→3倍、回撤>10%→2倍；当前 1倍"
- heading "买入信号 · 3倍（spread 45%，回撤25%）" [level=2, ref=e4]
- article
  - StaticText "买入信号 · 3倍（spread 45%，回撤25%）"
  - StaticText "买入"
  - list
    - listitem [level=1]
      - StaticText "✓"
      - StaticText "利差分位"
      - StaticText "45.0%（需≥20%）"
    - listitem [level=1]
      - StaticText "✓"
      - StaticText "PE 分位"
      - StaticText "30.0%（需≤90%）"
    - listitem [level=1]
      - StaticText "✓"
      - StaticText "回撤加码"
      - StaticText "回撤>20%→3倍、回撤>10%→2倍；当前 3倍"

[still running after 120000ms;...

<!-- MEMORY_FIELDS
{
  "event_name": "addon_display_verified",
  "goal": "Verify drawdown add-on display",
  "summary": "On 2026-12-07, a static verification page generated from production build_advice_by_code confirmed the expected drawdown add-on row display behavior in the fund backtest daily advice cards. In three scenarios: a non-buy signal (spread 19.9%, drawdown 25%) showed Watch with zero drawdown add-on rows; a buy signal at 1x (spread 45%, drawdown 5%) showed one drawdown add-on row marked failed; a buy signal at 3x (spread 45%, drawdown 25%) showed one drawdown add-on row marked passed. The drawdown add-on rule is drawdown >20% gives 3x and >10% gives 2x.",
  "ranges": "30-31,96-109",
  "source_extraction_id": "c66383f1e4a240ada47d51877c4a605e",
  "version": 1,
  "memory_type": "events"
}
-->
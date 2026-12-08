# Tencent Timestamp Display Fix
The fund advice panel's Tencent timestamp display fix converts 14-digit A-share feed values into readable times while preserving hyphenated US timestamps.

## Parsing Details
- The timestamp source is Tencent feed field 30: parsed.time = fields[30] in backtest_html.py:906/:966; hop6 still saw time: fields[30] || ''.
- The generated HTML used regex (\d{4})... at product :563 and concatenation at :564 to produce YYYY-MM-DD HH:MM:SS; product :653 had setInterval(liveRefresh, 5000), three lines later than older documentation.
- On 2026-12-07, web/advice_engine.js parseTencentLine in regenerated HTML extracted the payload from the Tencent line, split it on '~', parsed price, previous price, change percentage, and rawTime from field 30.
- The 2026-12-07 logic converts 14-digit A-share YYYYMMDDHHMMSS values to readable YYYY-MM-DD HH:MM:SS and leaves hyphenated US timestamps unchanged.

## Regeneration And Verification
- On 2026-12-07, python backtest.py -m trade was required because push.py only replaced the daily_block and did not re-inline JS; full trade backtest job bash-98f9f507e3294b99 completed exit 0 and auto-refreshed D:\repository\fund\output\backtest\trade_inception_present.html.
- The regenerated HTML had NEW_LOGIC_IN_HTML True and git status showed M web/advice_engine.js; HTML output under output/ was gitignored.
- Browser checks on 2026-12-07 showed A-share 930955 at 2026-12-07 14:15:33 and later 2026-12-07 14:17:48 in a valid 1256x886 screenshot, while NDX stayed 2026-12-04 17:15:59; the user confirmed verification passed.
- The verification screenshot C:/Users/Administrator/AppData/Local/Temp/tsfix-930955-20261207-141804.png (1256x886, 100250 bytes) was presented, self-checked, and then removed; no temp residue remained.

## Commit State
- On 2026-12-07 only web/advice_engine.js was committed and pushed to master as 0e2e0d4, full SHA 0e2e0d4f59aca8fa6c7a1c86564c32c8d54a7f3d; local and remote SHAs matched.
- Unrelated dirty files were excluded, including .cursor/rules deletions, a .plan deletion, and _review.json.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "technical_pattern",
  "name": "timestamp_display_fix",
  "source_extraction_id": "917472e9af4e4a3d9810e5f923349ae1",
  "version": 1,
  "memory_type": "entities"
}
-->
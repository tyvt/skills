# Fund chart tooltip date point addon handoff（记录）
This entity records the fund repository chart tooltip date-point multiplier change handoff at 2026-12-09, including implementation, verification, next-hop scheduling, and pending closeout.

## Chain State
- chain_id=fund-chart-tooltip-date-point-addon; hop=1/maxHops=10; P0 hard handoff executed after equivalent cost reached 1.01M>1.00M, session stopped at a clean step boundary.
- Handoff doc `D:/plan/fund/HANDOFF-CHAIN-fund-chart-tooltip-date-point-addon-hop1-20261209-1001.md` (9 sections); new session reads §9 first, reports goal/todos first, does not rerun completed items, and treats the document as authoritative on conflicts.
- Continue rule: if §4 unfinished and cost ceiling is hit again, continue to hop=2; if §4 empty or hop>=10, report chain termination and do not schedule.
- Next hop scheduled `schedule-10ce4daa-7f4c-402b-9f76-e782a9532fad` (title "接续图表tooltip日期点位倍投改动（成本交接·hop1/10）", RRULE FREQ=DAILY COUNT=1, DTSTART Asia/Shanghai 2026-12-09T10:02:03), target=new_once to session `session-f67bf05a-7e7d-4ea3-83ac-7c5c0bbe2cec`, cwd=`D:\repository\fund`, agentPreset=standard, status=active.

## Goal and Implementation
- Goal: add date+point into tooltip; remove decimal "建议倍数"; 双创 (399006/000688) show "倍投 2倍/3倍" only when drawdown >20%/30%; 红利 and 美股 have no multiplier logic.
- Code fully landed and verified but NOT committed.

## Verification Evidence
- `py_compile` OK; `node --check` OK; `pytest` 23 passed; `backtest.py -m trade` EXIT=0 regenerated HTML (13.35MB, grep found new fields, old decimal rows 0).
- Browser eval: tooltip text contains 日期/点位; NDX has no multiplier row; 创业板 0.9% drawdown day has no multiplier row; all match the spec.

## Pending Todos
- Frontend verification gate: hover a 双创 drawdown>20% buy day and screenshot to confirm "倍投 2倍/3倍" appears; screenshot 红利/美股 to confirm no multiplier.
- Screenshot self-check → present + inline in body → user confirmation; only then commit/push this chain's 4 files (14 unrelated dirty files excluded; no Zentao writeback).
- Clean `$TEMP` probe/log artifacts; background task `bash-17d3404d48ea4dde` (open blank page) ended normally with no action needed.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "date_point_addon",
  "source_extraction_id": "f9abf480448b43f8b20c9ed118fe428e",
  "version": 1,
  "memory_type": "entities"
}
-->
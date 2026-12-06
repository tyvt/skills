# Session Handoff
DSH session handoff is the P0 workflow for moving unfinished work from a cost-capped or explicitly handed-off session to a scheduled next hop.

## Triggers
- P0 cost ceilings caused immediate handoff/stop on 2026-11-30 at 1.10M>1.00M, 2026-12-02 禅道7177 hop1 at 1.00M, 2026-12-04 物业手持B端相对路径线上排查 hop1 at 1.09M>1.00M, and 2026-12-05 引入980092自由现金流指数并纳入回测面板 hop1 at 1.00M mid-frontend verification.
- Handoff allowed only pre-implementation: the plan may be approved, but business code must remain unchanged.
- 2026-12-01 禅道7120 hop19 hit 151k>150k, handed off per chain-doc §9 step3, then stopped.
- 2026-12-02 another session hit 151k>150k with §4 non-empty, stopped at a step boundary, wrote the handoff document, and scheduled hop22 target=new_once.
- 2026-12-03 Dota2HelperGui hop6 handed off due explicit user agreement ("可以交接任务做"), not cost, still using 9-section doc and target=new_once.

## Procedure
- Load the session-handoff skill and read requirements.
- Backfill frontmatter with approved_sha256, status: approved, human_confirmed: true before the next hop's plan gate.
- Write a 9-section document (example `D:\plan\苏住房G\HANDOFF-CHAIN-bug7097-electrocar-style-hop1-20261130-1146.md`) with chain_id/hop/maxHops, unfinished list, file anchors, verification status, and pitfalls.
- Timestamp, then schedule next hop target=new_once with four-item prompt: document path, read §9, chain metadata, goal.
- 2026-12-05 980092 doc `D:\plan\fund\HANDOFF-CHAIN-引入980092自由现金流指数并纳入回测面板-hop2-20261205-1353.md`: verified CNI official 568 rows cached, --check-local passing, backtest EXIT=0 with 980092 -4.7%, HTML ALL_DATA/dropdown/nine metrics, agent-browser consistent metrics; frontend gate, local-only commit excluding `config/cyb.py`/`docs/backtest_validation.md`, and cleanup remained.

## Scheduling And Verification
- 禅道7177: chain_id=禅道7177图片查看器按钮, hop=1/10, default maxHops. 物业手持B端相对路径线上排查: chain_id=物业手持B端相对路径线上排查, hop=1/10, doc `D:/plan/物业手持B端/HANDOFF-CHAIN-物业手持B端相对路径线上排查-hop1-20261204-1329.md` with 9 complete sections, next hop 13:31:04 target=new_once.
- 引入980092自由现金流指数并纳入回测面板: chain_id=引入980092自由现金流指数并纳入回测面板, hop=1, hop2 scheduled.
- 2026-12-02 next-hop DTSTART used Get-Date +~12s (≤30s); session id began session-cb86a4e3.
- 2026-12-02 P0 top-of-DSH-list check was impossible because no session-list/reorder capability existed; UI ordering could not be verified/corrected, and target=new_once was used.
- 2026-12-04 P0 top requirement was met: new_once session first in schedule_list, DTSTART current +15s (~13:31:04).

## Hop Limits And Continuation
- 2026-12-05 hop2: schedule-39ff381a-6c97-4087-8c5e-77cc391d2031, DTSTART 13:56:13 (+15s), target=new_once, concise four-item prompt, session id beginning session-17c42cf6-.., deliveredAt 13:56:21, status=ended.
- 2026-12-05 no session-list tool, so top-position check was unverified; normal new_once creation/delivery treated as ensuring continuation.
- Skill default maxHops=10 can be overridden; 禅道7120 set no maxHops and no last hop.
- 2026-12-05 current P0 rules/hop1 reminder specified no maxHops; termination depends only on §4 unfinished list being empty.
- 2026-12-05 handoff doc §5 said maxHops=10, but that was old-session metadata; hop2 §4 non-empty and hop<10 meant continue.


<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "session_handoff",
  "source_extraction_id": "a5c9590d7d7d4d0dbf4c8b96d6c5ce8e",
  "version": 8,
  "memory_type": "entities"
}
-->
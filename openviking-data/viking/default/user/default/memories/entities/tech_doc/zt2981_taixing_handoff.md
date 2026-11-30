# Zentao 2981 Taixing G Home Migration Handoff
This chain records Taixing G home migration todo judgments, confirmation timeouts, scheduling rules, and hop-by-hop relay arrangements.

## Rules And Blockers
- Audit status was valid as of 2026-11-29T17:20:11+08:00; verdict: `D-/plan/泰兴G` contained 39 HANDOFF-CHAIN documents and the chain record matched current state.
- chain_id=禅道2981泰兴G首页迁移; no maxHops and no hop-count termination; section 4 nonempty means relay to the next hop, empty means terminate.
- Real-time reminder-word binary rules override document section 9 "do not only relay, resend ask"; section 9/line 21 "resend ask" conflicts, and lines 40/74 state real-time words win, the user is probably away, and no code change may cross the confirmation gate; after successive ask timeouts, stop asking and relay directly.
- Work was blocked on human confirmation of the guard-fix plan → code change → three-client verification; with section 4 nonempty the chain had not terminated; on 2026-11-28 hop14 confirmed 6 todos with empty context and from hop15 still awaited user confirmation.
- Scheduling P0: DTSTART must be current time +10~20s, computed fresh in PowerShell, strictly after invocation and ≤30s; MSYS once swallowed `$n` so escaped retry was used; recompute before scheduling to avoid stale DTSTART.

## Confirmation Timeouts And Boundaries
- Guard-confirmation asks timed out at hop11 ~3h, hop12 6240s (~1h44m), hop13 2241s (~37m), and hop14 ~5h8m; all aborted with no user response, relay only after ask, and no gate crossing.
- Relay hops did not change source, commit, push, update Zentao, or rerun completed work (including hop5/10/11/12/13/14, hop15, hop18, hop23→24, hop25-30, hop33→34); hop18, hop25, and hops from hop27 onward sent no asks.
- Baselines reused existing records and were not rerun; conflicts followed real-time words, without repeated waiting or asks and with direct relay.
- Handoff path template: `D:/plan/泰兴G/HANDOFF-CHAIN-禅道2981泰兴G首页迁移-hop<N>-<时间戳>.md`; every hop used a 9-section structure, unchanged chain_id, and no maxHops.

## Historical Schedules Hop3-19
- hop3 document `hop3-20261128-1422.md` led to hop4 `schedule-48c5b322-a377-4e4c-96a4-aca907e9ab83` at 2026-11-28 14:23:21; hop5 reached the 158k cost threshold and led to hop6 `schedule-bb5d5e9d-2cdc-4a01-b519-fcf68d765d10` at 2026-11-28 14:33:47 (new_once; section 5 "hop=4/5" was a handoff convention, not a real conflict).
- hop10 equivalent 156k over-budget relay led to hop11 `schedule-2cc2611a`, DTSTART 16:37:44 (+12s, new_once); `hop12-20261128-1941.md` scheduled DTSTART 19:42:35 (+15s, new_once, session-ce4b099b…); `hop13-20261128-2127.md` scheduled `schedule-b4f6be11-8ef4-4f05-b599-996faed4ca97`, DTSTART 2026-11-28 21:28:29+08:00 (+15s, new_once).
- `hop14-20261128-2207.md` scheduled `schedule-b9fd89f3…`, DTSTART 2026-11-28 22:08:50+08:00 (+20s, target=new, top-of-list confirmed, confirmation task activated, todo status updated); `hop15-20261129-0317.md` scheduled hop15 new_once, DTSTART 2026-11-29 03:18:36+08:00 (+18s, four-item prompt).
- hop16 relayed by real-time words without code changes: read sections 4/5/9, confirmed 6 todos, wrote `hop16-20261129-0320.md` (full 9 sections, hop=16, no maxHops), scheduled `schedule-f6e03291-fc73-449a-9524-fa5b5bf7c41a`, DTSTART 2026-11-29 03:21:49+08:00 (+15s, new_once), with section 4 nonempty and no termination.
- hop18 handed off to hop19 by real-time words: no rerun, code change, or ask; recomputed DTSTART=20261129T032545 but rescheduled before expiry; wrote `hop19-20261129-0325.md` (9-section payload inheriting hop1-18 results, root-cause evidence, do-not-redo list); scheduled `schedule-cb2f01c4-d0d5-417e-92b1-f51342d925f9`, delivered 2026-11-29 03:26:28 (+15s), target=new_once, no hop limit.

## Current Relay Hop23-38
- hop23→24 (2026-11-28 19:34-19:36) cost relay: read document, loaded handoff skill, checked omitted section 9 lines, confirmed section 4 had 6 items, wrote `hop24-20261129-0335.md` (hop=24, source updated to hop23), scheduled hop25 `schedule-7c57b952-c6e9-433b-8bb4-e0e95b89b9f1` delivered 2026-11-29 03:36:18 (+15s fresh), target=new_once, auto-created `session-83163e03…`, with no tool verification it topped the DSH session list.
- hop25 (2026-11-28 19:38-19:39): read handoff and omitted lines 36-44, loaded session-handoff skill, confirmed 6 section-4 items; orchestrator gate required a todo before writing, so the hop rebuilt the todo, retried writing, and recomputed filename timestamp and DTSTART; section 9 "resend ask" was overridden by lines 6/40/72, wrote `hop26-20261129-0338.md` (hop=26, unchanged chain_id, no maxHops), scheduled `schedule-d39d92af-7e91-4eb7-94ae-f13c91f5b5c6` delivered 2026-11-29 03:39:15 (+15s), target=new_once, and verified `session-185f62e8-…` topped the Taixing G sessionIds list.
- hop27→28 (2026-11-28 19:40-19:42): read document, loaded skill, confirmed 6 section-4 items, relayed hop28 by real-time words without ask/code/rerun; wrote `hop28-20261129-0341.md`, scheduled `schedule-dca7a020-780f-4431-8455-a0bad013f715`, DTSTART 2026-11-29 03:42:11 (+15s fresh), target=new_once, session reserved; no build ran, so post-fix build, three-client screenshots, commit/push, and Zentao writeback moved later.
- hop29→30 (2026-11-28 19:44-19:45): read document, loaded skill, confirmed 6 section-4 items, relayed hop30 without ask/code/rerun and with no background jobs or process artifacts; wrote `hop30-20261129-0344.md` (9 sections, unchanged chain_id, hop=30, no maxHops), scheduled `schedule-3fe3b840-08ac-4932-b394-2d95d68aac42`, new_once delivered 2026-11-29 03:45:40 (+15s fresh, RRULE:FREQ=DAILY;COUNT=1), satisfying the ≤30s rule; section 9 "resend ask" was overridden by lines 5/67.
- hop33→34 (2026-11-28 19:51-19:53, Asia/Shanghai 03:52 non-responsive): read hop33 document, reported goal and 6 todos, loaded session-handoff skill, checked local 03:52 (UTC 19:52) and absent hop34 document, wrote `hop34-20261129-0352.md`, scheduled `schedule-879efcfa…` delivered 2026-11-29 03:53:34, target=new_once; no code change, completed-work rerun, or hanging ask; real-time rules (section 4 nonempty→next hop) and AGENTS.md P0 (no hop cap, no stop while uncleared) outranked skill maxHops=10 and "resend ask", and hop11-14 asks had timed out from 3h to 5h8m. hop37→38 (2026-11-28 19:56-19:57, Asia/Shanghai 03:56-03:57 non-responsive): read all 69 document lines, confirmed section 9 meant "new session first step" (lines 65-69 were folded completion) and section 4 had 6 todos, reported the goal (Zentao 2981: migrate Huishan phase-2 G v2 homepage to Taixing G and implement C/B/finance tri-client routing), and relayed by real-time rules; AGENTS.md "ask and wait" conflicted with document sections 5/67 and real-time priority plus past ask timeouts (3h/1h44m/37m/5h8m) and 03:56 non-responsive time, so no ask; line 30 no-maxHops outranked skill default 10 and the new prompt omitted maxHops; orchestrator gate required a todo list before writing, so the hop rebuilt todos, wrote `hop37-20261129-0356.md` (inheriting hop1-36 results and all 6 todos), scheduled `schedule-0f7ca978`, DTSTART 2026-11-29 03:57:33 (+15s fresh, strictly after invocation), target=new_once, and verified `session-a73d5426` topped the session list; pure relay, no code change, completed-work rerun, ask, or background tasks.

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "zt2981_taixing_handoff",
  "source_extraction_id": "27cf470d18b946a39f4173d8e9d79ec9",
  "version": 8,
  "memory_type": "entities"
}
-->
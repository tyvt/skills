# session handoff（记录）
DSH P0 workflow: when cost is nearly exhausted or the user requests handoff, record unfinished state in a local document and schedule a new session; handoff only, without doing the new session's work.

## Triggers And Boundaries
- Use handoff-policy.mjs shouldHandoff() for exact determination; triggers include cost-meter equivalent cost over threshold, single-step uncachedInputTokens>10k as "very high", reasoning-watchdog continuous pure reasoning, steps>=150 or uncachedInputTokens/steps>10k, and explicit requests to handoff, change sessions, report cost exceeded, or start a new session.
- Context pressure is not a trigger: 1301 sessions with pressure >60% triggered 0 times and the maximum was 51%.
- Handoff only at step boundaries; do not hand off during commit, build, tests, an open frontend validation gate with screenshot/user confirmation pending, an ask wait, or before a tool return; finish the atomic action first.
- The frontend gate applies only to UI/page/interaction work in a verifiable state; pure analysis or planning with no artifact can hand off if section 7 records validation status and failure reason, and unverified status does not block handoff.
- One session hands off once; do not create a duplicate schedule; if section 4 is nonempty and the task is unfinished, continue the chain even after plan approval or committed implementation. Default maxHops=10 comes from cost-meter maxHandoffHops; when P0/AGENTS.md says no maxHops and forbids final-hop markers, termination depends only on section 4 being empty or section 9 being achieved. Resource root is C:/Users/Administrator/.dsh/skills/session-handoff, resolve relative paths there and load on demand; token-guard keeps only the first 2500 characters, so follow the supplied steps instead of rereading the whole skill; read .md with a text reader; read_image supports only PNG/JPEG/WebP/GIF.

## Payload And Scheduling
- Load the skill first; before the next-hop plan gate fill frontmatter approved_sha256, status:approved, and human_confirmed:true; write D:/plan/<workspace>/HANDOFF-CHAIN-<chain_id>-hop<N>-<yyyyMMdd-HHmm>.md without overwriting, creating directories if missing.
- chain_id is a stable no-space string preserving Chinese and alphanumerics, shared across hops; first hop=1 and each new session adds 1.
- Payload has nine fixed sections detailed below; record only facts and evidence (paths, line numbers, commands), not reasoning.
- Section 1 records trigger type and original threshold text; section 2 records the user's verbatim goal and acceptance criteria; section 3 records completed work with file:line or command evidence; section 4 lists unfinished work by priority; section 5 first line carries chain metadata plus confirmed options, P0 hard gates, and inviolable premises.
- Section 6 records changed or pending files:line, plan path, and approved_sha256; section 7 records build/test/artifact evidence paths, reasons for non-execution, validation status (passed/failed/unverified/not executed), and failure reasons; the gate controls only commit/writeback; section 8 records failure paths and no repeated broad search or full read; section 9 reports goal and todos, at most three executable commands, and first action to read section 5 chain metadata. If section 4 is empty or hop>=maxHops, report link termination and do not schedule; otherwise call schedule_create for hop+1 with document path, report goal and todos, do not redo completed work, document conflict prevails with explanation, chain/current hop/max, and continue or terminate conditions; title is "接续 <任务名>（成本交接·hop<N>/<M>）", DTSTART uses Get-Date local now plus 10-20 seconds in Asia/Shanghai and <=30 seconds, RRULE is FREQ=DAILY;COUNT=1, and target is new_once.

## Validation And Pitfalls
- Known pitfalls: git-ab.mjs --fetch fails without network, so omit --fetch for local ahead/behind checks; never use git add -A; ALL_DATA is not a window global; agent-browser select @e3 is invalid for 930955, so use the full label.
- schedule_create rejects DTSTART that is not strictly in the future with `not_future` ("rrule must contain an occurrence strictly in the future"); compute DTSTART fresh with Get-Date immediately before the call with enough buffer (observed 2026-12-10: DTSTART 174428 failed, then retried with 174527).


<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "session_handoff",
  "source_extraction_id": "a70b95943c2d4361b16858375e2b2764",
  "version": 25,
  "memory_type": "entities"
}
-->
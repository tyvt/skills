# session-handoff（实体记录）
session-handoff is a cost-overrun automatic handoff skill that records state before cost limits and schedules a new session, avoiding context-loss interruption; it only hands off and does not do the new session's work.

## Resources And Triggers
- Base directory: C:/Users/Administrator/. ; skill relative path: dsh/skills/session-handoff; resolve relative paths against the base before use; referenced resources are loaded only when needed.
- [cost-meter] equivalent cost over threshold or a single-step uncached miss >10k ("very high") triggers handoff.
- [reasoning-watchdog] consecutive pure-reasoning warnings trigger handoff.
- steps>=150 or uncachedInputTokens/steps>10k triggers handoff; context pressure is not a trigger: 1301 sessions with pressure >60% triggered 0 times (maximum 51%), so it is a dead threshold.
- Use handoff-policy.mjs shouldHandoff() for exact decisions, not intuition; explicit user phrases "handoff", "change sessions", "cost exceeded", or "start a new one if it cannot connect" also trigger handoff.

## Handoff Guardrails
- Hand off only at step boundaries; do not hand off during commit, build, tests, an active frontend validation gate with screenshot/user confirmation pending, an ask wait, or before tool return.
- The "frontend gate forbids handoff" rule applies only to verifiable stages: UI/page/interaction changes that need screenshots and user confirmation; analysis or planning with no artifact can hand off.
- The validation gate only controls commit/writeback and does not block truthful handoff; unverified stages must carry section 7 validation status (passed/failed/unverified/not executed) and failure reason.
- If a trigger occurs in a forbidden state, finish the current atomic action and start handoff at the next step boundary; one session performs the handoff once, and an existing schedule is not recreated.

## Payload And Schedule
- Payload path: D:/plan/<workspace>/HANDOFF-CHAIN-<chain_id>-hop<N>-<yyyyMMdd-HHmm>.md; create with write, never overwrite, and create missing directories.
- chain_id is a stable task-name string with spaces removed and Chinese/alphanumerics preserved; all hops share it; first hop=1 and each new session adds 1; default maxHops=10 from cost-meter maxHandoffHops and hop>=maxHops terminates.
- The nine fixed sections are handoff reason and threshold evidence, original goal verbatim with acceptance, completed work with file:line or command evidence, unfinished work by priority, key decisions and constraints, file anchors with changed/pending files:line plus plan path and approved_sha256, validation status with build/test/artifact evidence and non-execution reason, known pitfalls and no-redo items, and first step for the new session; payloads contain facts and evidence, not reasoning.
- Section 5 first line must contain chain_id, hop, maxHops, original goal copied from section 2, and objective completion criteria; section 9 has no more than three executable actions and the first action must read section 5 chain metadata; if section 4 is empty or hop>=maxHops, report link termination with reason and do not schedule; otherwise schedule hop+1.
- After writing the payload call schedule_create; prompt, title, rrule, and target are required: target=new_once, title="接续 <任务名>（成本交接·hop<N>/<M>）", DTSTART;TZID=Asia/Shanghai:<current+10~20s> computed with Get-Date -Format 'yyyyMMddTHHmmss' and <=30 seconds total, RRULE:FREQ=DAILY;COUNT=1; the new session first reports goal and todos, does not redo completed items, and uses the document as the source of truth on conflicts.

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "session_handoff",
  "source_extraction_id": "4c4641cf4d92416f8426268849cc8a05",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "session_handoff",
  "source_extraction_id": "4c4641cf4d92416f8426268849cc8a05",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "entities"
}
-->
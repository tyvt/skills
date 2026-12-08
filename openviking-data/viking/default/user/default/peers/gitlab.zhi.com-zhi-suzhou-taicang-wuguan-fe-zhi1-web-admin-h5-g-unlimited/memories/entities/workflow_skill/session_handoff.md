# Session Handoff
Session Handoff is a local skill for cost-budget automatic handoff between AI sessions.

## Trigger
- It triggers on cost-meter cost warnings, reasoning-watchdog repeated pure reasoning, step count at or above 150, uncached input tokens per step above 10k, or explicit user requests for handoff, new session, or over-budget continuation.
- It avoids handoff during commit, build, tests, frontend validation gates, pending asks, and before tool calls.

## Handoff Payload
- It writes a nine-section handoff document under `D:\plan\<workspace>\HANDOFF-CHAIN-<chain_id>-hop<N>-<yyyyMMdd-HHmm>.md`.
- Required section order starts with reason and threshold evidence, original goal, completed work, remaining work, decisions and constraints, file anchors, validation status, known traps, and next-session first step.

## Continuation
- It schedules a one-time new session with `schedule_create` and a computed `DTSTART` about 10–20 seconds later in Asia/Shanghai.
- It only hands off; it does not perform the next session's work.
- The loaded skill directory is `C:\Users\Administrator\.dsh\skills\session-handoff`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "workflow_skill",
  "name": "session_handoff",
  "source_extraction_id": "d83c0ece80de4d93a808042d67461f4d",
  "version": 1,
  "memory_type": "entities"
}
-->
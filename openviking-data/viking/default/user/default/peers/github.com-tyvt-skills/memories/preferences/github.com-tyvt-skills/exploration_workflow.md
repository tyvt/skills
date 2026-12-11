- Prefers strict pre-execution guardrails instead of relying only on after-the-fact warnings, long rule text, and model self-discipline.
- Prefers predictable preventive circuit breakers at agent-guard `ctx.tools.guard` interception points, such as repeated blind searches, trial-and-error from unknown roots, and unbounded whole-tree reads, rather than waiting for an absolute billing cap.
- Prefers outsourcing exploration to read-only dsh-explore subagents, with conclusions limited to 30 lines, instead of putting exploration in the 编排器 main chain; main-controller blind pwsh use is fallback only because pwsh bypasses agent-guard, so its latency and context growth should be handled by subagents.
- Follows P0-2: before the first exploration in a session, dispatch a read-only dsh-explore subagent; unknown roots, cross-module searches, and batches of at least 3 items must be dispatched first. If a subagent has already been dispatched, ignore the reminder.
- The main controller receives conclusions of no more than 30 lines and performs local reads with offset/limit; a precise read or pwsh probe explicitly specified by the user is exempt.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "exploration_workflow",
  "source_extraction_id": "9e7049504be64603958a100afcd2d5a7",
  "version": 1,
  "memory_type": "preferences"
}
-->
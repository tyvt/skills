- At a cost-threshold or P0 handoff threshold, stop the current task immediately and hand off at a step boundary; only hand off instead of doing work for the new session.
- Do not hand off during commit/build/test work, frontend validation gates, ask waits, or before a tool returns.
- If not in a verifiable 状态, handoff is still allowed but must record validation status and failure reason.
- During a P0 hard handoff, do not modify memory text, delete memories, commit git, or ask the user; only report current 状态 and pass remaining work to the next hop.
- Hand off only once per session; if a schedule has already been created, do not duplicate it.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "handoff_执行",
  "source_抽取ion_id": "c2199faad5d74e5f812f40fbd8298135",
  "version": 1,
  "memory_type": "preferences"
}
-->
# 摘要
- When a P0 hard handoff is active or injected at the cost threshold, stop the current task immediately and follow the handoff skill's exact process.
- Load the handoff skill, check apply task status, write the required handoff document, schedule the next hop, and stop the current session.
- Before scheduling the next hop, write a 9-section HANDOFF-CHAIN handoff document into the plan/skills directory; list residual items in section 4 and include chain metadata in section 5.
- If unfinished items remain and the hop count is below maxHops, schedule a single one-shot next hop before stopping; do not rerun select/apply or produce a final brief in the handoff session.
- Per the AGENTS.md P0 rule, never put maxHops or any hop cap in the next-hop schedule prompt; keep that prompt limited to a few concrete items.
- Record the next-hop schedule id, delivery time, hop number, and goal, and note that the chain will finish and report termination in a later session.
- During a P0 hard handoff, do not change memory bodies, delete memories, commit git, or ask the user; report current status and pass remaining work to the next hop.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "p0_handoff_workflow",
  "source_extraction_id": "a8a74442025741ce8fefcb02e83b01b1",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->
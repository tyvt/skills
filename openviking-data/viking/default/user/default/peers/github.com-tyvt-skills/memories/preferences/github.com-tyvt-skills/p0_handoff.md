# 摘要
- Loads the handoff skill first for mandatory P0 handoffs and follows its required format.
- Captures the full current state and current time before writing a handoff, then writes a 9-section document with exact paths and state.
- Preserves concrete handoff identifiers: chain ID, hop number, max hops, next-hop schedule ID, delivery time, and whether the task was created.
- Schedules the next hop with the required four-item prompt and recomputes a fresh future time when the computed time is already past.
- Retries task creation with the fresh future time when the first task-create attempt fails and no task was created.
- Stops the current audit session after a mandatory P0 handoff when the cost cap is reached, leaving unresolved verification and brief output to the next session.
- Separates completed substantive work, key unresolved items, handoff document path, and next-hop instructions in the final handoff response.
- Terminates the audit chain as soon as all pending handoff items are cleared, even below maximum hops, and does not schedule a next hop when completion criteria are already met.
- When a mandatory handoff triggers while an audit apply job is running, captures the current job state and time in one call before writing the handoff document.
- Inspects what a background job does before handoff and does not assume a long-running apply failed, because collecting its output often shows it completed shortly after.
- Updates the handoff document with the apply job's real result once it finishes, then schedules the next hop with a freshly computed future DTSTART.
- Marks the brief as delivered in the handoff document so the next hop terminates cleanly when no pending items remain.
- If a background apply job does not survive into the next session, reconciles `audit.jsonl` against `result.json` to recover the true completed count and re-applies only the remaining URIs because the apply script is idempotent.
- Verifies stale handoff figures against live logs such as `audit.jsonl` skip events, follows live evidence per the handoff instruction, and reports divergence.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "p0_handoff",
  "source_extraction_id": "a8c29f1ae6ce4b0ca5eb7784d827236a",
  "version": 1,
  "memory_type": "preferences"
}
-->
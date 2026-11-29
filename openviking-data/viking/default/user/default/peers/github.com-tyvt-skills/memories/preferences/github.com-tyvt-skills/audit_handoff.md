- When a mandatory P0 handoff is triggered, load the handoff skill first and follow its required format.
- Before writing the handoff, capture the full current state, get the current time, and write a 9-section document with exact paths and state.
- Preserve concrete handoff identifiers: chain ID, hop number, max hops, next-hop schedule ID, delivery time, and whether the task was created.
- Schedule the next hop with the required four-item prompt; if the computed time is already past, recompute a fresh future time.
- If the first task-create attempt fails and no task was created, retry creation with the fresh future time instead of assuming scheduling succeeded.
- Stop the current audit session after a mandatory P0 handoff when the cost cap is reached, leaving unresolved verification and brief output to the next session.
- In the final handoff response, separate completed substantive work, key unresolved items, handoff document path, and next-hop instructions.
- Terminate the audit chain as soon as all pending handoff items are cleared, even when the current hop is below the maximum; do not schedule the next hop when completion criteria are already met.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "audit_handoff",
  "source_extraction_id": "45607c3696cb42cebf8db0fb857cd4b4",
  "version": 1,
  "memory_type": "preferences"
}
-->
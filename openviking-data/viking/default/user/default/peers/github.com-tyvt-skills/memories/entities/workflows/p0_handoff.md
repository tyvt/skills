# P0 Handoff Workflow
The P0 handoff workflow is a cost-based procedure used by github.com-tyvt-skills during long tasks.

## Trigger
- It was triggered on 2026-11-29 when equivalent cost reached 1.01M and crossed the 1.00M handoff threshold.
- The workflow requires a nine-section handoff document with chain metadata.
- The chain metadata records chain_id, hop, and maxHops; this instance recorded hop=1 and maxHops=10.

## Scheduling
- It schedules the next hop as a new_once task about 20 seconds later and no more than 30 seconds away.
- If DTSTART has expired, the workflow recomputes the time immediately before scheduling.
- After handoff, the current session stops work and waits for the next session.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "workflows",
  "name": "p0_handoff",
  "source_extraction_id": "bb4cbeaa34964c0e8b440ee9842c0d99",
  "version": 1,
  "memory_type": "entities"
}
-->
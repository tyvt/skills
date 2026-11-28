- When a mandatory handoff triggers while an audit apply job is still running, load the handoff skill and capture the current job state and time in one call before writing the handoff document.
- Inspect what the background job does before handoff so the next hop has accurate state; do not assume a long-running apply has failed, because collecting its output often shows it completed shortly after.
- Update the handoff document with the job's real result once the background apply finishes, then schedule the next hop with a freshly computed future DTSTART.
- Mark the brief as delivered in the handoff document so the next hop terminates cleanly when no pending items remain.
- When a background apply job does not survive into the next session, reconcile audit.jsonl against result.json to recover the true completed count and re-apply only the remaining URIs, because the apply script is idempotent.
- Handoff documents can be stale when written mid-run; verify their figures against live logs such as audit.jsonl skip events and follow the live evidence per the handoff's own instruction, reporting the divergence.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_handoff_handling",
  "source_extraction_id": "21391c5f35e94c64a61cf6fcb5bacbbb",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->
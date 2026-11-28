- When a P0 handoff is triggered while an atomic write job is still in flight (for example an `ov write --wait` apply job), let the write finish before writing the handoff document; do not hand off mid-write.
- For memory-audit chains, write a handoff document in the required nine-section format before declaring chain termination or scheduling a next hop.
- When the handoff document's unfinished-items section is empty, declare chain termination and do not schedule a next hop; state the chain status in both the opening and closing lines of the audit brief.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "handoff_chain_execution",
  "source_extraction_id": "3b37df95bed74039a82257439f5f2382",
  "version": 1,
  "memory_type": "preferences"
}
-->
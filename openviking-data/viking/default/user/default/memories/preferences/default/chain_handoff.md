- Chain continuation prompts must not include maxHops and must not terminate due to hop count; termination only when section 4 incomplete items are cleared.
- AGENTS.md P0 (2026-11-23) takes priority over older handoff-document rules that set maxHops=10 or hop>=10 termination.
- Frontend validation gate: hold screenshot artifacts and do not declare a chain complete until the user confirms the verification gate.

<!-- MEMORY_FIELDS
{
  "user": "default",
  "topic": "chain_handoff",
  "source_extraction_id": "09800bab19f94c94af153fdd51caf0da",
  "version": 1,
  "memory_type": "preferences"
}
-->
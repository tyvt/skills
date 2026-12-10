
- For memories claiming something was "fixed/removed", missing key symbols cannot be judged INVALID outright: first confirm whether zero hits is the expected state of the "removed" claim; if consistent (e.g., zero occurrences of isSuzhouzhizai/currentEnvironment in source) judge VALID, while a memory claiming behavior exists but with symbols entirely missing (e.g., home.vue absent) is INVALID. The direction of a missing-symbol judgment depends on whether the memory claims "exists" or "removed".
- Judge session-state or conversation-state memories INVALID when they only record a status such as a contract passing or a screenshot being published, with no locatable code artifact and unclear project ownership.
- Judge environmental-handling memories such as cache clearing INVALID when their key symbol has no source hit and no verifiable code artifact exists.
- For memories claiming a fix using a specific value that has since changed in current source, judge VALID if the structural fix still exists; for example, a claimed 3fr 2fr grid ratio was judged valid because center-bottom-row still defines a column-width ratio (current value 66fr 34fr).
- For git-commit-based memories, confirm the cited commit hash exists with a batched commit-existence check across repositories before accepting the memory.
- When a memory names a project whose code actually lives in a differently named repository, judge VALID if the distinctive symbols and described functionality match in that located repository; treat the project-name mismatch as an alias rather than a contradiction.
- Treat minor line-number drift as non-invalidating: when a memory cites a specific line and current source has a nearby line with the same fix or structure, judge VALID because line numbers are supporting detail rather than entity identity.
- When a memory describes a fix using a symbol name that differs from current source (for example, claiming `selectedTarget` was added while the code actually uses `selectedOrigin`), judge VALID if the structural behavior is confirmed in current code, such as the old field being removed and a replacement field being initialized and reset; treat the exact symbol name as supporting detail rather than entity identity, but still read the specific code directly before deciding when the named symbol appears absent.
- Treat the project name `产品2.0` as an alias for the repository `Produto 2.0`; in audits, match distinctive symbols and described functionality in that repository rather than treating the name mismatch as a contradiction.




<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "audit_verdict_rules",
  "source_extraction_id": "a7da6aaf9a6744b9b8e9f28578bec67a",
  "version": 1,
  "memory_type": "preferences"
}
-->
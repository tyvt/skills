- After completing a memory audit, produce a structured briefing that starts with an overview reporting total memory count, checked count, remaining unchecked count, and coverage percentage.
- Include the current round's sample size and selection conditions, such as cooldown duration in days and whether sampled items were never checked.
- Use a table that also reports eligible pool size, applied/skipped/verify-ok counts, cumulative checked count, and remaining unchecked count calculated as eligible pool minus applied writebacks.
- Report the verdict distribution by both writeback results and full `result.json` whenever any item is skipped, and state that skipped items remain in the candidate pool.
- Report writeback status including applied, skipped, errors, and readback verification results.
- Give evidence bases for invalid verdicts and a per-item evidence summary for valid verdicts.
- In per-item evidence tables, include sha16, verdict, and concise evidence basis so each sampled candidate is traceable.
- In numbered valid/invalid sections, include project and key symbols with hit or miss evidence, and at least invalid item number, key symbols, and failure evidence.
- For invalid entries, state whether the target file exists but key symbols have zero real-code hits or appear only in memory mirrors.
- When reindexing after writeback changes the total memory count, report both the select-time count and the post-write count and explain the difference.
- State the audit scope explicitly: no memory body semantics changed, no memories deleted, no git commit, and intermediate files only under `~/.dsh/cache/memory-audit/`.
- If redirected stdout mangles UTF-8 encoding in the generated brief, regenerate the brief file as proper UTF-8 before reading it.
- Before using prepared stats or brief files, verify that their URIs and verdict distribution match the audited batch; if they belong to an older batch, derive final figures from the handoff document, `result.json`, and the audit script's stats command.
- When select-scope remaining differs from stats full-library unchecked, report both numbers and explain that stats.unchecked may include historical leftovers outside the current eligible pool.
- Explain skipped writebacks as the known OpenViking URI path-normalization quirk: URIs containing spaces, accents, or special characters are written with underscores, so readback at the original URI fails (write_failed_or_unverified or reread_failed, not body_changed_since_select); these items remain eligible for re-audit after cooldown if the original URI is still present.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_reporting",
  "source_extraction_id": "6a9025a602a84ab7a6f4257093b28aed",
  "peer_id": "github.com-tyvt-skills",
  "version": 11,
  "memory_type": "preferences"
}
-->
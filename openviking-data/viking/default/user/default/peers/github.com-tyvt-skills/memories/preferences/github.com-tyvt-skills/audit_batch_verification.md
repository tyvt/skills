- Start a memory spot-check audit by creating a staged todo list and selecting candidates with the script.
- If the audit workflow is fully specified in the reminder, do not load the doctor skill.
- Avoid inline shell commands containing backticks when quoting is fragile; write a helper script file instead.
- If `select.json` contains the full text fetched from OpenViking by the script, do not reread OpenViking per candidate; use the full text plus code evidence.
- Extract a compact URI/hash/title index from long `select.json` and avoid rereading full candidate text already present in the script output.
- Focus second-pass checks on FAILs, weak matches, and genuinely ambiguous cases; use a final bounded restricted-repository batch or direct file reads before finalizing verdicts.
- When verification cost rises, stop expanding checks: cover remaining key items with the last bounded batch, parse all verdicts, then write back and finish.
- Use a binary valid/invalid self-decision workflow and complete the audit without asking the user for intermediate approvals.
- Mark a memory valid when an exact code file or distinctive symbol is hit in the owning business repository; mark plaintext credentials, core claims only in archived copies, nonexistent referenced files, hallucinations, test junk, privacy violations, or mismatch with current state invalid.
- For preference or experience memories without a code-file hit, still verify that the claim is specific, attributable, free of privacy violations and test junk, and supported by relevant paths or symbols.
- Build `result.json` programmatically from `select.json` to avoid transcription errors, preserving exact URIs and hashes with verdicts and concise evidence notes.
- When a concurrent batch rewrites `select.json`, do not use its selection totals for the current round; use the handoff-recorded batch figures and the unchanged `result.json` verdicts.
- In the audit brief, report total memory count, eligible/remaining/picked counts, valid/invalid distribution, concrete evidence bases for invalid verdicts, and any source mismatch notes.
- Skip build gates during a memory audit that only writes JSON to the cache directory, because no project code is changed.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_batch_verification",
  "source_extraction_id": "6a9025a602a84ab7a6f4257093b28aed",
  "peer_id": "github.com-tyvt-skills",
  "version": 22,
  "memory_type": "preferences"
}
-->
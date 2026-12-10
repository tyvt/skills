
# 摘要
- For read-only analysis or verification, prefer read-only inline commands and output results directly; avoid creating script files when a write gate blocks them or when artifacts are unnecessary.
- When Chinese console output is garbled, set PYTHONIOENCODING=utf-8 once to get clean Chinese evidence; the underlying file is UTF-8 and the garbling is only a console display issue.
- Filter target dates by in-session createdAt or contextActivity.days, not file mtime, to avoid interference from batch rewrites.
- When context mode does not provide session_search, read the day's session JSON directly and verify exact text; do not treat embedded gate wording or user-described historical issues as real failures.
- End reports by stating data source, filter criteria, read-only boundary, and no-inference note; use only numbers from records.
- When long output or JSON rendering omits middle sections, reread missing entries in narrow indexed windows and never conclude from truncated display.
- If verification or probe scripts are written, keep them in cache directories rather than project source; no build gate applies, and scripts can run directly for evidence.
- When running native Python scripts under MSYS on this workspace, /d/... paths are invalid; use D:/... paths such as D:/repository.
- If pipelines or PowerShell still raise GBK decoding errors, redirect output to a file and read it, or write a pure ASCII result file to avoid stdout encoding problems.
- If ov output contains non-UTF-8 bytes, clean it with Python, write it back as UTF-8, then inspect it.
- For large candidate checks that require files, keep evidence scripts and intermediate artifacts only in cache directories; do not write to project source, commit git, or change audited memory semantics; prefer inline commands during purely read-only phases.
- Scheduled memory audits use binary self-decision (valid or invalid), do not ask the user or commit git; unverifiable items are invalid.
- For long-running apply jobs with buffered Python output, check job status and inspect written frontmatter or the last candidate to verify progress instead of repeating the same call.
- For `ov write --wait` apply jobs, inspect the script's apply implementation and audit log timestamps or recent entries to gauge per-URI progress when embedding makes the write slow.
- For cumulative audit logs, count only entries whose timestamps fall in the current run before estimating progress or final apply counts.
- When OpenViking normalizes URI filenames with spaces to underscores on write, treat original-URI read-back failures as verification skips rather than retrying the write during scheduled audits.
- When bulk verification scripts scan many candidates, load source files once and reuse them instead of rereading the tree for each item.
- If a build gate fires after writing a temporary helper under `~/.dsh/cache/memory-audit/` during a memory audit, record it as a false positive when no project source was modified and continue.
- When a loaded skill is unrelated to the audit task, treat the audit steps in the authoritative reminder as controlling and continue.
- For URI-normalization readback skips, inspect apply detail for `ok: True` with `mode: replace`, verify the frontmatter at the underscore-normalized URI, and if it landed count the item as applied and report the full applied total.
- When an explore-outsource gate intercepts reading a specific script-generated cache file at a known path, treat that read as precise rather than codebase exploration and use the bounded file reader instead.
- When an `ov write --wait` apply job fails with an embedding error caused by Ollama disconnection, check both service statuses first; if they are healthy, treat it as a transient disconnect and recheck the job status instead of retrying the write.
（批处理中文化。）


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "readonly_audit_execution",
  "source_extraction_id": "c3341effb5384b1bab47904190e3336c",
  "version": 1,
  "memory_type": "preferences"
}
-->
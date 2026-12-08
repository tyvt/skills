# Shell URL Ampersand Encoding
An unescaped `&` in a URL passed through the shell is treated as a shell separator and breaks browser-open commands.

## Root Cause
- The shell splits command arguments on `&`, so a detail URL query string containing `&kind=rescue` was truncated and the remainder ran as a separate command.

## Workaround And Outcome
- On 2026-12-08 the assistant retried with the encoded form `%26` (`http://localhost:8152/#/pages/detail/index?id=2129891230389207042%26kind=rescue`).
- The encoded page opened but showed no interactive elements, and agent-browser open/snapshot commands hung and were moved to background jobs before cancellation.
- A script-file quoting workaround was blocked by the orchestrator-gate plan-before-write rule, so browser reproduction stayed best-effort and investigation continued through code and API checks.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "shell_url_ampersand",
  "source_extraction_id": "75c47ab555fd4bdb9394e44a5b6d9c77",
  "version": 1,
  "memory_type": "entities"
}
-->
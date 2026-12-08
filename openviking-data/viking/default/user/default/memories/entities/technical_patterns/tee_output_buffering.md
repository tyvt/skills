# Tee Output Buffering
Piping a long-running test command through `tee` can buffer output and make an active job look hung when it is actually progressing.

## Diagnosis
- On 2026-12-08, a single case completed in about 14 seconds (exit code 0), showing the run was healthy; the perceived stall in the earlier full quick run was output buffering from the `tee` pipe, not a real hang.
- A background job appeared to produce no output while it was still running.

## Working Pattern
- Rerun long suites unbuffered with `python -u`, writing logs to the Windows `%TEMP%` directory, and run in the background with a heartbeat.
- Check case scale before judging a stall: the quick suite has 37 cases (18 parameters × 2 endpoint tiers plus baseline), about 9 minutes total.
- Do not assume a silent piped job is stuck; verify with the expected runtime and unbuffered logs first.

<!-- MEMORY_FIELDS
{
  "category": "technical_patterns",
  "name": "tee_output_buffering",
  "source_extraction_id": "9d2414c9ee3345438e6b8587d6630866",
  "version": 1,
  "memory_type": "entities"
}
-->
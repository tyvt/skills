- When a batch verification task is large, first attempt parallel fanout through the orchestrator using its structured full path, having sub-agents read the selection file directly and grep the real repos for code evidence; check the orchestrator's available tools before delegating.
- If the orchestrator fails, change form instead of retrying: run the verification in the main model via a batch-evidence script that extracts anchors from each candidate, greps the repos in one pass, and finalizes verdicts from a compact report.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "orchestrator_fanout_fallback",
  "source_extraction_id": "7a61e7e6bab64698a6eb0518b5cb3820",
  "version": 1,
  "memory_type": "preferences"
}
-->
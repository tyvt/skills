# DSH Orchestrator（记录）
DSH Orchestrator is a Node.js orchestration plugin invoked through the orchestrate tool; it internally spawns `python -m src.jsonbridge` to run orchestration.

## Description
- Invoked through the orchestrate tool; internally spawns `python -m src.jsonbridge`.
- Timeout parameters actually live in `dsh/langgraph-编排器/config.yaml` (see the langgraph_编排器 entity).

## Stuck Root Causes
- `lib/index.js` waited for stdout all at once with no intermediate progress output.
- Config set code_editor/planner single requests to 300s, `max_retries_per_model=1`, and serial model pools (worst case 300×2×N seconds).
- `_run_pwsh` default `pwsh_timeout=30s`, so `npm run build` always hit the 30s timeout and, forced into orchestrate by the gate, failed or hung.
- Real session `session-74f4898d` build was cancelled at 180s with no partial output, i.e. suspected stuck.

## Fix
- `lib/index.js` now streams subprocess stderr in real time as `[orchestrate]` progress lines with 500ms throttling.
- Added stall detection: 45s without output kills the process and returns the stderr tail.
- Timeout, stall, and cancellation all preserve the stderr tail.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tools",
  "name": "dsh_orchestrator",
  "source_extraction_id": "e67b04a723c746bdb5b78ebfea9eca56",
  "version": 1,
  "memory_type": "entities"
}
-->
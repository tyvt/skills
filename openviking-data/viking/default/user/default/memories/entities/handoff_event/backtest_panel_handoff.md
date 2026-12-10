# backtest panel handoff（记录）
The 2026-12-05 backtest-panel work to add 980092 free-cash-flow index had a hop1 handoff and a hop2 document.

## First Hop
- At hop1, 1.00M triggered the handoff.
- The chain_id was the task name and hop=1.
- The frontend gate applied.
- hop2 was scheduled.

## Hop Two Document
- The document was `D:/plan/fund/HANDOFF-CHAIN-引入980092自由现金流指数并纳入回测面板-hop2-20261205-1353.md`.
- It recorded a 568-line CSRC cache check, --check-local pass, and backtest EXIT=0 (980092 -4.7%).
- It recorded HTML ALL_DATA/dropdown/nine metrics and matching agent-browser metrics.
- It recorded the remaining frontend gate and cleanup.
- It recorded a local commit excluding config/cyb.py and docs/backtest_validation.md.

## Schedule Validation
- hop2 schedule id was schedule-39ff381a-6c97-4087-8c5e-77cc391d2031, DTSTART 13:56:13 (+15s), target new_once, four prompt items.
- The session id prefix was session-17c42cf6-.., deliveredAt 13:56:21, and status=ended.
- With no session list tool, top placement was not checked; normal creation/delivery ensured continuation.

<!-- MEMORY_FIELDS
{
  "category": "handoff_event",
  "name": "backtest_panel_handoff",
  "source_extraction_id": "36c292f0e9bf4cd9a3b62cf83d74e591",
  "version": 1,
  "memory_type": "entities"
}
-->
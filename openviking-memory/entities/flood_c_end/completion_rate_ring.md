# Shuaishai Completion Rate Ring 0% Green Dot
The Suzhou Housing flood-control C-end home page dual-disclosure completion-rate ring chart still renders a small green dot when the rate is 0, caused by the combination of stroke-linecap: round and stroke-dasharray "0, 100".

## Symptom
- The dual-disclosure ranking table completion-rate column (src/pages/home/index.vue lines 641-647) shows an SVG ring plus a percentage text for r.pct
- When r.pct = 0 the ring still renders a small green dot (seg-emerald / $emerald #059669) instead of an empty ring
- The dual-disclosure card is hidden on the B end (comment at line 611)

## Root Cause
- The ring segment .donut-seg uses stroke-linecap: round (line 810), so even stroke-dasharray "0, 100" paints a round cap dot
- The template binds :stroke-dasharray="r.pct + ', 100'" (line 644); at r.pct = 0 this becomes "0, 100"
- r.pct is computed as num(row.completionRate ?? row.progress) ?? 0 (line 332), yielding 0 when missing or zero
- Data scope: the historical-total tab uses stats.sunshine, the current-month tab uses statsCur.sunshine (lines 322-326)

## Status
- Diagnosed on 2026-12-07 by code inspection in src/pages/home/index.vue (revision bae8e3d)
- Deployment-based reproduction and a written fix plan were still pending, with no confirmed fix or commit


<!-- MEMORY_FIELDS
{
  "category": "flood_c_end",
  "name": "completion_rate_ring",
  "source_extraction_id": "d5f16d90e926469dbe534b6badf2421b",
  "version": 1,
  "memory_type": "entities"
}
-->
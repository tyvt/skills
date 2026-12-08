# Chart Tooltip Acceptance
This card records the accepted behavior for historical-day hover tooltips on fund backtest charts.

## Historical Hover Requirements
- Hover over historical trading day D must show D-day true metric readings (PEG, PE/PB percentiles, spread, drawdown add-on, and each other metric's value at that time), D-day pass/fail status for every condition, the D-day change percentage, and a multiplier row only for 399006 and 000688.
- Dividend and US indices have no multiplier row; each index has a different metric set; readings must truly vary by date rather than showing today's values.
- A historical buy day must show that the conditions were met at that time; showing today's failed conditions is meaningless.
- The user's recorded statements established: all indicators must be shown one per line, dividend and US indices have no multiplier logic while only the CYB/STAR 50 group does, historical dates must display historical values, and the fourth verification feedback rejected today's metrics as decisive.

## Decision State
- Three early requirements were confirmed and must not be asked again: index-specific metrics, no multiplier row for dividend/US, and historical-day values.
- "Real metric values" is the newer requirement; the accepted rule was changed from the hop4 rule and the hop4 wording must not be reused.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "chart_tooltip_acceptance",
  "source_extraction_ids": [
    "2bad360c24cf4e58ab82b7dbffc46037",
    "90e429f55a9b48059dfbcf02caa6e214"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->
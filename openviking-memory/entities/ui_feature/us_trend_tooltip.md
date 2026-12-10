# US Trend Fuse Tooltip（记录）


# US Trend Fuse Tooltip
A hover tooltip in the fund backtest panel for the US trend-fuse advice-card condition note.

## Implementation
- Daily advice cards are rendered client-side from `DAILY_ADVICE_BY_CODE`.
- The advice JSON contains `tip` with value `距近252日高点` twice in the verified output.
- The tooltip uses `.cond-info[data-tip]` and `#daily-advice .cond-info:hover::after { content: attr(data-tip); ... }`.
- The rendered tooltip style has absolute positioning, white-space nowrap, dark background `rgb(51, 51, 51)`, white text, 4px 8px padding, 4px border radius, 0.75rem font size, and a subtle box shadow.

## Verified Scope
- NDX and SPX were the verified cards, each carrying `data-tip="距近252日高点"`.
- A real hover returned `hovered:true` with tooltip content `距近252日高点`.


<!-- MEMORY_FIELDS
{
  "category": "ui_feature",
  "name": "us_trend_tooltip",
  "source_extraction_id": "fc2a4516bbdd4beebb4baefe9428e670",
  "version": 1,
  "memory_type": "entities"
}
-->
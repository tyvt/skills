# us trend fuse tooltip
A hover tooltip in the fund backtest panel for the US trend-fuse advice-card condition note.

## Implementation
- Daily advice cards are rendered client-side from `DAILY_ADVICE_BY_CODE`.
- The advice JSON contains `tip` with value `距近252日高点` twice in the verified output.
- The tooltip uses `.cond-info[data-tip]` and `#daily-advice .cond-info:hover::after { content: attr(data-tip); ... }`.
- The rendered tooltip style has absolute positioning, white-space nowrap, dark background `rgb(51, 51, 51)`, white text, 4px 8px padding, 4px border radius, 0.75rem font size, and a subtle box shadow.

## Verified Scope
- The verified cards were NDX and SPX, each carrying `data-tip="距近252日高点"`.
- A real hover returned `hovered:true` with tooltip content `距近252日高点`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_feature",
  "name": "us_trend_fuse_tooltip",
  "source_extraction_id": "27f6f35e0acb47dfa160a69ed05fb86d",
  "version": 1,
  "memory_type": "entities"
}
-->
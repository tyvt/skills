# Stock K-Line Render Fix（记录）
Diagnosis and fix for stock 003816 K-line page failing to render after a batch chart refactor.

## Problem
- The 003816.html K-line chart showed canvas=0 and `getOption` undefined; `setOption` never completed on load.
- Directly invoking renderKline threw `avgAmount250 is not defined` at `003816.html:150`.

## Root Cause
- A batch edit inserted the new folded-line series and axis references into 003816.html but skipped the helper declarations present in 600900.html:110-130.
- The missing block contained `num`, `makeAvg`, `makeTurnoverPct`, and the three `const` series definitions.

## Fix and Verification
- Added the missing helper block to `003816.html:110-130`, completing the already-approved plan's intended change.
- Post-fix 003816: canvas=3, 7 series, 4 Y-axes, and 3 new lines with last values 6.19亿 / 0.37% / 58.1%.
- Both 600900 and 003816 full-page screenshots passed read_image self-check with no axis-label overlap.

## Lesson
- When batch-editing multiple files, verify that helper declarations are inserted in every file, not only the series and axis references.

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "kline_render_fix",
  "source_extraction_id": "09800bab19f94c94af153fdd51caf0da",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "kline_render_fix",
  "source_extraction_id": "09800bab19f94c94af153fdd51caf0da",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "kline_render_fix",
  "source_extraction_id": "09800bab19f94c94af153fdd51caf0da",
  "version": 1,
  "memory_type": "entities"
}
-->
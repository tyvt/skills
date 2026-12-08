# Zs Table Summary
The reusable 苏住房G table component computes bottom summary rows from attrs and the current table columns.

## Attribute Handling
- `summaryMethod` returns `this.$attrs['summary-method'] || this.$attrs.summaryMethod`.
- `tableData` uses `this.data` when it is an array; otherwise it falls back to `this.$attrs.data`, then `EMPTY_TABLE_DATA`.
- `isShowSummaryEnabled` treats `show-summary`/`showSummary` as enabled unless it is `false`, `'false'`, `0`, `'0'`, `null`, or `undefined`.
- `isBorderEnabled` reads the `border` attr and enables borders for `true`, empty string, or `'true'`.

## Summary State
- Component data includes `fillHeightSyncTimers`, `defaultScrollbarHeight: 10`, `summaryColumns`, `hasVisiblePaginationSibling`, `columnOrderKey`, `flexColumnCount`, `flexLayoutTimer`, and `lastContainerWidth`.
- `summaryValues` returns `[]` unless summary is enabled, `summaryMethod` is a function, and `summaryColumns` is non-empty; it calls `summaryMethod({ columns: this.summaryColumns, data: this.tableData }) || []` and catches errors as `[]`.
- `summaryLabel` is the first `summaryValues` item accepted by `isSubtotalTitle`, or an empty string.
- Bottom summary items are reduced from `summaryColumns`, skip values rejected by `shouldSkipSummaryValue`, and use `summaryValues[index]`.

## Column Refresh
- `refreshSummaryColumns` reads columns from `this.$refs.table?.store?.states?.columns || this.$refs.table?.columns || []` and copies them when `isSameColumns` reports a difference.
- `isSameColumns` compares length and then object identity at each index.
- `normalizeSummaryText` removes both `:` and `：` from strings and trims them; non-strings become an empty string.

## Default Overrides
- Default computed `tableRowStyle` returns `null`, `summaryItems` returns `[]`, and `bottomSummaryVariant` returns `'table'`.
- The template passes `bottom-summary-items` and `should-render-bottom-summary="bottomSummaryItems.length > 0"` and supports `v-loading` and `border`.


<!-- MEMORY_FIELDS
{
  "category": "su_housing_g_tech",
  "name": "zs_table_summary",
  "source_extraction_id": "0f5bfe1efbfe41539b9732d690e839f1",
  "version": 1,
  "memory_type": "entities"
}
-->
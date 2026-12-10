# Zs Table Column（记录）
The reusable 苏住房G table column component renders dict, tag, switch, image, index, link, and formatted cells inside `el-table-column`.

## Cell Rendering
- `getHeader(scope)` returns `row?.column?.label ?? ''`; `getCell(scope)` applies `scope.column.formatter` when it is a function or uses `formatters[scope.column.formatter]`, with `formatters.amountFormatter` for `isAmountColumn`.
- Template behavior uses `dict-tag` for `bizState`, dict labels for `type == 'dict'`, tags for `type == 'tag'`, `el-switch` for non-null `type == 'switch'`, thumbnails for `type == 'img'`, sequence numbers for `type == 'index'`, and links for `type == 'link'`.
- Switch values are converted with `Number(...)`, use `active-value=1` and `inactive-value=0`, and call `handleSwitchChange(scope.row, $event)`; thumbnails use `resolveServerAssetUrl(getFirstImage(...))`.
- Link cells call `attrs.function(scope.row)`, and `.link` styling uses `var(--primary-color)` with `cursor: pointer`.

## Dictionary Handling
- `getDictLabel(value, options)` returns an empty string for falsy values, splits string values on commas, maps each item to `options.find((e) => e.dictValue == item)?.dictLabel || item`, and joins results with commas.
- `dict-tag` props observed include `options: Array`, `value: [String, Number, Array]`, `showLabel: Boolean`, `type: Object`, `colorMap: Object`, and `overflowVisible: Boolean`; tag columns pass `showLabel`, `options`, `value`, `overflow-visible`, and `color-map`.
- `bizState` columns use `bizStateOptions`; column data includes `options: []` and `registeredAsFlex: false`.
- For `type` of `tag` or `dict`, `created()` first uses non-empty `$attrs.options`; otherwise it calls `getDicts(this.$attrs.dictUrl || this.underline(this.$attrs.prop))` and assigns `res.data || []`.
- After the request resolves, `created()` rechecks `$attrs.options` so async parent-provided dictionaries are not overwritten; a `$attrs.options` watcher also updates `this.options`.

## Custom Slots
- `hasCustomSlot` checks `this.$scopedSlots.default`; `hasEffectiveCustomSlot` only treats a slot as custom when `hasRenderableVNode` finds renderable non-comment VNodes with non-empty text, `tag`, `componentOptions`, or `context`.
- `buildElTableScope(row, index = 0)` uses `this.zsTable?.tableData || []`, falls back to the first row or `{}`, and returns `row`, `column.property`, `column.type`, `column.formatter`, and `$index`.

## Lifecycle
- `beforeDestroy()` calls `this.zsTable?.unregisterFlexColumn()` when `registeredAsFlex` is true, then resets the flag; `handleRemoteSort(sort)` uses `this.$attrs.onSort || this.$attrs['on-sort']` and calls `handler(this.$attrs.prop, sort)` when it is a function.
- The component imports `dictTag` from `../dict-tag/dict-tag.vue` and `getType` from `@/utils/index`.

<!-- MEMORY_FIELDS
{
  "category": "su_housing_g_tech",
  "name": "zs_table_column",
  "source_extraction_id": "0f5bfe1efbfe41539b9732d690e839f1",
  "version": 1,
  "memory_type": "entities"
}
-->
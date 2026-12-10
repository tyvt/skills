# Type Utils（记录）
The 苏住房G frontend utilities include small helpers for runtime type detection and URL file-extension extraction.

## Helpers
- `getType(params)` returns `Object.prototype.toString.call(params).slice(8, -1).toLocaleLowerCase()`.
- `getFileTypeByUrl(url)` returns the lower-case substring after the final `.` in the URL, or an empty string when `url` is falsy.
- Nearby utility comments indicate helpers for file type detection and converting watermarked base64 data to a `File` object, but implementations were not shown in the inspected snippets.

## Usage
- `zs-table-column` imports `getType` from `@/utils/index` and uses it to decide whether a column formatter is a function before calling `formatters[scope.column.formatter]`.

<!-- MEMORY_FIELDS
{
  "category": "su_housing_g_tech",
  "name": "type_utils",
  "source_extraction_id": "0f5bfe1efbfe41539b9732d690e839f1",
  "version": 1,
  "memory_type": "entities"
}
-->
# DBX New ZenTao Notes
DBX new ZenTao is the database access path used to inspect and write back Huishan ZenTao records.

## Database Facts
- DBX new ZenTao uses MySQL; DESCRIBE is available and ALL_TAB_COLUMNS is not.

## Query Workaround
- Long cells are truncated at 200 characters, requiring UNION ALL segmentation.

<!-- MEMORY_FIELDS
{
  "category": "database_notes",
  "name": "dbx_new_zentao",
  "source_extraction_id": "748827b492384189b6c34f2f0a091299",
  "version": 1,
  "memory_type": "entities"
}
-->
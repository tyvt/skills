# dsh ops rejection（记录）
The 2026-12-09 credential-location dsh-ops access failures are a handoff pitfall.

## Evidence
- On 2026-12-09, all dsh-ops read/write/copy/move/replace/delete actions at the credential location were rejected.

## Response
- Do not retry or bypass those actions.
- Changing the DSH permission selector also fails.

<!-- MEMORY_FIELDS
{
  "category": "handoff_event",
  "name": "dsh_ops_rejection",
  "source_extraction_id": "36c292f0e9bf4cd9a3b62cf83d74e591",
  "version": 1,
  "memory_type": "entities"
}
-->
# Yuanqu Announcement Validation on 2026-12-08
Live frontend validation event for the park H5 announcement deep link and apply-list data.

## Validation Evidence
- On 2026-12-08, live validation used announcement `2130202032359874561` and deep-linked to `#/pages_sinking_fund/apply-list?projectId=64162&stage=Y`.
- `GET /api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=64162` returned `{"code":200,"data":[]}`, so the apply-list showed `暂无维修申请记录` (no repair application records).
- Live frontend validation produced valid announcement and deep-link screenshots.

## User Decisions
- Commit/push and Zentao write-back stayed pending after the user chose to fix the read API 500 first.
- Later on 2026-12-08, the user rejected the type 2/type 3 deep-link data result and asked to continue verifying that data.


<!-- MEMORY_FIELDS
{
  "category": "event",
  "name": "yuanqu_announcement_validation",
  "source_extraction_ids": [
    "607894f853b14917bfb3efb737db2f55",
    "a43dadf8eea14218871cd4a86c4131e6"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->
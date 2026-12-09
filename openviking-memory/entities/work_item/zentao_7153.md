# ZenTao 7153
ZenTao 7153 fixed repeated appendix package calls during agencyPersonnel approval.
## Problem and Fix
- On 2026-12-01, agencyPersonnel approval repeatedly called detail/listAppendixPackage.
- After the fix, browser verification confirmed one POST per refresh and the user accepted.
## Delivery
- ZenTao was resolved/fixed with fileID 25267.
- Submodule was 3cb1421c0, parent gitlink was 1175f54, and changes were pushed to develop/v3.0.0.


<!-- MEMORY_FIELDS
{
  "category": "work_item",
  "name": "zentao_7153",
  "source_extraction_id": "e89af3197010451c82e4f951e0c5fd15",
  "version": 1,
  "memory_type": "entities"
}
-->
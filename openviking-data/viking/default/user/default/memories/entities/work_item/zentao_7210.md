# ZenTao 7210
ZenTao 7210 removed interest fields from the owner account opening-detail dialog on 2026-12-03.
## Change
- Excluding a template in OpenDetailDialog.vue removed "是否结息/结息类型" from view and edit modes in owner account "开户详情".
- View mode was validated without the fields.
- Edit mode was not tested because of the business state and was replaced by static check plus user confirmation.
## Delivery
- Submodule 7c752d5f was pushed to develop/v2.6.2-suzhufang-maintain.
- The parent pointer was not updated.
- ZenTao was resolved/fixed with fileID 25560.


<!-- MEMORY_FIELDS
{
  "category": "work_item",
  "name": "zentao_7210",
  "source_extraction_id": "e89af3197010451c82e4f951e0c5fd15",
  "version": 1,
  "memory_type": "entities"
}
-->
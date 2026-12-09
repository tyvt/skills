# ZenTao 3034
ZenTao 3034 was a 2026-12-01 zhi2-web-admin change to the lease contract entry detail header.
## Change
- It removed "业务状态" from the lease contract entry detail header while keeping entry number and registration date.
- src/views/presale/leaseContractEntry/detail.vue was changed in headTitleList, with bizStateOptions and getDicts(bizState) cleaned.
## Delivery
- Submodule 6f67c7894 and parent ed3c092f were pushed to develop/v3.0.0.
- The route was /leaseContract/leaseContractRegister/:tableid.


<!-- MEMORY_FIELDS
{
  "category": "work_item",
  "name": "zentao_3034",
  "source_extraction_id": "e89af3197010451c82e4f951e0c5fd15",
  "version": 1,
  "memory_type": "entities"
}
-->
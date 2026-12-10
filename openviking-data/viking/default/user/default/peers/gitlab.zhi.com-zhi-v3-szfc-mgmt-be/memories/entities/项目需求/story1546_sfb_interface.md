# story1546 SUFB Interface Migration（记录）
Zentao story1546 is the Suzhou Real Estate Detection V3 backend requirement for SUFB C-end lease filing and interface migration.

## Scope
- The C-end SUFB housing lease personal filing replaces the original lease one-thing workflow.
- Work covers SUFB user integration interfaces, property verification external interfaces, and a migration interface list based on V0 shiqu-stock-dev and V1 shiqu-dev.
- An early round delivered documents only, with no code changes, no build/test, no live API calls, and no applicable frontend validation gate.
- The second housing-information step must add a co-owner block, and this requirement must be written into the detailed plan.
- On 2026-12-09, property verification became stageable and filing creates BIZ_STATE=0; this supersedes the old first-step no-staging rule and must be written into the detailed plan.

## External Interfaces And Data
- Property verification interfaces: http://spf.szfcweb.com/fymfb/fyhy_1.ashx and http://221.224.132.158:8763/data-open-platform/serviceInterface/remoteData.
- Park return structures are inconsistent; housing-information backfill uses the user-provided external interface response and should follow the old backend repository.
- No new table is added; staging uses T_LEASE_CONTRACT.BIZ_STATE=0, child tables store corresponding data, fields are extended in their own tables, and the channel remains 苏服办 without dictionary extension.
- Duplicate whole-lease validation is OBLIGEE_CARD_NO + LEASE_TYPE=0 + LEASE_END_DATE >= current LEASE_START_DATE + BIZ_STATE in (1,2).

## User And Interface Decisions
- applicantType is added with lessor/lessee values and propagated through LeaseContract, LeaseContractSaveDto, LeaseContractVerificationDto, filing, list, and detail.
- Both lessors and lessees may initiate; property ownership by the initiator is not checked.
- SUFB has only individual users, so both parties are personal; enterprise data and unified social credit codes were removed.
- A separate C-end interface implementation is required because existing leaseContract admin endpoints use @RequiresPermissions("presale:leaseContract:*").
- SUFB SSO follows the V1 /transaction/user/sfb/login reference.

## Development Snapshot
- The latest code was pulled; dev fast-forwarded from 61e3dc4a to 3fa8caf0.
- Zentao records read were zt_story id=1546, zt_storyspec id=1574/1695, and zt_action id=106933.
- C-end code was started in the empty D:/repository/苏州市区租赁一件事H5 repository.


<!-- MEMORY_FIELDS
{
  "category": "项目需求",
  "name": "story1546_sfb_interface",
  "source_extraction_id": "6857f536cf444409870db4778b7e1b6c",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "version": 7,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "项目需求",
  "name": "story1546_sfb_interface",
  "source_extraction_id": "6857f536cf444409870db4778b7e1b6c",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "version": 7,
  "memory_type": "entities"
}
-->
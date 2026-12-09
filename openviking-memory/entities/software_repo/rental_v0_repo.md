# Rental One Thing V0
The V0 Rental One Thing backend repository is the legacy source for stock-house, property-verification, and lease business implementations.

## Access
- Path: `D:/repository/租赁一件事V0`.
- Relevant branch: `origin/shiqu-stock-dev`.
- It must be inspected read-only with `git -C <repo> show origin/<branch>:<path>` or `git grep`; do not checkout or switch branches.

## Property Verification Implementation
- `ZS_StockHouse_Sale/src/main/java/com/zhishusz/modules/suqian/service/impl/SQBDC_ServiceImpl.java:51` sets `QSHY_URL` to the external house-verification endpoint.
- The same service at line 53 configures `shiqu.qlrUrl` for the remote data service.
- `qshy()` uses `resourceId`, `username`, `propertyCertificate`, `searchType=cqzh`, `region`, `idCard`, and `generateKey(MD5)`.
- `postForRes()` and `qshyRemoteResultParser.parse(resStr)` parse responses; `shiqu_qshy()` uses GET through `fyhy_1.ashx`.

## Business Interface Candidates
- Lease-related controller candidates include `LeaseRecordController.java`, `LeaseLesseeController.java`, `LeaseLessorController.java`, `SuqianController.java`, and `ZsShsaleLeaserecordExtendController.java`.


<!-- MEMORY_FIELDS
{
  "category": "software_repo",
  "name": "rental_v0_repo",
  "source_extraction_id": "bc1e1969e82f40d8ac13201b598fa767",
  "version": 1,
  "memory_type": "entities"
}
-->
# LeaseRecordController
V0 Java Spring controller for lease record extraction and lease record CRUD under the /leaseRecord base path.

## Location
- Located in ZS_StockHouse_Sale/src/main/java/com/zhishusz/modules/leaserecord/controller.
- Declared with @RequestMapping(value = "/leaseRecord").

## Extraction Endpoints
- POST /leaseRecord/leaseRecordExtract handles extraction with LeaseRecordVo.
- POST /leaseRecord/leaseRecordExtractv2 handles version 2 extraction with LeaseRecordVo.
- POST /leaseRecord/leaseRecordExtractv3 handles version 3 extraction with LeaseRecordVo.
- POST /leaseRecord/leaseRecordExtractQuery queries extracted records with LeaseRecordH5Dto.
- POST /leaseRecord/leaseRecordExtractList lists extracted records with a LeaseRecordH5Dto query.

## Extracted Record Endpoints
- POST /leaseRecord/leaseRecordExtractSave saves a LeaseRecordEntity.
- POST /leaseRecord/leaseRecordExtractUpdate updates a LeaseRecordEntity.
- POST /leaseRecord/leaseRecordExtractGetById gets an extracted record by id with LeaseRecordH5Dto.

## Main Record Endpoints
- POST /leaseRecord/leaseRecordAdd saves a lease record with LeaseRecordVo.
- POST /leaseRecord/leaseRecordUpdate updates a lease record with LeaseRecordVo.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "java_class",
  "name": "lease_record_controller",
  "source_extraction_id": "0bc042264a98472bb6f77a5d385a1ab6",
  "version": 1,
  "memory_type": "entities"
}
-->
# LeaseLesseeController
V0 Java Spring controller for lease lessee records under the /leaseRecord base path.

## Location
- Located in ZS_StockHouse_Sale/src/main/java/com/zhishusz/modules/leaserecord/controller.
- Declared with @RequestMapping(value = "/leaseRecord").

## Mutation Endpoints
- POST /leaseRecord/lesseeAdd saves a LeaseLesseeEntity.
- POST /leaseRecord/lesseeAddOrUpdate adds or updates a LeaseLesseeEntity.
- POST /leaseRecord/lesseeUpdate updates a LeaseLesseeEntity.
- POST /leaseRecord/lesseeDelete deletes lessees using LeaseLesseeSearchVO.

## Query Endpoints
- POST /leaseRecord/lesseeList queries lessees using LeaseLesseeSearchVO.
- POST /leaseRecord/lesseeInfo gets a lessee by id using LeaseLesseeSearchVO.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "java_class",
  "name": "lease_lessee_controller",
  "source_extraction_id": "0bc042264a98472bb6f77a5d385a1ab6",
  "version": 1,
  "memory_type": "entities"
}
-->
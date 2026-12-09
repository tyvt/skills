# RentCustomController
Java Spring controller exposing Suzhou Yuanqu rent custom APIs under /rent/custom.

## Location
- Located in zhishu-external/src/main/java/com/zhishu/external/suzhou/yuanqu/rentcus/controller.
- Declared with @RequestMapping("/rent/custom").

## Basic Info Endpoints
- POST /rent/custom/subdistrictInfo returns subdistrict information.
- POST /rent/custom/houseTypeInfo returns house type information.
- POST /rent/custom/houseResourceInfo returns house resource information.

## Contract And Deposit Endpoints
- POST /rent/custom/contract/product handles contract product data.
- POST /rent/custom/contract handles contract data.
- POST /rent/custom/deposit handles deposit data.

## Collection Endpoints
- POST /rent/custom/collection/estate handles estate collection data.
- POST /rent/custom/collection/productType handles product type collection data.
- POST /rent/custom/collection/product handles product collection data.

## Foot Mark Endpoints
- POST /rent/custom/footMark/estate handles estate foot marks.
- POST /rent/custom/footMark/productType handles product type foot marks.
- POST /rent/custom/footMark/product handles product foot marks.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "java_class",
  "name": "rent_custom_controller",
  "source_extraction_id": "0bc042264a98472bb6f77a5d385a1ab6",
  "version": 1,
  "memory_type": "entities"
}
-->
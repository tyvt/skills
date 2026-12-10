# 摘要
# RentCustomController
Java Spring controller exposing Suzhou Yuanqu rent custom APIs under /rent/custom.
## Location
- Located in zhishu-external/src/main/java/com/zhishu/external/suzhou/yuanqu/rentcus/controller.
- Declared with @RequestMapping("/rent/custom").
## Basic Info And Contract Endpoints
- POST /rent/custom/subdistrictInfo returns subdistrict information.
- POST /rent/custom/houseTypeInfo returns house type information.
- POST /rent/custom/houseResourceInfo returns house resource information.
- POST /rent/custom/contract/product handles contract product data.
- POST /rent/custom/contract handles contract data.
## Deposit And Collection Endpoints
- POST /rent/custom/deposit handles deposit data.
- POST /rent/custom/collection/estate handles estate collection data.
- POST /rent/custom/collection/productType handles product type collection data.
- POST /rent/custom/collection/product handles product collection data.
## Foot Mark Endpoints
- POST /rent/custom/footMark/estate handles estate foot marks.
- POST /rent/custom/footMark/productType handles product type foot marks.
- POST /rent/custom/footMark/product handles product foot marks.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "java_controller",
  "name": "rent_custom_controller",
  "source_extraction_id": "a8c29f1ae6ce4b0ca5eb7784d827236a",
  "version": 1,
  "memory_type": "entities"
}
-->
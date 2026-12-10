# RentCustomController（实体记录）


# RentCustomController
Java Spring 控制器，在 /rent/custom.

## 位置
- 位于 zhishu-external/src/main/java/com/zhishu/external/suzhou/yuanqu/rentcus/controller.
- 用 @RequestMapping("/rent/custom").

## 基本信息接口
- POST /rent/custom/subdistrictInfo 返回街道（subdistrict）信息.
- POST /rent/custom/houseTypeInfo 返回户型信息.
- POST /rent/custom/houseResourceInfo 返回房源信息.

## 合同与押金接口
- POST /rent/custom/contract/product 处理合同产品数据.
- POST /rent/custom/contract 处理合同数据.
- POST /rent/custom/deposit 处理押金数据.

## 收藏接口
- POST /rent/custom/collection/estate 处理小区收藏数据.
- POST /rent/custom/collection/productType 处理产品类型收藏数据.
- POST /rent/custom/collection/product 处理产品收藏数据.

## 足迹接口
- POST /rent/custom/footMark/estate 处理小区足迹.
- POST /rent/custom/footMark/productType 处理产品类型足迹.
- POST /rent/custom/footMark/product 处理产品足迹.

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
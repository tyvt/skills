# LeaseRecordController（实体记录）


# LeaseRecordController
在 /leaseRecord 基础路径下用于租约记录提取与租约记录 CRUD 的 V0 Java Spring 控制器。

## 位置
- 位于 ZS_StockHouse_Sale/src/main/java/com/zhishusz/modules/leaserecord/controller。
- 使用 @RequestMapping(value = "/leaseRecord") 声明。

## 提取端点
- POST /leaseRecord/leaseRecordExtract 使用 LeaseRecordVo 处理提取。
- POST /leaseRecord/leaseRecordExtractv2 使用 LeaseRecordVo 处理第 2 版提取。
- POST /leaseRecord/leaseRecordExtractv3 使用 LeaseRecordVo 处理第 3 版提取。
- POST /leaseRecord/leaseRecordExtractQuery 使用 LeaseRecordH5Dto 查询提取的记录。
- POST /leaseRecord/leaseRecordExtractList 使用 LeaseRecordH5Dto 查询条件列出提取的记录。

## 已提取记录端点
- POST /leaseRecord/leaseRecordExtractSave 保存一个 LeaseRecordEntity。
- POST /leaseRecord/leaseRecordExtractUpdate 更新一个 LeaseRecordEntity。
- POST /leaseRecord/leaseRecordExtractGetById 按 id 使用 LeaseRecordH5Dto 获取一条提取记录。

## 主记录端点
- POST /leaseRecord/leaseRecordAdd 使用 LeaseRecordVo 保存一条租约记录。
- POST /leaseRecord/leaseRecordUpdate 使用 LeaseRecordVo 更新一条租约记录。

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
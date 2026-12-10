# LeaseLessorController（实体记录）


# LeaseLessorController
用于租约出租方记录的 V0 Java Spring controller，位于 /leaseRecord 基础路径下。

## 位置
- 位于 ZS_StockHouse_Sale/src/main/java/com/zhishusz/modules/leaserecord/controller。
- 通过 @RequestMapping(value = "/leaseRecord") 声明。

## 观察到的端点
- POST /leaseRecord/lessorAdd 保存一个 LeaseLessorEntity。
- POST /leaseRecord/lessorAddOrUpdate 新增或更新一个 LeaseLessorEntity。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "java_class",
  "name": "lease_lessor_controller",
  "source_extraction_id": "0bc042264a98472bb6f77a5d385a1ab6",
  "version": 1,
  "memory_type": "entities"
}
-->
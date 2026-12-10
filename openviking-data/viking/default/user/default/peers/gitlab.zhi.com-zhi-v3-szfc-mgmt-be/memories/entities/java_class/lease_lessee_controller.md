# LeaseLesseeController（实体记录）


# LeaseLesseeController
在 /leaseRecord 基础路径下处理租赁承租人记录的 V0 Java Spring 控制器。

## 位置
- 位于 ZS_StockHouse_Sale/src/main/java/com/zhishusz/modules/leaserecord/controller。
- 通过 @RequestMapping(value = "/leaseRecord") 声明。

## 变更端点
- POST /leaseRecord/lesseeAdd 保存 LeaseLesseeEntity。
- POST /leaseRecord/lesseeAddOrUpdate 新增或更新 LeaseLesseeEntity。
- POST /leaseRecord/lesseeUpdate 更新 LeaseLesseeEntity。
- POST /leaseRecord/lesseeDelete 使用 LeaseLesseeSearchVO 删除承租人。

## 查询端点
- POST /leaseRecord/lesseeList 使用 LeaseLesseeSearchVO 查询承租人。
- POST /leaseRecord/lesseeInfo 使用 LeaseLesseeSearchVO 按 id 获取承租人。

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
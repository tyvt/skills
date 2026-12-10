
# 租赁一件事 V0
租赁一件事 V0 后端仓库是 stock-house（库存房）、产权核验与租赁业务实现的遗留代码来源。

## 访问
- 路径：`D:/repository/租赁一件事V0`。
- 相关分支：`origin/shiqu-stock-dev`。
- 必须以只读方式检查，使用 `git -C <repo> show origin/<branch>:<path>` 或 `git grep`；不要 checkout 或切换分支。

## 产权核验实现
- `ZS_StockHouse_Sale/src/main/java/com/zhishusz/modules/suqian/service/impl/SQBDC_ServiceImpl.java:51` 将 `QSHY_URL` 设为外部房屋核验端点。
- 同一服务在第 53 行为远程数据服务配置 `shiqu.qlrUrl`。
- `qshy()` 使用 `resourceId`、`username`、`propertyCertificate`、`searchType=cqzh`、`region`、`idCard` 和 `generateKey(MD5)`。
- `postForRes()` 与 `qshyRemoteResultParser.parse(resStr)` 解析响应；`shiqu_qshy()` 通过 `fyhy_1.ashx` 使用 GET。

## 业务接口候选
- 租赁相关 controller 候选包括 `LeaseRecordController.java`、`LeaseLesseeController.java`、`LeaseLessorController.java`、`SuqianController.java` 和 `ZsShsaleLeaserecordExtendController.java`。


<!-- MEMORY_FIELDS
{
  "category": "software_repo",
  "name": "rental_v0_repo",
  "source_extraction_id": "bc1e1969e82f40d8ac13201b598fa767",
  "version": 1,
  "memory_type": "entities"
}
-->
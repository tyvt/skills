# LeaseContractSaveDto
`LeaseContractSaveDto` 是 Story1546-cend 工作树 zhi3-presale 模块的租赁合同备案信息保存对象。

## 定位
- 路径 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\domain\LeaseContractSaveDto.java`；包 `com.zhishu.presale.leaseContract.contract.domain`；注释作者 `zhishu`、日期 2026-10-12。
- 类注释说明“租赁合同备案 - 信息备案保存对象”；房源信息由产权核验带出且后端已落库，不接受前端覆盖；仅接收租赁信息+附件；出租人/承租人通过独立子表接口操作。

## 字段
- `applicantType` 为申请身份（1出租人/2承租人，Story1546 C端苏服办个人用户发起身份）；`applicantUserId` 为 C端隔离键，由后端 `currentUserId()` 注入，前端无需传。
- `leaseContractId` 为产权核验通过后返回的主数据ID；`signDate` 为合同签订日期；`leaseStartDate` 为租赁开始日期；`leaseEndDate` 不传则按租赁开始日期+合同签订月数自动计算。
- `leaseMouths` 为合同签订月数（1-12）；`monthlyRent` 为月租金（元，>=0，保留2位小数）；`paymentMethodPay` 为租金支付方式-付（月）；`paymentMethodLock` 为租金支付方式-押（月）。
- `leaseType` 为字典 `lease_type`：0整租、1分租（原合租）、2集宿、3按床位；其中2/3已停用，仅兼容历史数据。`rentalArea` 为出租面积（m2，>0且<=建筑面积，保留2位小数）；`remark` 为备注。
- `attachmentList` 为附件ID列表（房产证/产权人身份证正反面/住房租赁合同/其他材料），前端先调 `t_appendix` 上传拿到 `appendixIds` 再随单据提交挂载，`busCode=zlhtba`；`lessorList`/`lesseeList` 为出租方/承租方全量列表。

## 必填与约束
- `leaseContractId`、`signDate`、`leaseStartDate`、`leaseMouths`、`monthlyRent`、`paymentMethodPay`、`paymentMethodLock`、`leaseType`、`rentalArea` 为 required；`leaseEndDate` 与 `remark`/`attachmentList` 非必填；`lessorList`/`lesseeList` 整组替换。
- `leaseEndDate` 为空时服务层按开始日期+签订月数自动计算，规则为开始日期+月数-1天；`monthlyRent` 需>=0并保留2位，`rentalArea` 需>0且<=建筑面积并保留2位。
- 2026-12-12 确认 `LeaseContractSaveDto` 没有 `currentStep` 字段，前端传 `currentStep:'property'` 会被 Jackson 忽略；不能依赖该 DTO 接收分步暂存步骤。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "租赁备案C端技术",
  "name": "lease_save_dto",
  "source_extraction_id": "61a00aaf1df14483a17572bf30fe6f8e",
  "version": 1,
  "memory_type": "entities"
}
-->
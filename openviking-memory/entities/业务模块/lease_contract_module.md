# 租赁合同录入备案模块
zhi3-presale 的租赁合同（录入/备案）模块按菜单分两条业务线，共用 t_lease_contract 与同一单据，仅以 BIZ_STATE 区分。

## 业务线
- 租赁合同录入（无审批流）：新增先产权核验，通过后生成主数据+出租人数据并返回主数据 ID leaseContractId。
- 录入详情页保存租赁信息/出租人/承租人/附件上传，落待提交数据；entryPage 列表见全部有效数据。
- 租赁合同备案（有审批流）：新增弹窗从待提交录入数据中挑选，selectableEntryPage 不再显示已备案/正在备案数据。
- 备案提交后发起 Flowable，由主管部门（板块住建）审核，审核通过后打印备案证明；page 列表仅见审核中/已备案。
- 要件附件上传/查询/删除由前端直调 common-framework 的 t_appendix 服务，通过 busCode=zlhtba 关联业务单据。

## 接口与校验
- propertyRightVerification：POST /presale/leaseContract/propertyRightVerification，权限 presale:leaseContract:add；调用不动产房产查验接口，校验房屋存在且用途为住宅，通过后创建备案主数据+出租人数据并返回 leaseContractId。
- 产权核验业务异常：房屋信息不存在提示「该房源信息不存在，请输入正确的产权信息」；非住宅提示「该房源为非住宅，不可申请备案」。
- 录入页直建保存（禅道2555）一次性提交房源信息、租赁信息、共有人、新上传要件；服务端按三方产权核验建档→要件挂载→租赁信息保存校验→共有人整组落库顺序处理。
- 直建保存全程同一事务，任一步失败整体回滚，成功返回 leaseContractId；原 propertyRightVerification 接口保留。
- 文件：zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/controller/LeaseContractController.java；类注释作者 zhishu，日期 2026-10-12。

<!-- MEMORY_FIELDS
{
  "category": "业务模块",
  "name": "lease_contract_module",
  "source_extraction_id": "e3e886a7dbd64edeb37e7d378045468c",
  "version": 1,
  "memory_type": "entities"
}
-->
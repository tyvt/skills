# 租赁合同备案模块接口结构
Story1546 C端租赁合同备案相关的后端控制器路径、业务线划分与前端 C 端 API 约定。

## 后端控制器
- 基础路径：合同 /presale/leaseContract、出租人 /presale/leaseContract/lessor、共有人 /presale/leaseContract/coOwner、承租人 /presale/leaseContract/lessee、注销 /presale/leaseContractCancel。
- /presale/leaseContract/propertyRightVerification 做三方产权核验，通过后建档返回 leaseContractId。
- 原 2423 直注销接口 /presale/leaseContract/cancelRecord 已按需求下线。

## 业务线
- LeaseContractController 中租赁合同录入（无审批流）与租赁合同备案（Flowable 审批流，主管部门板块住建审核通过后打印备案证明）两条业务线共用 t_lease_contract 表、以 BIZ_STATE 区分。
- 录入页直建保存（禅道2555）在同一事务内完成三方产权核验建档、要件挂载、租赁信息校验、共有人整组落库。
- 要件附件由前端直调 common-framework 的 t_appendix 服务，通过 busCode=zlhtba 关联业务单据。

## C端隔离
- applicantUserId 是 C 端“我的租赁”隔离键（String，可空）：为 null 时不过滤返回全量，SSO 接管后写真实用户ID自动隔离；禁止用 CREATE_USER 作隔离键。

## 前端 API
- C 端前端为 D:\repository\苏州市区租赁一件事H5，API 文件 src/api/leaseContract.js 前缀 /leaseContract/c，按登录态隔离且前端不传 userId。
- API 含 loginByTicket、propertyRightVerification、verificationInfo、save、detail、mine、submit、certificate、extensionSave。
- lessee/lessor 提供 list/add/update/delete，coOwner 提供 save/list。

<!-- MEMORY_FIELDS
{
  "category": "代码模块",
  "name": "lease_contract",
  "source_extraction_id": "6a2424b81b0c49b589f2090679592ad9",
  "version": 1,
  "memory_type": "entities"
}
-->
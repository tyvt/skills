# 租赁合同提交校验与流程
记录 LeaseContractServiceImpl.submit 的提交校验、产权复核与审批分支，供 C 端和 PC 端共用提交接口排查。

## 前置校验
- `/leaseContract/c/submit` 由 `LeaseContractServiceImpl.submit(SubmitInfoDto)`（L1281）处理；id 必填（=leaseContractId）。
- detail 必须存在且 bizState=PENDING_SUBMIT；执行 assertFilledForSubmit、checkRecordAttachments。
- verifyAndStoreBdcData：禅道2555要求提交时调不动产查验接口复核产权；无返回数据中断提交，有数据时三方报文 JSON 落库，供审核页【产权校验】按钮比对。
- deptId 由 convertAdministrativeArea(administrativeArea) 转换。
- 抽检中基础校验失败项为 id、detail、bizState。

## 审批分支
- startProcessInstance 后 endTime 非 null 为单轮审批终审通过，走 finishFiled。
- 否则置 BIZ_STATE=READ_COMMITTED、APPROVE_STATE=IN_APPROVAL，并 syncChildrenState。


<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "lease_submit_validation",
  "source_extraction_id": "617a3517e9cf428fa452f30724e3b78b",
  "version": 1,
  "memory_type": "entities"
}
-->
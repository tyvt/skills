
# 租赁合同取消审批规则
租赁合同取消审批流程以 busCode zlhtzxaq 开始，并在提交前校验材料.

## 提交
- LeaseContractCancelController and LeaseContractCancelService 表明，提交以 busCode=zlhtzxaq 进入审批流程，并在提交前检查取消材料是否已上传.
- LeaseContractCancelServiceImpl 表明，提交时以 busCode=zlhtzxaq, BIZ_STATE=1 表示待审核， APPROVE_STATE=1 表示审核中.
- 提交校验顺序为：待办单据、租赁合同仍在备案、取消材料已上传，然后启动 Flowable.
- service 把 dto.getBusCode() 与 LeaseContractCancelConstant.FLOW_BUS_CODE.

## 审批处理
- The service 设置 FlowableConstants.ApproveState.IN_APPROVAL 在审批处理期间.
- 它按 FlowableConstants.ApprovalResults.NORMAL 以及 REJECT or REJECT_TO_INITIATOR.
- 对于驳回路径，它设置 FlowableConstants.ApproveState.REJECT.

## 代码位置
- 规则出现在 LeaseContractCancelController, LeaseContractCancelService, and LeaseContractCancelServiceImpl 包下的 leaseContract/cancel 中.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "code_flow",
  "name": "cancel_approval_rules",
  "source_extraction_id": "d3fd653b046c4b94896d3b12722c9030",
  "version": 1,
  "memory_type": "entities"
}
-->
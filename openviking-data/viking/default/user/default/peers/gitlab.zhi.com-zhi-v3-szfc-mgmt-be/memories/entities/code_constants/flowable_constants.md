# Flowable Constants（记录）
FlowableConstants.java defines approval result, approval state, and document state codes used by the lease contract code.

## Approval Results
- Observed ApprovalResults codes include STOP = 6 (终止), WITHDRAW = 7 (撤回), REVOKE = 8 (撤销备案), and REJECT_TO_INITIATOR = 9 (驳回至起始节点).

## ApproveState
- PENDING_APPROVAL = 0, IN_APPROVAL = 1, FINISHED = 2, REJECT = 3, WITHDRAW = 4, and REPEAL = 5.
- STOP = 8 and REJECT_TO_INITIATOR = 9 are also ApproveState codes.
- The comment describes approval states as 0 pending review, 1 in review, 2 completed/filed, 3 rejected, 4 withdrawn, and 5 revoked.

## BizState
- PENDING_SUBMIT = 0, READ_COMMITTED = 1, FINISHED = 2, and TERMINATION = 3.
- The comment describes document states as 0 pending submit, 1 submitted/in review, 2 filed, and 3 terminated.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "code_constants",
  "name": "flowable_constants",
  "source_extraction_id": "d3fd653b046c4b94896d3b12722c9030",
  "version": 1,
  "memory_type": "entities"
}
-->
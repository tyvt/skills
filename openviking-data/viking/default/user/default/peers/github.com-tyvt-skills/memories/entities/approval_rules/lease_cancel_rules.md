# 摘要
# Lease Contract Cancel Approval Rules
The lease-contract cancellation approval flow starts with busCode zlhtzxaq and validates materials before submission.
## Submission
- LeaseContractCancelController and LeaseContractCancelService say submission enters the approval flow with busCode=zlhtzxaq and checks that cancellation materials were uploaded before submit.
- LeaseContractCancelServiceImpl says on submit it starts Flowable with busCode=zlhtzxaq, BIZ_STATE=1 pending review, and APPROVE_STATE=1 in review.
- The submit validation sequence is pending document, lease contract still filed, cancellation materials uploaded, then Flowable start.
- The service checks dto.getBusCode() against LeaseContractCancelConstant.FLOW_BUS_CODE.
## Approval Handling
- The service sets FlowableConstants.ApproveState.IN_APPROVAL during approval handling.
- It branches on FlowableConstants.ApprovalResults.NORMAL and on REJECT or REJECT_TO_INITIATOR.
- For rejection paths it sets FlowableConstants.ApproveState.REJECT.
## Code Locations
- Rules appear in LeaseContractCancelController, LeaseContractCancelService, and LeaseContractCancelServiceImpl under the leaseContract/cancel package.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "approval_rules",
  "name": "lease_cancel_rules",
  "source_extraction_id": "a8c29f1ae6ce4b0ca5eb7784d827236a",
  "version": 1,
  "memory_type": "entities"
}
-->
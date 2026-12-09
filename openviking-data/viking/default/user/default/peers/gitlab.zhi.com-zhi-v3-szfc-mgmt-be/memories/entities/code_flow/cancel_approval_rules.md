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
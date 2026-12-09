# Lease Contract Cancel Attachment Rules
The lease-contract cancellation module uses busCode zlhtzxaq for both Flowable and attachment configuration.

## Configuration
- LeaseContractCancelConstant.FLOW_BUS_CODE is zlhtzxaq.
- The process uses SYS_FLOW_CONFIG.BUS_CODE = zlhtzxaq, and approval passing sets the lease contract to invalid.
- The attachment config uses T_APPENDIX_CONFIG.BUS_CODE = zlhtzxaq for cancellation materials, with config ID 21005 and busId = cancellation application ID.
- The comment says the process and attachment share one busCode, matching the filing module zlhtba.

## Upload And Binding
- LeaseContractCancelSaveDto says the frontend uploads attachment IDs through t_appendix using busCode zlhtzxaq.
- LeaseContractCancelController says attachments submitted with the form are rebound by the server to the cancellation application ID on save.
- LeaseContractCancelServiceImpl says materials are maintained immediately through the platform common interface with busCode+busId upload binding and removeBatch deletion.

## Response Behavior
- LeaseContractCancelPageVo says detail responses return cancellation-material attachments with busCode=zlhtzxaq and busId=application ID.
- LeaseContractCancelPageVo says list responses return an empty attachment collection.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "code_flow",
  "name": "cancel_attachment_rules",
  "source_extraction_id": "d3fd653b046c4b94896d3b12722c9030",
  "version": 1,
  "memory_type": "entities"
}
-->
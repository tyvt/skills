# Lease Contract Flow Config Rows（记录）
The SYS_FLOW_CONFIG query returned two lease-contract-related flow rows.

## Filing Flow
- BUS_CODE zlhtba uses SUBMIT_API presale/leaseContract/submit.
- BUS_CODE zlhtba uses APPROVAL_API presale/leaseContract/approval.
- BUS_CODE zlhtba uses PROC_DEF_ID process_68xcwhhq:29:a250bea2-b58e-11f1-a2a2-86f17b79805a and FLOW_NAME 一审（区县审批）.

## Cancellation Flow
- BUS_CODE zlhtzxaq uses SUBMIT_API /presale/leaseContractCancel/submit.
- BUS_CODE zlhtzxaq uses APPROVAL_API /presale/leaseContractCancel/approval.
- BUS_CODE zlhtzxaq uses the same PROC_DEF_ID process_68xcwhhq:29:a250bea2-b58e-11f1-a2a2-86f17b79805a and FLOW_NAME NULL.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "database_schema",
  "name": "lease_flow_configs",
  "source_extraction_id": "d3fd653b046c4b94896d3b12722c9030",
  "version": 1,
  "memory_type": "entities"
}
-->
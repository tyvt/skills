# LeaseContractCoOwnerServiceImpl（实体记录）
LeaseContractCoOwnerServiceImpl.java controls co-owner editability for lease contracts.

## Location
- The file path is D:\repository\苏州市房地产检测V3后端仓库\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\coOwner\service\impl\LeaseContractCoOwnerServiceImpl.java.

## Editability Rule
- The service imports FlowableConstants.
- Co-owner data is editable when the master bizState is FlowableConstants.BizState.PENDING_SUBMIT or the master approveState is FlowableConstants.ApproveState.REJECT.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "code_service",
  "name": "coowner_service",
  "source_extraction_id": "d3fd653b046c4b94896d3b12722c9030",
  "version": 1,
  "memory_type": "entities"
}
-->
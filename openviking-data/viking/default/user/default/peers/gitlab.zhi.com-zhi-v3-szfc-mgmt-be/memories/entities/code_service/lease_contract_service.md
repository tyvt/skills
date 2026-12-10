# LeaseContractServiceImpl（实体记录）
LeaseContractServiceImpl.java is the lease-contract filing service implementation in the zhi3-presale module.

## Location And Imports
- The file path is D:\repository\苏州市房地产检测V3后端仓库\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\service\impl\LeaseContractServiceImpl.java.
- Imports include RemoteFlowDefinitionService, FlowableConstants, ApprovalInfoDto, SubmitInfoDto, ApprovalInfoVo, SubmitInfoVo, LeaseContractChannelEnum, and BdcVerificationClient.

## Filing State Rules
- The comment states BIZ_STATE values are PENDING_SUBMIT / READ_COMMITTED / FINISHED and APPROVE_STATE values are PENDING_APPROVAL / IN_APPROVAL / FINISHED / REJECT / WITHDRAW.
- The comment says backend-created filings use LeaseContractChannelEnum.WINDOW (窗口登记).
- The code sets entity channel to LeaseContractChannelEnum.WINDOW and bizState to FlowableConstants.BizState.PENDING_SUBMIT.
- The code also sets PENDING_SUBMIT on lessor and item states; one lessor PENDING_SUBMIT line appears commented out.

## BDC Verification Data
- The service checks whether entity.getBdcVerifyData() is blank and formats entity.getBdcVerifyTime() with DateUtils.YYYY_MM_DD_HH_MM_SS.
- It parses entity.getBdcVerifyData() into JSONObject, handles a null bdcData, and reads JSONArray fwArray from key fwlist.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "code_service",
  "name": "lease_contract_service",
  "source_extraction_id": "d3fd653b046c4b94896d3b12722c9030",
  "version": 1,
  "memory_type": "entities"
}
-->
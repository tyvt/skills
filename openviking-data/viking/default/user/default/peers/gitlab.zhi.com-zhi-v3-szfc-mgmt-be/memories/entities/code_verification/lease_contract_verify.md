# LeaseContract Verification Details
Code-verification anchors confirmed for story1546 lease contract behavior in the backend worktree.

## Ownership Checks
- LeaseContractServiceImpl.java lines 208-210 only checks area RD, certificate number, and rights-holder certificate number.
- That logic never checks whether the property belongs to the initiator, so C-end can reuse it without ownership-check changes.

## Organization Branches
- LeaseContractServiceImpl.java lines 171-179 branches by login ORGAN_TYPE.
- For lease institutions, the property owner is the institution name, certificate type is fixed to 08 (unified social credit code), and the lessor table gets one fixed "unit" row.
- For agency institutions, the right holder matching the input certificate number is selected, or the first returned right holder if none matches, and all returned individual right holders are written to the lessor table.
- C-end must fix the individual-rights-holder branch.

## Admin Controller
- The admin LeaseContractController is in the story1546 worktree at zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/controller/LeaseContractController.java and uses @RequestMapping("/presale/leaseContract").
- It exposes /propertyRightVerification, /loginOrganInfo, /directCreate, /propertyRightCompare, /save, /detail, /delete, /submit, /approval, /extensionSave, /printRecordCertificate, and /regenerateRecordCert.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "code_verification",
  "name": "lease_contract_verify",
  "source_extraction_id": "6857f536cf444409870db4778b7e1b6c",
  "version": 1,
  "memory_type": "entities"
}
-->
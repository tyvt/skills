# 摘要
# Story1546 C-End API Design Document
Design document describing C-end lease contract filing APIs for Story1546.

## Location
- Observed in the Suzhou real estate detection V3 backend repository as the Story1546 C-end API design document.

## My Filings Endpoint
- Section 3.6 defines the my-filing homepage with four-state counts and an application list.
- The POST request uses optional MineQueryDto fields pageNum and pageSize, defaulting to 1 and 10, plus bizState filtering.
- The response includes JsonResult<MineVo> with counts for pending submission, under review, filed, and rejected, all filtered by APPLICANT_USER_ID.
- List items include leaseContractId, houseAddress, statusLabel, applicantType, regionName plus houseAddress, applyDate, leasePeriod, and recordContractCode.
- Empty lists return normally with no error code.

## Submit Endpoint
- Section 3.7 defines POST /leaseContract/c/submit to submit a filing application.
- Input is SubmitInfoDto with id as Long, agreementChecked as Boolean, and necessary fields matching admin submit.
- Submission validates lease information, both parties' information, attachments, agreement selection, and field cross-checks, generates a contract number, advances the process, and does not check house ownership by the initiator.
- Duplicate whole-lease detection uses OBLIGEE_CARD_NO, LEASE_TYPE=0, an existing LEASE_END_DATE on or after the new LEASE_START_DATE, and BIZ_STATE in 1 or 2.
- Duplicate hits return code DUPLICATE with the existing recordContractCode and statusLabel; incomplete requirements return INCOMPLETE with missing-item details.

## Party Information Endpoints
- Section 3.8 defines POST add, update, delete, and list endpoints under /leaseContract/c/lessee/* and /leaseContract/c/lessor/*.
- Inputs use LeaseContractLesseeSaveDto and LeaseContractLessorSaveDto, with leaseContractId required and record ID required only for updates; visible fields include name and sex.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "api_design_document",
  "name": "story1546_api_design",
  "source_extraction_id": "00543238317d46c4b9d28f7fb30edf24",
  "version": 1,
  "memory_type": "entities"
}
-->
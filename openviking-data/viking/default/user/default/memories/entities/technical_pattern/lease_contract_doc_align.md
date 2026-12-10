# Lease Contract Filing Frontend API Doc Alignment（记录）
苏州市房地产监测V3 aligned lease-contract frontend logic with the "租赁合同备案-前端对接文档".

## Property Verification and List Fields
- Submission now uses `administrativeArea` with dictionary `ECONOMIC_INSTITUTIONS_REGION` instead of RD-series `regionCode`.
- The dropdown excludes the "全部" filter option (`dictValue = 0`).
- Industrial park certificate diagrams still switch on 工业园区 (dictionary value `9`).
- Administrative areas in lists and details use `administrativeArea` plus dictionary rendering first, with `regionCode` as fallback when that field is absent.
- Lease information sends monthly rent only as `monthlyRent`, not `contractAmount`.

## Lessor and Lessee Subtables
- Lists and certificate displays read `lessorType` / `lesseeType` while remaining compatible with old `partyType`.
- Saved data sends only API fields and removes extra `partyType`.

## Constants and Integration
- `leaseContractConstants.js` was updated with the administrative-area dictionary, industrial-park constant, and `filterAdministrativeAreaOptions`.
- E2E mocks and assertions were changed to check `administrativeArea: '9'` for the industrial park and similar values.

## Validation and Ownership
- Audit status was valid and was last checked at 2026-11-28T00:45:04+08:00.
- A check found `companyCancel.js-6/11/20` using `administrativeArea` plus dictionary `ECONOMIC_INSTITUTIONS_REGION`, matching the agreement.
- Verification evidence: extracted source=cursor, project=苏州市房地产监测V3.
- Involved files: `leaseContractConstants.js`, `PropertyVerifyDialog.vue`, `index.vue`, `detail.vue`, `PartyTable.vue`, `PartyDialog.vue`, `lease-contract-mocks.js`, `lease-contract-real-api-flow.spec.js`, and the API document; project: 苏州市房地产监测V3; source session ID: 6631c584-2e4d-4124-840c-3e4918698ae7; code baseline: none.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "lease_contract_doc_align",
  "source_extraction_id": "dc894913bd594dfcaeb7341f5b49da92",
  "version": 2,
  "memory_type": "entities"
}
-->
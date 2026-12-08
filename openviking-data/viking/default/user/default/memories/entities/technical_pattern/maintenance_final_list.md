# Maintenance Final Settlement List
zhi2-web-admin's maintenance final settlement list is implemented under `src/views/maintenance/final` and controls final-stage project queries, summaries, and deletion.

## Files
- `index.vue` is the 372-line list page and `detail.vue` is the 1,078-line detail/form page; the components directory contained `CreateContractDialog.vue`, `feeApplyDialog.vue`, `feeCustomTypeDialog.vue`, `feeCustomTypeTable.vue`, `feeShareTable.vue`, `finalDetailTable.vue`, `projectFeeApplyTable.vue`, `publicityTable.vue`, `voteTable.vue`, and `VoteTip.vue`.
- `index.vue` declares component `MaintenanceProject`, `moduleName: 'maintenance'`, `businessName: 'maintenanceProject'`, and `pageType: PAGE_TYPE.FINAL`; it imports `listMixins`, `currencyFormatter`, `PAGE_TYPE` from constants, and `CURRENT_STATE` from `../components/enum.js`.

## Query And Filters
- Search form fields are `keyword`, `declareType`, `sortId`, `bizState`, and `selectedCurrentState`; `selectedCurrentState` remains undefined by default.
- The list defaults to `currentState: CURRENT_STATE.FINAL` and `hasAfter: true` so projects before final filing do not enter the settlement list with stale `bizState=2`.
- `getQueryParams()` reapplies the FINAL fallback when `currentState` is empty; `handleCurrentStateChange(val)` uses exact matching with `hasAfter: false` when a node is selected and restores the fallback when cleared.
- `initDict()` filters `MF_CURRENT_STATE` options to `dictValue >= '08'` and processes `facilityDefinition/listTree` so only level 2 is selectable while levels 1 and 3 are disabled.

## Columns And Actions
- Columns include maintenance project code/name, object category, declare type dict `homeland_mainten_type`, complex name/address, `objectNum`, budget/final/maintain/third/account/self-raised amounts, `recordTime`, `currentState` dict `MF_CURRENT_STATE`, `recordUser`, and `bizState` dict `BIZ_STATE`.
- Summary props are `objectNum`, `totalAmountY`, `totalAmountJ`, `maintainFeeAmountJ`, `thirdFeeAmountJ`, `shareWihtoutRaiseAmountJ`, and `shareRaiseAmountJ`; `showMethod()` renders subtotals, with `objectNum` rounded for `zh-CN` and amounts via `amountFormatter`.
- `getList()` ignores stale requests using `listRequestId`, stores `response.summary`, and refreshes table layout after loading.
- `handleDelete(row)` overrides deletion with POST `/maintenance/maintenanceProject/deleteFinal`, header `Zs-Method: delete`, then refreshes the list, clears selection, and shows success.
- In `views/maintenance/constants/index.js`, `MF_BUSINESS_TYPE.FINAL` is `'1'` and `PAGE_TYPE.FINAL` is `'3'`; `CURRENT_STATE` in `../components/enum.js` has `FINAL: '08'`, `DISBURSE: '09'`, and `END: '10'`.


<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "maintenance_final_list",
  "source_extraction_id": "9c19a35e18d1466bacb3d6991e801952",
  "version": 1,
  "memory_type": "entities"
}
-->
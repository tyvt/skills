# OperationBtnGroup（实体记录）


# OperationBtnGroup
OperationBtnGroup is a Vue component in zhi2-web-admin that manages submission behavior for G-side forms.

## Submit Binding
- 于 2026-12-10, G-side `D:\repository\苏住房G\zhi2-web-admin\src\components\OperationBtnGroup\index.vue` passed `busCode`, computed from `router.currentRoute.meta.busCode`, as `:bus` to `ZsSubmit`, plus `:business-name="btnBusiness"` and `:form="form"`; `handleSubmit()` triggered `after-submit`.
- `flowBusCode` came from `resolveFlowApiBusCode(this.$route, this.busCode)`, preferring pending task busCode and falling back to menu busCode.
- Approval used `getApprovalApi` and `ensureFlowConfigured` on `flowBusCode`.

## Submit States
- `plainSubmit` boolean prop (default false) made submission use a plain button that only triggered `submit` and did not start the approval flow.
- `isSubmittable` checked state when `submitStates` was configured (including stateValue), otherwise used the older `bizState==0` logic.


<!-- MEMORY_FIELDS
{
  "category": "code_module",
  "name": "operation_btn_group",
  "source_extraction_id": "5b1fd434ea524a6cabad57222bc7ac96",
  "version": 1,
  "memory_type": "entities"
}
-->
# Delete ID Mismatch
In planChange, `AppropriateTable.vue` reads `planDetailId` from selected rows while the backend returns `fundPlanDetailId`, so delete sends `[null]` and the row remains.

## Root Cause
- `src/views/supervision/unblock/planChange/detail.vue:92` binds `<AppropriateTable>` with `v-bind="planChangeTableApis"`.
- `AppropriateTable.vue` builds delete IDs via `selection.map(item => item.planDetailId)` (seen in a git diff at lines 66-67); the backend field is `fundPlanDetailId` (`FundPlanDetail::getFundPlanDetailId`), so the mapped value is undefined and serialized as `[null]`.
- `FundPlanDetailServiceImpl.deleteByIds` (line 196) returns false only for null or empty lists; a list containing null is non-empty, so `in(fundPlanDetailId, [null])` matches nothing and returns true with HTTP 200 while the row stays.

## planChange Table Config
- `planChangeTableApis` at detail.vue:210-219: buildUrl `/prefund/regBuild/selectListByFundPlanChange`, mainId `fundPlanChangeId`, saveUrl `/prefund/changedetail/update`, addTableUrl `/prefund/changedetail/add`, listUrl `/prefund/changedetail/page`.
- Backend delete is a soft delete that sets `theState` to `DataConstants.TheState.DELETED`.

## Verification Notes
- Root cause was established statically from source; browser reproduction on UAT (http://localhost:8103) was abandoned because the agent-browser CLI hung twice for 120s.
- A fix plan was being written from `plan/TEMPLATE.md` in session bug7312; no code fix was applied in this session.


<!-- MEMORY_FIELDS
{
  "category": "bug_root_cause",
  "name": "delete_id_mismatch",
  "source_extraction_id": "4b57689647934eb3849cacf632d0fe6c",
  "version": 1,
  "memory_type": "entities"
}
-->
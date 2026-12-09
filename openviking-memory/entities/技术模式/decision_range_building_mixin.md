# decisionRangeBuildingSelectMixins Household and Select-All Consistency
Huishan Phase II G owner-autonomy select-all-buildings mixin with three consistency defects and fix conventions for `exist` households and select-all state, applied to multiple RangeTable components sharing the mixin.

## Audit and Scope
- Audit status is valid; last checked 2026-11-28T14:02:42+08:00; verdict: `decisionRangeBuildingSelectMixins.js` contains `initHouseChecked` at line 250 and is mixed into multiple `DecisionRangeTable` components, so the description is true.
- Project: Huishan Phase II G; source session: `da4d5f02-fc36-4e8c-8717-0c4503f50d5e`; code baseline: `289cc30`; verification evidence: extracted source=cursor project=Huishan Phase II G.
- Affected files: `autonomy/mixins/decisionRangeBuildingSelectMixins.js`, `zs-select-dialog.vue`, `autonomy/general/components/DecisionRangeTable.vue`, `autonomy/multiply/components/DecisionRangeTable.vue`, `autonomy/election/components/apply/RangeTable.vue`, `autonomy/preparatoryApply/components/preparatoryRangeTable.vue`.
- Review findings: session da4d5f02 rated HIGH "child internal state drives parent computed", HIGH "`exist` households are marked selected and enter the submission set", and MEDIUM "button semantics are unclear when no selectable households exist"; `009.md` also noted the same class of `exist` and `$refs.treeData` risk.

## Submission Set Issue
- `initHouseChecked` forced `checked='1'` for `exist==1`, while `setData`/`handlePick` collected `checked==1/'1'` without excluding `exist`; after a user toggled a building, already-in-scope households could enter `batchAdd` again.
- Fix: add `if (house.exist == 1) return` where results are collected, and do not mark `exist` households as selected for select-all semantics.

## Select-All Label Issue
- `isAllBuildingsSelected` read `$refs.dialog?.treeData` and deep `house.checked`; Vue 2 child-tree changes may not trigger parent computed rerendering, so the label could lag.
- Fix: call `$forceUpdate()` at the end of `toggleSelectAllBuildings` or the selection callback, or have the dialog `$emit('selection-change')` and recalculate, or lift the state to parent data.

## No Selectable Households
- When all households had `exist==1` or the tree was empty, the computed value returned false, but the button still showed "select all buildings" and clicking it did nothing.
- Fix: add `hasSelectableBuildings` and disable or hide the button when no selectable households exist.

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "decision_range_building_mixin",
  "source_extraction_id": "1fab334e53d746d896da232fe863285e",
  "version": 2,
  "memory_type": "entities"
}
-->
# Form And State Patterns
This card records Su Housing G form-mode and business-state patterns from the former technical pattern index.

## Form Mode
- detail_readonly_dual: child-table readOnly checks both formMode and bizState; only edit plus draft is actionable.
- showsave_formmode: showSave in operation-btn-group is limited to formMode == 'edit'.
- fee_declare_submit_edit_only: showSubmit is controlled by formMode and is hidden during edit.
- company_founding_asset_validation: companyManagement/detail.vue makes foundingDate and registeredAssets mandatory.
- bulk_import_feemode: bulkImportDialog requires feeMode; otherwise the flow is blocked.

## Business State
- rectification_bizstate_default: rectificationNotice index defaults bizState to undefined.
- company_change_bizstate_multivalue: companyChange must not use the multivalue bizState string '1,2'.
- complex_change_bizstate_default: complexChange index defaults bizState to undefined with an "all" placeholder.
- bizstate_search_bug: zs-search-form has a global multiple-flip history.
- bizstate_dict_fix: regulatory account list uses the biz_state dictionary to fix swapped filed/under-review filters.


<!-- MEMORY_FIELDS
{
  "category": "su_housing_g_tech",
  "name": "form_state_patterns",
  "source_extraction_id": "344dca4aeaeb47ad830a5a8f1f0b743a",
  "version": 1,
  "memory_type": "entities"
}
-->
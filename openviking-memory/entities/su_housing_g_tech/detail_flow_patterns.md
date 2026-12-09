# Detail And Workflow Patterns
This card records Su Housing G detail-editing, workflow, and data-loading patterns from the former technical pattern index.

## Detail Editing
- pending_oper_headers: audit occurs only on save edit and list delete.
- change_double_fetch: change detail must not overwrite the form with registration detail.
- study_panel_download_jump: Study Garden StudyPanel supports conditional download and detail jump; studyNav.js maps types 1-5.
- suzhufang_platformconfig_detail: platformConfig/detail.vue removes getDetail id validation and supports two response.data structures.
- statistic_fields_vo_mapping: detail statistics align with backend VO fields such as totalHouseholds and totalArea.

## Workflow And Data
- regulatory_agreement_print: frontend only adjusts field order through the prototype for regulatory agreement printing.
- work_bank_query_param: queryStartBank uniformly passes sourceModel and regionCode; a workBank.js utility was added.
- account_status_dict: bank account status dictionary was unified to ACCOUNT_STATUS; closure code 6 is displayed correctly.
- personnel_role_fix: toB personnel detail role dropdown removes hardcoded organType and loads roles dynamically by institution type.


<!-- MEMORY_FIELDS
{
  "category": "su_housing_g_tech",
  "name": "detail_flow_patterns",
  "source_extraction_id": "344dca4aeaeb47ad830a5a8f1f0b743a",
  "version": 1,
  "memory_type": "entities"
}
-->
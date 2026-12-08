# Request And Query Patterns
This card records Su Housing G request-handling, query, home-state, and report-data patterns from the former technical pattern index.

## Request Handling
- fee_declare_noReject: request.js supports noReject to return res.data; error file URLs use window.location.origin + filePath; import requests add noMessage:true to avoid duplicate prompts.
- shared_api_filter_param: for a multi-page shared API, page-specific filter params belong only at the call site.

## Query And Home State
- home_variant_ready_bug: homeVariantReady adds roles as a second signal.
- complex_query_management_subject: publicQuery/complex adds management-subject and fee-method columns plus filters.
- suzhufang_monthly_unit: monthly report statistics detail adds a unit column; monthlyReport.js separates unitName.


<!-- MEMORY_FIELDS
{
  "category": "su_housing_g_tech",
  "name": "request_query_patterns",
  "source_extraction_id": "344dca4aeaeb47ad830a5a8f1f0b743a",
  "version": 1,
  "memory_type": "entities"
}
-->
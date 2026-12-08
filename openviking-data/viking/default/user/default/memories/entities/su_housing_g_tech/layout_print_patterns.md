# Layout And Print Patterns
This card records Su Housing G layout, responsiveness, print, and column-alignment patterns from the former technical pattern index.

## Layout And Sizing
- zsprint_panel_sizing: ZsPrint removes min-height so content can flow.
- dialog_col_width: dialog table columns use equal minmax widths.
- fee_declare_step_layout: fee declaration step bar is vertical to avoid overflow.
- minus_score_dropdown_tooltip: dropdown flex plus tooltip prevents truncation.
- suzhufang_indicator_layout: basic information list column widths and multiline wrapping were optimized; zs-table-column className merging was fixed.

## Responsive And Print
- screen_responsive_fix: property management area information page small-screen responsive fix was merged into develop/v2.6.2 and other branches.
- zsprint_relative_path_fix: ZsPrint print path uses resolveServerAssetUrl to join a relative deployment path.
- company_register_truncation_fix: companyRegister.vue layout conflict caused truncation; changed to min-height whole-page scrolling.
- pub_parking_rate_align_fix: pubParkingRate amount column right alignment fix.


<!-- MEMORY_FIELDS
{
  "category": "su_housing_g_tech",
  "name": "layout_print_patterns",
  "source_extraction_id": "344dca4aeaeb47ad830a5a8f1f0b743a",
  "version": 1,
  "memory_type": "entities"
}
-->
# Monthly Report Stats Sticky Table（记录）
On 2026-12-07, monthly-report/stats detail in the Suzhou flood-control C-end H5 was identified as `src/pages/monthly-report/stats.vue`, titled "Property Management Information Monthly Report Statistics Details".

## Layout
- Its table changed from a horizontal `scroll-view` to a `view` with `overflow:auto` and sticky CSS.
- The first Work Content column is sticky at 140px, and Total/region columns are 72px.
- Tree rows use `group`/`sub`/`leaf` types, and styles come from `src/styles/monthly-report.scss`.

## Validation
- Sticky header and first column were verified in a 390x844 mobile viewport after simultaneous vertical and horizontal scrolling with headTop=0, firstLeft=0, cornerLeft=0, and opaque backgrounds.
- The user confirmed "验证通过" and a build finished with exit code 0.

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "monthly_report_sticky",
  "source_extraction_id": "6f7d4624afe74dd9a4572d8e6e54c2f4",
  "version": 1,
  "memory_type": "entities"
}
-->
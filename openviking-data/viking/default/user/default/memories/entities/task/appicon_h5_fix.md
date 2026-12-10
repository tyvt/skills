# AppIcon H5 SVG Rendering Fix（记录）
Fix task in `D:/repository/苏州市区租赁一件事H5` where AppIcon embedded SVGs did not render on H5 and Tailwind text-size classes were not compiled into CSS.

## Diagnosis
- Root cause: `AppIcon` used uni `<text>`, so embedded SVG did not render on H5.
- Tailwind classes such as `text-[20px]` on icon glyphs were not compiled into CSS.
- Fix applied on 2026-12-10: switched to `view`/`span` elements with fixed dimensions.

## Changes
- Created `scripts/fix-appicon-attrs.cjs` to fix icon attributes.
- Updated `src/components/AppIcon.vue` and consumer pages: addPersonInfo.vue, certificate.vue, detailLeaser.vue, index.vue, propertyVerify.vue, repeatRecord.vue, selectIdentity.vue, stepAnnex.vue, stepHouseInfo.vue, stepLeaser.vue, and stepTenantry.vue.
- A grep found `AppIcon` used at `src/pages/leaseContract/index.vue:146` as `<AppIcon :size="20" name="add" aria-hidden="true" />`.

## Verification
- 于 2026-12-10 `npm run build:h5` exited 0; appid-not-configured, uni-app update, and Sass deprecation warnings were non-fatal.
- UI check at `http://127.0.0.1:8772/#/` on 2026-12-10; screenshot saved to `C:/Users/Administrator/AppData/Local/Temp/suzhou-icons-fix-20261210-182203.png`.

<!-- MEMORY_FIELDS
{
  "category": "task",
  "name": "appicon_h5_fix",
  "source_extraction_id": "c30b0f4ad58a49439a81ad1260dea5e5",
  "version": 1,
  "memory_type": "entities"
}
-->
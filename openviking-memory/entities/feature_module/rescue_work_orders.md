# rescue work orders（实体记录）


# rescue_work_orders

技术记忆（rescue_work_orders）。

# Rescue Work Orders
The rescue work-order feature contains three flood-rescue pages and their list/detail APIs and image handling rules.

## Pages
- Rescue work-order pages are `index.vue`, `detail.vue`, and `form.vue` configured in `src/pages.json`.
- All three use standard `navigationBarTitleText` without `navigationStyle:custom` and navigate with `uni.navigateTo`.
- H5 output has no visible navigation bar DOM (`.uni-page-head` absent), normal titles, and about 8px top padding.
- Three rescue work-order pages were verified, committed and pushed on 2026-11-24 with dev HEAD `3516f598`, covering `pages.json` plus `index/form/detail.vue`, four files total.

## APIs
- Rescue list API is `/api/v2.0/safety/flood/rescue/page`; detail API is `/api/v2.0/safety/flood/rescue/{id}`.
- List image field `attachUrl` is split with `split(',')` in `mapRow`; data-URL commas prevent image rendering, so real PNG URLs are required.
- On 2026-11-24 rescue detail involved `raw:true` not unwrapped and inconsistent log/region names.


<!-- MEMORY_FIELDS
{
  "category": "feature_module",
  "name": "rescue_work_orders",
  "source_extraction_id": "41529fb69d9f437bbfed0c0a4bef6502",
  "version": 1,
  "memory_type": "entities"
}
-->
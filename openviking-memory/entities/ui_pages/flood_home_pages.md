# Flood Home And Data Pages（记录）


# Flood Home And Data Pages
The flood-control C-end home, mine, and data pages define the main feed layout, popup requirement, profile cards, and static reference-data styling.

## Home Page
- 于 2026-11-04 `home/index.vue` used `.scroll-tabs` + `BottomNav`; the C-end feed included a carousel, tasks, study corner, and news list.
- 于 2026-11-14 the skeleton mapped banner to API `title/image` with a brand fallback, tasks to home task summaries preserving `source/date/category`, and linked the list to the C-end API.
- 于 2026-11-16 a requirement specified flood-stage popups with `物业管理区域` and `预警事项`, selected values in list headers, and the popup style from the provided HTML.
- At 2026-11-27T07:44:25+08:00, audit hit `home/index.vue` and source contained `scroll-tabs` and `BottomNav`.

## Profile And Data Pages
- `mine/index.vue` has a blue-gradient `.user-card`, white `.menu-card`, skeleton `.mine-body`, and data from `portalData.ts fetchMine`.
- `data/index.vue` uses static DOM from `ref-assets.ts` `REF_SEC0~REF_SEC5` generated automatically and not to be edited manually.
- Labels/metrics were fixed and now bind only unique title text (region, region area, enterprise count), while the detail subgrid and property evaluation remain design drafts because APIs are missing.
- Among five lower items only `我的` maps to `个人中心`.


<!-- MEMORY_FIELDS
{
  "category": "ui_pages",
  "name": "flood_home_pages",
  "source_extraction_id": "41529fb69d9f437bbfed0c0a4bef6502",
  "version": 1,
  "memory_type": "entities"
}
-->
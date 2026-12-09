# Su Housing Flood-Control C-End
The Su Housing Flood-Control C-end mobile query H5 is served by nginx directly from its dist directory.

## Structure And Pages
- Main checkout is on `dev`, not detached, and changes are made directly in the main checkout; dist root is `D:\repository\苏住房防汛C端\dist` and nginx reads it directly.
- Rescue work-order module has list page `index.vue`, detail page `detail.vue`, and form page `form.vue`; pages and navigation settings are in `src/pages.json`.
- All three pages use standard `navigationBarTitleText` configuration without `navigationStyle:custom`, and navigation uses `uni.navigateTo`.
- On 2026-12-07 the home trend charts in `src/pages/home/index.vue` used a `.trend-chart` wrapper, `preserveAspectRatio="none"`, and absolutely positioned HTML axis labels.

## Interfaces And Rendering
- Rescue list API is `/api/v2.0/safety/flood/rescue/page`; detail API is `/api/v2.0/safety/flood/rescue/{id}`.
- List image field `attachUrl` is split with `split(',')` in `mapRow`; data-URL commas prevent image rendering, so real PNG URLs are required.
- H5 compiled output does not render a visible navigation bar DOM (`.uni-page-head` absent), matching other project pages; page titles are normal and top padding is about 8px.

## Validation And Delivery
- Frontend validation gate requires real-device screenshot evidence first, then user confirmation, then commit/push; temporary artifacts are cleaned after push.
- Browser mocks need a simple pattern without `--allow-origin` to match because route URLs include the `/api` prefix.
- The project has no eslint; syntax validation uses baseline and post-change builds with exit 0 as the criterion.
- On 2026-11-24 the three rescue work-order pages passed verification and were committed and pushed; dev HEAD was `3516f598`, covering `pages.json` plus `index/form/detail.vue`, four files total.

<!-- MEMORY_FIELDS
{
  "category": "技术项目",
  "name": "苏住房防汛C端",
  "source_extraction_id": "64924b1d6520442eb69562805882b2b7",
  "version": 2,
  "memory_type": "entities"
}
-->
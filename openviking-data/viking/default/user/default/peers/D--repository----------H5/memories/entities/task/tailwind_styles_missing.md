# Tailwind Styles Missing In H5 Build（记录）
Investigation of why Tailwind utility classes were not applied in the built Suzhou lease H5 output at `D:/repository/苏州市区租赁一件事H5`; resolved on 2026-12-10.

## Description
- 于 2026-12-10, agent-browser screenshots of the running H5 site showed styles were not applied (page appeared unstyled).
- `src/pages/leaseContract/index.vue` uses Tailwind utility classes and custom tokens including `bg-light-surface`, `min-h-[884px]`, `max-w-[390px]`, `mx-auto`, `px-page-margin`, `py-card-gap`, and `gap-card-gap`.
- The built `dist/build/h5/index.html` (page title `苏州市区租赁一件事`) originally referenced `/assets/uni.0855830f.css`, `/assets/index-DnK_gEtW.js`, and `/assets/index-XjMCgPED.css`.

## Investigation
- 于 2026-12-10, a narrow read of `dist/build/h5/assets/index-XjMCgPED.css` (one minified line) showed almost exclusively uni-app base CSS (uni-page, uni-mask, base64 icon data) and no visible Tailwind utility classes.
- Inspection of `node_modules/@dcloudio/vite-plugin-uni/dist/vue/options.js` showed the plugin manages `styleOptions.postcssPlugins`, pushes uni scoped/external plugins, and appends configured `postcssPlugins` from `uniPluginOptions`.
- Verification used the locally running H5 site at `http://127.0.0.1:8771/#/`, with screenshot `suzhou-h5-no-cdn-20261210-180653.png`.

## Resolution
- 于 2026-12-10, `D:/repository/苏州市区租赁一件事H5/vite.config.js` was updated to explicitly wire PostCSS/Tailwind into the H5 build.
- `npm run build:h5` then succeeded (exit 0, `Build complete.`) with only warnings for missing appid, a uni-app update notice, and Dart Sass legacy JS API deprecation.
- A `Select-String` check of `dist/build/h5/assets/*.css` found `MATCHED: bg-light-primary`; the rebuilt CSS was `index-Dm5TN5NB.css` (31060 bytes) containing `bg-light-primary`, `bg-light-surface`, `rounded-md`, and `flex` once each.
- `dist/build/h5/index.html` Line 16 references `/assets/index-Dm5TN5NB.css`.
- An initial screenshot on port 8771 still looked unstyled, suspected as static cache; after serving the rebuilt output on port 8772 (`http://127.0.0.1:8772/#/`), screenshot `suzhou-h5-8772-20261210-181329.png` showed styles applied normally and the 助手 asked the user to confirm acceptance.


<!-- MEMORY_FIELDS
{
  "category": "task",
  "name": "tailwind_styles_missing",
  "source_extraction_id": "a0b42d316da0437c9dc487e0125f0c51",
  "peer_id": "D--repository----------H5",
  "version": 2,
  "memory_type": "entities"
}
-->
# vite-build.mjs（实体记录）


# vite-build.mjs
vite-build.mjs is the custom Vite build script used by zhi2-web-admin.

## Build Command
- The package build script is `"build": "node scripts/vite-build.mjs build --logLevel error"`; custom `zhi2-web-admin/scripts/vite-build.mjs` prefers project-local vite paths, can auto-install dependencies when vite is missing, and uses low-memory mode when `totalMemGB < 8` or `LOW_MEMORY_BUILD === "true"`.
- The Vite config applies the build plugin, sets `outDir: rootDir + "/dist"` and `emptyOutDir: true`, uses esbuild minification when enabled, and records build-time/platform build info.

## Output Checks
- 于 2026-12-10 at 13:58:29, a real compile for the `门户` workspace wrote fresh `dist/index.html` and `dist/assets/` in `D:/repository/门户/dist`, with `version.json` at 13:58:12; an initial check found no submodule `dist/`, and exit=0 was confirmed.


<!-- MEMORY_FIELDS
{
  "category": "code_module",
  "name": "vite_build_script",
  "source_extraction_id": "5b1fd434ea524a6cabad57222bc7ac96",
  "version": 1,
  "memory_type": "entities"
}
-->
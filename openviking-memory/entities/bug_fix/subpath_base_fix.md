# uni-app H5 Subpath Base Fix
The Shimin H5 app (Su Zhufang, `shimin-h5`) failed under the `https://szf.szzfcjj.cn/shimin/` subpath deployment because the built `index.html` shell assets used domain-root absolute paths; adding `h5.router.base: "./"` in `src/manifest.json` fixed it.

## Root Cause
- Page loads at `/shimin/` but shell assets request `https://szf.szzfcjj.cn/assets/uni.*.css` (missing the `/shimin/` prefix), causing 404
- Built `index.html` emits `<link href="/assets/...">`, `<script src="/js/...">`, `<link href="/css/...">` as root absolute paths, which 404 under the subpath and leave the page hanging on the loading spinner
- The previous JS-level `resolveAssetUrl` relative-path rewrite never executes because the page dies before JS runs
- Deployed build-commit `dbee504` (current, not stale) disproves `UNI_H5_BASE='./'` being injected in the build pipeline
- The uni plugin resolves base from `manifest.json -> h5.router.base` (`config/index.js`); `src/manifest.json:8` had no `router.base`, so it defaulted to empty and produced absolute paths

## Fix
- Added `router.base: "./"` to the `h5` node in `src/manifest.json:8`
- Did not change `vite.config.ts` (handoff declared `base:''` out of scope), dev proxy, or MP branch
- Verified that `base='./'` makes the built HTML emit `./assets`, `./js`, `./css`, which resolve correctly under `/shimin/`

## Verification and Commit
- Rebuild passed; real-machine capture on a temporary static server at `http://127.0.0.1:8199/shimin/` (local nginx only serves root) showed the login page rendering, all static resources returning 200, and no loading hang
- `/shimin/api/v2.0/*` 404s were due to the temp server having no API proxy (environment limit); favicon 404 was pre-existing
- Commit `dbee504..d4408d3` pushed to `main-suzhufang`, containing only `src/manifest.json`
- Pending: online build-commit is still `dbee504`; CI/deploy must pull `d4408d3` and redeploy before online `/shimin/` takes effect

<!-- MEMORY_FIELDS
{
  "category": "bug_fix",
  "name": "subpath_base_fix",
  "source_extraction_id": "2c34655a46e741af83e31fcdc4ab1241",
  "version": 1,
  "memory_type": "entities"
}
-->
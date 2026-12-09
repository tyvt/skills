# Taicang G Repository
The Taicang G repository is a Vite-based Vue admin workspace used for the taicang-fund frontend.

## Project Facts
- Repository path is `D:\repository\太仓G`.
- Root package name is `taicang`, version `1.0.0`, with workspace `zhi1-web-admin`.
- Workspace package name is `zs-admin` and its description is real estate lifecycle.
- README records original address `http://192.168.1.14:802/frontend/pc/taicang-fund`.
- README records original branch `release/taicang/v1.26.0`.

## Build Setup
- Root `build` script runs `npm run --workspace=zhi1-web-admin build`; workspace build runs `vite build --logLevel error`.
- `zhi1-web-admin/vite.config.js` sets build `outDir` to `../dist`.
- Vite config injects build info into `index.html` and uses static assets under `public/`.
- `zhi1-web-admin/public/` contains `favicon.ico`, `ie.html`, and `robots.txt`, which also appear at the root of `dist/`.

## Repository Layout
- Top-level entries include `README.md`, `dist`, `env`, `install.bat`, `package.json`, `package-lock.json`, `bun.lock`, `scripts`, and `zhi1-web-admin`.
- `zhi1-web-admin` contains `public`, `src`, `tests`, `index.html`, `package.json`, and `vite.config.js`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "project_setup",
  "name": "taicang_g",
  "source_extraction_id": "585c32bbd1584c598250e99a739e3d36",
  "version": 1,
  "memory_type": "entities"
}
-->
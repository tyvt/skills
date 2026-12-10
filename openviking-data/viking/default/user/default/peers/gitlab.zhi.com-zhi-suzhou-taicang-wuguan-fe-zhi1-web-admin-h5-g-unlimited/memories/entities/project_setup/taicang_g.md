
# 太仓 G 仓库
太仓 G 仓库是基于 Vite 的 Vue 管理工作区，用于 taicang-fund 前端。

## 项目事实
- 仓库路径为 `D:\repository\太仓G`。
- 根包名为 `taicang`，版本 `1.0.0`，workspace 为 `zhi1-web-admin`。
- workspace 包名为 `zs-admin`，其描述为房地产生命周期。
- README 记录原地址 `http://192.168.1.14:802/frontend/pc/taicang-fund`。
- README 记录原分支 `release/taicang/v1.26.0`。

## 构建配置
- 根 `build` 脚本运行 `npm run --workspace=zhi1-web-admin build`；workspace 构建运行 `vite build --logLevel error`。
- `zhi1-web-admin/vite.config.js` 将构建 `outDir` 设为 `../dist`。
- Vite 配置把构建信息注入 `index.html`，并使用 `public/` 下的静态资源。
- `zhi1-web-admin/public/` 含 `favicon.ico`、`ie.html` 和 `robots.txt`，它们也出现在 `dist/` 根目录。

## 仓库布局
- 顶层条目包括 `README.md`、`dist`、`env`、`install.bat`、`package.json`、`package-lock.json`、`bun.lock`、`scripts` 和 `zhi1-web-admin`。
- `zhi1-web-admin` 含 `public`、`src`、`tests`、`index.html`、`package.json` 和 `vite.config.js`。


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
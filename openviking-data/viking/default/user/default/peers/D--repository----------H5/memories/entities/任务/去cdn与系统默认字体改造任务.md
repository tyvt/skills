# 去 CDN 与系统默认字体改造任务
`D:/repository/苏州市区租赁一件事H5` 中移除 CDN、改用本地 Tailwind 构建链与浏览器系统默认字体的改造任务，计划文件为 `D:/plan/苏州市区租赁一件事H5/session-1857ef31-9244-4e97-847d-b72dac54a40c.md`。

## 需求与现状
- 用户要求：不用 CDN、依赖本地化；字体用浏览器默认，不引入字体包。
- `index.html:7` 用 `https://cdn.tailwindcss.com?plugins=forms,container-queries`；`index.html:148-149` 有 Google Fonts（Mulish/Instrument Sans/Source Code Pro）与 Material Symbols 外链；`index.html:113-118` 的 fontFamily 指向上述 Web 字体。
- `package.json` 无 `tailwindcss`/`postcss`/`autoprefixer` 本地依赖；`src/pages/leaseContract/*.vue` 约 76 处 `material-symbols-outlined`（18 种图标名）；`App.vue:18` 注释称 Tailwind 由 index.html 全局 config 提供。
- 2026-12-10 读取 index.html：内联 `tailwind-config` 为 `darkMode: 'class'`，`theme.extend.colors` 含 success/warning 与 light-/dark- 自定义色板。

## 计划与审核
- 方案：package.json 加 devDeps `tailwindcss@3.4.x`、`postcss`、`autoprefixer`、`@tailwindcss/forms`、`@tailwindcss/container-queries`；`tailwind.config.js` 迁出内联 config、改系统字体栈并加 content 扫描；`postcss.config.js` + `src/styles/tailwind.css` 标准构建链；`src/main.js:4` 引入 `./styles/tailwind.css`；删 index.html CDN/外链/内联 config；`AppIcon.vue` + 12 页面用 SVG 替代 Material 字体。
- 审核 4 版：v1 58 分 REJECT（入口未引入 tailwind.css，P0）；v2 70 分 REJECT（plugins 未进 devDeps，P0）；v3 72 分 REJECT（config 缺 content 扫描范围，P0）；v4 86 分 PASS（0 P0）。审核模型 workbuddy/hy4flash-free。
- 终审 v4 通过：`approved_sha256=a848cc700bc5499ecddb8757ce33144f0b44708c255e2b9d53d23b2770dce6e4`，approved_version=4；余 P1 为 devDeps/lockfile 安装、配置逐项核对、18 图标映射与 a11y。
- 验证计划：`npm run build:h5` exit 0；构建后 grep `dist/build/h5` 无 cdn.tailwind/fonts.googleapis/material 外链；断网打开关键页并截图覆盖 12 页图标。

## 实施进度（2026-12-10）
- 用户选「确认实施（Recommended）」，计划状态更新为 approved/human_confirmed；开始落地并读取完整 index.html Tailwind 内联配置；todo 由「4 pending, 1 in progress」变为「3 pending, 1 in progress, 1 completed」。
- 现场工具约束：pwsh 启动失败、Python 无 `src.jsonbridge`、`D:\repository\dsh\langgraph-orchestrator` 不存在；agent-guard 禁止扫描 `D:\repository` 根（须具体子目录+扩展名）；edit-preflight 要求先 `grep -n` 取盘上真实文本再作 old_string。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "任务",
  "name": "去CDN与系统默认字体改造任务",
  "source_extraction_id": "d3578652fb9e4c26a0275d168ca742c5",
  "version": 1,
  "memory_type": "entities"
}
-->
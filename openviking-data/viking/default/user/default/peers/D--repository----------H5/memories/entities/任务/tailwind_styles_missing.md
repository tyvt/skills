# Tailwind 样式缺失问题
2026-12-10 排查并解决苏州租赁 H5 构建产物中 Tailwind 工具类未生效的问题，代码目录为 `D:/repository/苏州市区租赁一件事H5`。

## 描述
- 2026-12-10 agent-browser 截图显示运行中的 H5 页面样式未生效，页面看起来未套用样式。
- `src/pages/leaseContract/index.vue` 使用 Tailwind 工具类和自定义 token，包括 `bg-light-surface`、`min-h-[884px]`、`max-w-[390px]`、`mx-auto`、`px-page-margin`、`py-card-gap`、`gap-card-gap`。
- 构建后的 `dist/build/h5/index.html`（标题 `苏州市区租赁一件事`）原引用 `/assets/uni.0855830f.css`、`/assets/index-DnK_gEtW.js`、`/assets/index-XjMCgPED.css`。

## 排查
- 2026-12-10 窄读单行压缩文件 `dist/build/h5/assets/index-XjMCgPED.css`，发现几乎只有 uni-app 基础 CSS（uni-page、uni-mask、base64 图标数据），未见 Tailwind 工具类。
- 检查 `node_modules/@dcloudio/vite-plugin-uni/dist/vue/options.js` 显示插件管理 `styleOptions.postcssPlugins`，加入 uni scoped/external 插件，并追加 `uniPluginOptions` 配置的 `postcssPlugins`。
- 验证使用本地 H5 站点 `http://127.0.0.1:8771/#/`，截图为 `suzhou-h5-no-cdn-20261210-180653.png`。

## 解决
- 2026-12-10 更新 `D:/repository/苏州市区租赁一件事H5/vite.config.js`，显式把 PostCSS/Tailwind 接入 H5 构建。
- 随后 `npm run build:h5` 成功（exit 0、`Build complete.`），仅有 appid 缺失、uni-app 更新提示和 Dart Sass legacy JS API 弃用警告。
- `Select-String` 检查 `dist/build/h5/assets/*.css` 得到 `MATCHED: bg-light-primary`；重建 CSS 为 `index-Dm5TN5NB.css`（31060 bytes），各包含一次 `bg-light-primary`、`bg-light-surface`、`rounded-md`、`flex`。
- `dist/build/h5/index.html` 第 16 行引用 `/assets/index-Dm5TN5NB.css`。
- 8771 端口初始截图仍像未套用样式，怀疑静态缓存；在 8772 端口提供重建产物（`http://127.0.0.1:8772/#/`）后，截图 `suzhou-h5-8772-20261210-181329.png` 显示样式正常，助手请用户确认验收。


<!-- MEMORY_FIELDS
{
  "category": "任务",
  "name": "tailwind_styles_missing",
  "source_extraction_id": "3a3b3e166a8e4ee59718ee5aca4a42be",
  "peer_id": "D--repository----------H5",
  "version": 3,
  "memory_type": "entities"
}
-->
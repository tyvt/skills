# MarketHeader.vue（实体记录）


# MarketHeader.vue
MarketHeader.vue 是 zhi2-web-admin 房产市场监测 UI 中的 Vue 头部组件。

## 位置
- 文件路径为 `zhi2-web-admin\src\views\property\marketMonitor\components\MarketHeader.vue`。
- 该组件从 `@/utils/resolveServerAssetUrl.js` 导入 `resolvePublicAssetUrl`。
- `platformConfig` 读取自 `state.app.platformConfig`。

## 头部背景
- 大屏顶栏背景硬编码为与苏州房产监测 V3（禅道 3004）相同的天际线图片。
- 头部不再读取 `platformConfig.menuBackgroundColor`。
- 蓝色半透明遮罩和封面/左下图保证白色文字可读，并有纯色回退以避免图片加载失败时显示破图。

## Logo
- 左上角 logo 读取 `platformConfig.sysLogo`，并用 `resolvePublicAssetUrl(sysLogo)` 渲染。
- 如果 `platformConfig` 或 `platformConfig.sysLogo` 缺失，或配置的 URL 出现 404/跨域问题，组件会回退到原始静态图标以避免破图。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "ui_component",
  "name": "market_header",
  "source_extraction_id": "ae0dcfaf0aa949fda6d39b0b2aa2f0dc",
  "version": 1,
  "memory_type": "entities"
}
-->
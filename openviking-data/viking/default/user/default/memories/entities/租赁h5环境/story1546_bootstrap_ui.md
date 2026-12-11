# Story1546 启动与验证
Story1546 租赁 H5 的构建入口、全局布局和 2026-12-09 UI 验证结论记录了页面启动与请求失败表现。

## 构建入口
- `vite.config.js` 通过 `plugins: [uni()]` 注册 `@dcloudio/vite-plugin-uni`；`src/main.js` 创建 Vue SSR 应用、安装 Pinia 并返回。
- `src/App.vue` 启动时打印“苏州市区租赁一件事 H5 启动”，用透明 `.app-root` 插槽让各页自行控制 `max-w-[390px] mx-auto` 布局与背景。

## UI 验证
- 2026-12-09 UI 验证用 `http://127.0.0.1:8202/?cb=1653#/pages/leaseContract/index`、390x844 agent-browser；未注入 `VITE_BASE_API` 时首页出现请求失败 toast。
- 可见 Vue 字面量加请求失败 toast 被判为数据绑定缺口而非布局缺陷；登录/405 结论当时未记录，story1546 独立截图于当日稍后生成。


<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "story1546_bootstrap_ui",
  "source_extraction_id": "2c5be9a9ede2402d9325c57d43f2fa3a",
  "version": 1,
  "memory_type": "entities"
}
-->
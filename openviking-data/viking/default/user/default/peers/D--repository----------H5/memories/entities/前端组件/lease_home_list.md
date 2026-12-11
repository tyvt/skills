# 备案首页列表渲染
记录苏州租赁 H5 备案首页在 2026-12-11 的列表可见性、z-paging 布局与接口渲染改造。

## 问题与排查
- 2026-12-11，租赁备案首页列表不显示但接口正常返回数据；排查认为 dist 未打包 z-paging、页面只剩空壳标签，easycom 未生效。
- `pages.json` 通过 `easycom.custom` 将 `^z-paging$` 映射到 `z-paging/components/z-paging/z-paging.vue`；2026-12-11 再次读取 `package.json`，确认依赖包含 `z-paging ^2.8.8`。
- 处理方向是在 `src/pages/leaseContract/index.vue` 显式导入 z-paging 组件替代 easycom，先跑 build 基线再重建验证。

## 布局约束
- z-paging 默认 `fixed:true` 会使列表在独立滚动容器滚动、遮挡导航栏并使筛选栏 sticky 吸顶失效；修复为 `:fixed="false"`、页面 flex 纵向布局加 `height:100vh`、列表区 `flex:1; min-height:0`，参考 `stockHouse/index.vue`。
- 2026-12-11，用户反馈备案首页超出一屏、希望限制在单屏内；当前根容器为 `lease-home h-screen max-w-[390px] mx-auto flex flex-col overflow-hidden`，顶部横幅、统计卡和标题为 `shrink-0`，列表区 `lease-home__list flex-1 min-h-0` 内嵌 z-paging（`:fixed=false`、`:use-page-scroll=false`、`height=100%`、`default-page-size=10`），底部按钮 `shrink-0`。

## 接口渲染
- 2026-12-11，同日该文件已显式导入 `ZPaging` 和 `mine`；列表由 `fetchMineList({pageNo,pageSize})` 调用 `mine()` 更新 `dataList`/`counts`，模板改为 `v-for="item in dataList"` 渲染备案卡片（`item.houseAddress`、`applicantLabel(item.applicantType)`、`formatApplyMeta(item)`），不再是写死静态卡片。
- 2026-12-11，用户要求首页改为对接接口数据渲染，assistant 计划先查 z-paging 依赖与后端分页，再实现接口绑定和列表区内滚动。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "前端组件",
  "name": "lease_home_list",
  "source_extraction_id": "a78da96f16394614ac947aea1eee40fe",
  "version": 1,
  "memory_type": "entities"
}
-->
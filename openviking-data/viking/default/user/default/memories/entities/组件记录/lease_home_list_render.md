# 备案首页列表渲染
记录苏州市区租赁一件事H5 备案首页列表不显示、z-paging 依赖打包与单屏布局修复。

## 问题与排查
- 2026-12-11，租赁备案首页列表不显示但接口正常返回数据；排查认为 dist 未打包 z-paging、页面只剩空壳标签，easycom 未生效。
- pages.json 通过 easycom.custom 将 ^z-paging$ 映射到 z-paging/components/z-paging/z-paging.vue。
- 2026-12-11 再次读取 package.json，确认依赖包含 z-paging ^2.8.8。
- 处理方向：在 src/pages/leaseContract/index.vue 显式导入 z-paging 组件替代 easycom，先跑 build 基线再重建验证。

## 布局修复
- z-paging 默认 fixed:true 全屏固定会使列表在独立滚动容器滚动、遮挡导航栏并使筛选栏 sticky 吸顶失效。
- 修复为设 :fixed="false"、页面 flex 纵向布局加 height:100vh、列表区 flex:1; min-height:0 仅在剩余空间滚动，参考 stockHouse/index.vue。
- 2026-12-11，用户反馈备案首页超出一屏、希望限制在单屏内（见「备案首页超出屏幕反馈」事件）。
- 当前 src/pages/leaseContract/index.vue 根容器为 lease-home h-screen max-w-[390px] mx-auto flex flex-col overflow-hidden（CSS height:100vh; overflow:hidden）。
- 顶部横幅、统计卡和「我的备案申请」标题为 shrink-0；列表区 lease-home__list flex-1 min-h-0 内嵌 z-paging（:fixed=false、:use-page-scroll=false、height=100%、default-page-size=10）；底部「发起备案申请」按钮为 shrink-0。

## 组件导入
- 同日该文件已显式 import ZPaging from 'z-paging/components/z-paging/z-paging.vue'。


<!-- MEMORY_FIELDS
{
  "category": "组件记录",
  "name": "lease_home_list_render",
  "source_extraction_ids": [
    "58d7b4ad82df471f9aeb1179e10b9c77",
    "a78da96f16394614ac947aea1eee40fe"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->
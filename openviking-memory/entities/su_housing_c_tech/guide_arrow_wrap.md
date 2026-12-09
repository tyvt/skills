# 流程指南列表箭头换行问题
苏住房C 小程序 `pages_my/onlineService/index.vue` 的「流程指南」列表箭头在小程序端换行到标题下方，已定位根因但尚未应用修复。

## 问题定位
- 页面文件：`zhi2-mobile-shimin/src/pages_my/onlineService/index.vue`
- `type == 2` 对应「流程指南」tab，使用 `<base-card class="base-item">` 包裹标题与 `uni-icons type="forward"` 箭头
- `.base-item` 定义 `display:flex; align-items:center; justify-content:space-between`，但 class 写在 `base-card` 子组件节点上
- `baseCard.vue`（`src/components/commonNew/baseCard.vue`）的 `.base-card` 自身无 flex 样式

## 根因与修复方向
- 根因：小程序端 scoped CSS 未穿透到子组件节点，flex 未作用到组件自身 DOM，箭头被当作块级元素堆在标题下方
- 与已记录的 `notice_arrow_fix`（公示列表页箭头修复）同源
- 修复方向：参照 notice_arrow_fix，将 class 从 `base-card` 移到内层包裹 div，使 flex 作用于组件自身 DOM

## 状态与归属
- 2026-12-09 用户报告并完成根因定位；修复尚未应用、未构建验证
- 所属项目：苏住房C（zhi2-mobile-shimin）

<!-- MEMORY_FIELDS
{
  "category": "su_housing_c_tech",
  "name": "guide_arrow_wrap",
  "source_extraction_id": "83fa2792bead430c998ad4af5b636576",
  "version": 1,
  "memory_type": "entities"
}
-->
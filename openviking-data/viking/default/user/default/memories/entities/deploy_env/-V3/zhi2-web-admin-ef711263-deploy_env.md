---
decision_id: -V3/zhi2-web-admin-ef711263-deploy_env
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: ef7112638d184fd8e0b83c99dbe712e88c2d0837
created: 2026-10-25
dedup_key: deploy_env:c0e146003b4b7f19
memory_type: deploy_env
---

# chore: 删除 benefit / property 两个未挂菜单的死代码域



判定依据：路由信息.json（后端菜单下发的路由表）中 benefit 与 property
各出现 0 次，而 supervision / commercialHousingSales / projectManagement
分别有 80 / 26 / 30 次。这两个域是物业项目遗留，本版本从未启用。

删除内容：
- src/views/benefit  326 -> 6 个文件
- src/views/property 430 -> 7 个文件
- src/api/benefit     42 -> 4 个文件
- src/api/property    10 -> 2 个文件
合计 762 个文件、175669 行。

保留项（有域外存活引用，或白名单）：
- views/benefit/pubFinanceAccountSet/components/ticketSet.vue
  ← src/layout/index.vue 引用
- views/benefit/mobilePreview/components/mobileContainer.vue
  ← views/evaluation/surveyRelease/release/detail.vue 引用
- views/property/dashboard/index.vue
  ← router/index.js 静态路由 /dashboard
- views/property/largeScreen/utils.js
  ← publicQuery 下 4 个统计页引用
- views/property/mapProperty/index.vue
  ← views/publicQuery/mapProperty/index.vue 引用

方法：迭代式引用闭包计算候选集，再用 vite build 逐轮暴露
Could not resolve / vite:load-fallback 缺失模块并从 git 恢复，
共修正 16 个漏判文件（相对路径 ./components/xxx 与同名组件
AgreementDetailsTable 是两类主要漏判来源）。

验证：
- npx vite build --mode production 通过（5427 modules, 2m4s）
- playwright project-modules-crud：61 通过 / 7 跳过 / 2 失败
  （失败为本地缺 E:\temp\record_price_template.docx，与本次删除无关，
   与清理前结果完全一致）
- company-modules-crud + stock-routes + price-filing-routes：
  33 通过 / 14 跳过 /

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
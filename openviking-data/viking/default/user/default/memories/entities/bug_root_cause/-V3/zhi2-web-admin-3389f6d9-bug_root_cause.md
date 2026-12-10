---
decision_id: -V3/zhi2-web-admin-3389f6d9-bug_root_cause
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 3389f6d919d6f998edfec68ba8af7fc80e1664cc
created: 2026-10-23
dedup_key: bug_root_cause:202f9286b849d8b2
memory_type: bug_root_cause
source_issue: 35679
changed_files: src/views/building/buildingChange/detail.vue,src/views/building/houseChange/detail.vue,src/views/building/landPlotChange/detail.vue,src/views/building/projectChange/detail.vue,src/views/building/unitChange/detail.vue,.../evaluation/creditChangeDeclaration/detail.vue,.../agencyBranch/components/AgencyBranchDetail.vue,.../AgencyPersonnelBasicInfoFormFields.vue,.../components/AgencyPersonnelDetail.vue,.../components/LeasePersonnelDetail.vue,.../supervision/unblock/planChange/detail.vue,.../toB/personnelRecord/components/detail.vue
---

# fix(change-detail): 补齐变更详情页缺失的字段变更角标



排查全部变更类详情页的红色角标（原值提示）覆盖情况，修复回归缺失与
从未绑定的页面。角标统一由 v-tooltip 指令渲染，数据源为后端返回的
变更前快照（originInfo / changeObject / changeObjectAfter / originalObj）。

回归修复（历史修过又被弄丢）：
- building/projectChange：补回「计划施工起止日期」角标。
  532d5c4e61（bug35679）加的修复被 2193d1c4a3（task 933 整表注释隐藏）
  连带删除，后续恢复提交 e76506e24e 使用了更早的快照导致回退。
- institution/agencyBranch、leasePersonnel、agencyPersonnel 与
  toB/personnelRecord：已接入 changeObjectMixins、快照已写入 beforeForm，
  但模板从未绑定，角标永不显示。agencyPersonnel 的表单字段抽在
  AgencyPersonnelBasicInfoFormFields 子组件中，为该子组件补充
  beforeForm / changeActive props 与 changeBadge 方法后逐字段绑定。
  同时在这 4 个页面 data() 中声明 beforeForm：mixin 只写入不声明，
  Vue 2 下为非响应式，会导致角标不刷新。

快照存在但字段覆盖不全：
- building/buildingChange、houseChange、unitChange：补「项目名称」。
- building/landPlotChange：补「行政区划」，兼容 region / regionCode
  脏绑定（展示取 regionCode，v-model 绑 region）。
- evaluation/creditChangeDeclaration：补物业服务企业、申报指标分类、
  申报内容、上传附件，以及申报选项（radio / checkbox 组，新增
  itemListChanged computed 做数组归一化比对，避免顺序差异误报）。
- supervision/unblock/planChange：根因修复。oldForm 从未被赋值，
  导致全局 isShowModify 恒为 false，连仅有的「备注」角标也不显示。
  补 detailCallback 写入 oldForm 后，再绑定项目名称、监管项目、
  开发企业。

验证：npm run build 通过；ESLint 逐文件对比修改前后错误数一致，
无新增；check:label-width / check:vue-options 未报这些文件。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
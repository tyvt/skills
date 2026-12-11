# StepTenantry 当事人区动态渲染改造
于 2026-12-11 在 D:/repository/苏州市区租赁一件事H5 的 src/pages/leaseContract/stepTenantry.vue 完成当事人区静态稿改动态渲染与保存修复。

## 页面改造
- tab 数量由写死 (1) 改动态绑定；aria-selected 与高亮 class 由写死改为按 tab 绑定，一次性替换 tablist。
- 新增出租方/承租方按钮随当前页签切换显隐（:class），并绑定 addParty 携带正确 kind：出租方 lessor、承租方 lessee（原承租方静态 URL 缺 kind）。
- 暂存弹窗确认按钮由纯跳转 go('../home/RentalHome.html') 改绑 confirmSave。
- 路由映射：tenant-add-personal → /pages/leaseContract/addPersonInfo?kind=lessee；tenant-add-company → /pages/leaseContract/addPersonInfo?kind=lessor。
- 多次文件更新均报告 updated successfully；assistant 宣布 stepTenantry 完成（真实 list 回填 + 动态渲染 + tab 修复 + 新增按钮 kind + confirmSave）。

## 关联
- 同批 stepLeaser 改造见 stepLeaser_save_backfill；项目总览见 story1546_lease_h5。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "任务",
  "name": "stepTenantry_parties_dynamic",
  "source_extraction_id": "12c7aaa15a464d91b2bd8424a206856e",
  "version": 1,
  "memory_type": "entities"
}
-->
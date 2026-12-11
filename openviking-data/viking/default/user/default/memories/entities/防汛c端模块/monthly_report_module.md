# 物业管理信息月报模块（防汛C端）
该模块是苏住房防汛C端仓库中独立实现的物业管理信息月报表页面，月报代码不由 submodule 组织。

## 模块文件
- 月报模块位于 `src/pages/monthly-report/`，包含 `detail.vue`（填报详情）、`form.vue`（填报页）、`index.vue`（首页）、`stats.vue`（统计页）。
- 月报样式位于 `src/styles/monthly-report.scss`。
- 仓库根目录未发现 `.gitmodules`，月报代码不是通过 submodule 组织。

## 页面逻辑
- 统计页展开/收起与折叠逻辑位于 `src/pages/monthly-report/stats.vue`，涉及 `collapsed`、`toggle` 和 group 行 `@click`。

## 辨析
- 苏住房G 的 `zhi2-web-admin/src/views/publicQuery/monthlyReport` 是另一套实现；本仓库使用 `src/pages/monthly-report` 前端页面。


<!-- MEMORY_FIELDS
{
  "category": "防汛C端模块",
  "name": "monthly_report_module",
  "source_extraction_ids": [
    "0ca9a4d168314bbeb2b36a5adf24535e",
    "8637f0cc279543868bc27e0c588db516"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->
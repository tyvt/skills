# 苏住房防汛C端月报填报模块（flood_monthly_report）
苏住房防汛C端 `src/pages/monthly-report/` 下的物业管理信息月报填报功能，含 detail.vue、index.vue、form.vue 三个页面。

## 页面与表单
- `form.vue`：表单标题「物业管理信息月报填报」，展示 detail.regionName、monthText()、填报进度 progress 及 current.groups（含 headings 与卡片）。
- `form.vue` 提交：成功时 `uni.showToast({ title: '提交成功', icon: 'success' })` 并 800ms 后 `uni.navigateBack()`；失败 toast 用 e?.message 或「提交失败」，`submitting` 控制提交中状态。
- `form.vue` 加载：`onLoad(opts)` 读 `opts.id`，有 id 调 `load()`；`load(silent)` 用 `getMonthlyReportDetail(id.value)` 取详情后 `initValues()`，失败 toast「加载失败」。
- `detail.vue`：导入 `getMonthlyReportDetail`（@/api/monthlyReport）、`formatItemNameWithUnit`/`isMonthlyReportEditable`/`loadBizStateOptions`/`bizStateBadgeClass`（@/utils/monthlyReport）与 `getDictLabel`（@/utils/index）。

## 状态逻辑
- `detail.vue` 的 `bizStateLabel`：由 detail.bizState 经 getDictLabel 取标签，空值时用 `getDictLabel('0', bizStateOptions)` 默认「待提交」。
- `canEdit`：由 `isMonthlyReportEditable(detail.bizState)` 计算，决定详情页是否可编辑。

## 近期工作
- 2026-12-11 多次更新 monthly-report 下 detail.vue、index.vue、form.vue，并继续推进 `bun run build:h5` 构建与 agent-browser 验证。

<!-- MEMORY_FIELDS
{
  "category": "task",
  "name": "flood_monthly_report",
  "source_extraction_id": "c8664295855444bdb9de7b235773f5f2",
  "version": 1,
  "memory_type": "entities"
}
-->
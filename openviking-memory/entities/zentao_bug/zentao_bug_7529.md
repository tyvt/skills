# 禅道 Bug 7529
【苏住房】管理端APP 物业管理信息月报详情状态不正确；2026-12-11 已修复生效、用户验证通过，正在提交推送并回写禅道。

## 基本信息
- 标题「【苏住房】管理端APP：物业管理信息月报详情中已备案的状态不正确」；status=active，severity=4，type=codeerror。
- openedBy=lichandan，assignedTo=tiany，product=50，project=141，execution=142，openedBuild=7，resolution 与 resolvedBuild 为空。
- 附件为 4 张 image.png 截图（如 202612/11112147098474d5.png）。

## 复现步骤
- 住房服务-物业管理信息月报表-物业管理信息月报-11月，行政区域所属张家港，详情显示「已提交」且有编辑入口，应为「已备案」、不可编辑。
- 同一月报另一处显示「已提交」且有编辑入口，应为「审核中」、不可编辑。

## 处理动态
- 2026-12-11 11:24:55 lichandan opened 并 assigned，11:25:03 再次 assigned，11:30:39 edited。
- 处理中注意到工作区疑似防汛 C 端，与工单的管理端 APP 不符，需先确认仓库归属。
- 修复方案：详情状态由「已提交」改为按 `biz_state` 显示「未提交」，与张港 `bizState=0` 一致；非零态门控已与 G 端对齐；测试环境暂无 `bizState≠0` 的月报行。
- 2026-12-11 构建已生效，构建后截图（bug7529-detail-after-build-20251211-123500.png）显示「张家港市／2026年12月／未提交」。
- 2026-12-11 用户选择「验证通过，提交并推送+回写禅道」，助手开始提交推送并回写禅道 #7529。
- 2026-12-11 修复随提交 `f602be5`（fix(月报): 禅道7531 详情二级标题与空历史累计显示）推送（Everything up-to-date），7 文件变更 169 insertions/23 deletions。
- 2026-12-11 回写禅道开启新禅道 DBX 事务 session（session_id mcp-session-ba1b6868-1185-4d2f-8937-b59cc5e3a640，transactions enabled）；回写前查询确认 7529 仍 active、openedBy=lichandan/assignedTo=tiany/product=50/project=141/execution=142 与原值一致。

## 代码改动
- 修改文件：src/pages/monthly-report/detail.vue、form.vue、index.vue、stats.vue，src/utils/monthlyReport.ts，tests/e2e/monthly-report-3098.spec.ts。
- 未跟踪文件：.task-state/、_review.json、playwright.monthly.config.ts。
- stats.vue 引入 formatReportCellValue；cellText 空值返回「/」，按 monthEditable/historyEditable 取 editable 后调用 formatReportCellValue(n, editable) 格式化本月新增/历史累计值。
- 一次 diffstat 显示 stats.vue 变动 10 行、tests/e2e/monthly-report-3098.spec.ts 变动 60 行；Git 提示该测试文件 LF 下次将被替换为 CRLF。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7529",
  "source_extraction_id": "0bd0bf43712741b9874d6496f5fe0691",
  "version": 3,
  "memory_type": "entities"
}
-->
# ZenTao Bug 7372
Zentao bug 7372 reports missing work-content titles in the property management monthly report fill form of the Suzhou housing C-end admin app.

## Basic Information
- Title: 【苏住房】管理端APP：物业管理信息月报填报的部分工作内容标题缺少
- product=50, project=141, execution=142, module=1442, story=1592; type=Page, severity=4, pri=1
- status=active; openedBy=lichandan and assignedTo=tiany on 2026-12-08 (zt_bug openedDate 2026-12-08 16:36:15, assignedDate 16:36:16)

## Missing Titles Reported
- Item 1 (基础信息) lacks "本辖区备案的物业管理区域数量", "本辖区备案的物业管理区域建筑面积", and "本辖区备案的业委会或物管会数量"
- Item 2 lacks "2026年批复的加装电梯国债资金使用情况"
- Item 3 lacks "2025年复批的电梯" and "2026年复批的电梯"
- Items 4 through 15 reportedly have similar title problems but were not listed individually

## Investigation Findings
- zt_file attachments 26283, 26284, 26288 (png, added by lichandan) were downloaded to D:\禅道附件\bug\7372\
- Screenshots show group-level titles in the detail view but absent in the fill form, which shows only 住宅/非住宅 sections with 本月新增/历史累计/备注 labels
- Relevant code: src/pages/monthly-report/form.vue, detail.vue, index.vue, stats.vue, src/api/monthlyReport.ts, src/styles/monthly-report.scss

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7372",
  "source_extraction_id": "febc2bfffdf045998b66d2857da33112",
  "version": 1,
  "memory_type": "entities"
}
-->
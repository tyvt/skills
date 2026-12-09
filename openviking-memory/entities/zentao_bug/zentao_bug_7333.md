# ZenTao Bug 7333
Flood-control inspection detail pages in the C-end mobile app are missing sections that appear on the admin management platform.

## Basic Information
- Chinese title: 【苏住房】管理APP：防台防汛-检查记录-汛中巡检和汛后检查的工单详情内容缺失.
- Product 79, project 141, execution 142, module 1540; type codeerror, severity 4, pri 1.
- Opened by lichandan on 2026-12-07 18:44:16, assigned to tiany, status active when analyzed.
- Four attachments (zt_file IDs 26122-26125) downloaded to D:\禅道附件\bug\7333.

## Missing Sections
- Mid-flood inspection (汛中巡检): admin detail shows 抢险处置情况 (emergency rescue/disposal status) and 险情处置结果 (risk disposal results), missing from C-end `#/pages/detail/index?kind=mid`.
- Post-flood inspection (汛后检查): admin detail shows 整改与复盘 (rectification and review with 整改措施/整改期限/整改责任人/整改状态), missing from C-end `#/pages/detail/index?kind=post`.

## Analysis Notes
- zt_action had no comments, so the four screenshots were used as evidence.
- C-end detail page is a mobile web view at g.shiqu.suzhou.test.zhishusz.com/#/pages/detail/index.

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7333",
  "source_extraction_id": "4412d5f5bcec482f953ea55771b7a566",
  "version": 1,
  "memory_type": "entities"
}
-->
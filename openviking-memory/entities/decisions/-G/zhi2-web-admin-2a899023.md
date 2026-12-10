---
decision_id: -G/zhi2-web-admin-2a899023
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: 2a899023b903899ce69ad5dfff463b7aaa59f9e8
created: 2026-10-26
dedup_key: e5e30c84296f05f8
---

# feat(table): 固定列宽度与底色能力，物业管理状态列右固定 (#1375)



zs-table-column：固定列改为输出确定 width。el-table 固定层宽度取 realWidth||width，
只给 min-width 时要等 fit 分配完才成立，数据量/窗口变化时固定层会与表体错位；
tag/dict 状态列额外补 el-tag 内边距，最小宽度 88px。

element-ui.scss：右侧固定层单元格补不透明底色（全局 .el-table tr 为 transparent，
横向滚动时表体内容会从固定层透出），并补齐 selected-row / current-row 变体。

物业管理：区域信息、变更记录、前期物业合同/物业合同及其变更记录、招标备案、抽取专家、
中标结果备案、评标专家管理（补业务状态列）、用房验收、用房预留备案、承接查验。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
# 禅道 7189：业委会选举申请详情隐藏配置分组按钮
禅道缺陷 7189 要求业委会选举申请详情在「已提交审核」(bizState≠0) 时隐藏「配置分组」按钮，2026-12-03 完成前端验证确认、禅道回写附图与临时产物清理。

## 问题与修复
- 需求：业委会选举申请详情在「已提交审核」(bizState≠0) 时应隐藏「配置分组」按钮。
- 修复逻辑：CandidateConfigTable.vue 中 canEditGroup 仅在 bs===0 时显示按钮。
- 修复来源：canEditGroup 早在提交 80b4cd88d（fix #7187）引入，已在 HEAD 并推送至 origin/develop/v2.6.2-xishan。
- 本轮无新增提交：CandidateConfigTable.vue 工作区 CLEAN，子模块 ahead=0 behind=0，无内容可提交。

## 验证证据
- 验证图 1256x581、非空，为已提交备案单 bizState=2、ID 1996455055212912640 的详情页。
- 页面右上角仅「返回/附件/流程查看/制定种子」，无「配置分组」按钮；「分组设置」区仍可见（默认分组 0选2），符合预期。
- 用户已确认前端验证通过。

## 禅道回写与清理
- 验证图上传禅道得 fileID=25489（png）。
- 回写：status=resolved、resolution=fixed、comment 附图 files=25489，事务内复核通过并 commit；assignedTo 保持原 reporter。
- 禅道 7189 原为 active、无 comment，回写后已闭环。
- 清理：bug7189-* 临时产物已清空，无残留 agent-browser job。

## 无关改动（未触碰）
- public/version.json、report.html 为构建产物，规则禁提交。
- src/mixins/form.js 为防连点提交改动，与 7189 无关的并行 WIP，按规则未动。

<!-- MEMORY_FIELDS
{
  "category": "bug",
  "name": "bug7189_group_button",
  "source_extraction_id": "1b5a0e3608504f21937bcaf97bf7cdcd",
  "version": 1,
  "memory_type": "entities"
}
-->
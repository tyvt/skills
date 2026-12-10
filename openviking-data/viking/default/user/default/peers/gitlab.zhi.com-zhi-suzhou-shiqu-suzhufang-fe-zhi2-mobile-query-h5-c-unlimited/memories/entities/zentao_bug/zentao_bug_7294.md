
# 禅道 Bug 7294
苏住房防汛 C 端移动查询 H5 中管理 APP 巡查项角色不匹配 bug；用户建议对汛中/汛后巡查模板 URL 去掉 `subject=property` 查询参数。

## 工单与现象
- 链接： http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7294；由 lichandan 于 2026-12-04 18:46:50 提出；类型 codeerror；状态 active。
- 标题：管理 APP 中，当社区角色打开汛中巡查或汛后检查页面时，巡查项显示了预警事项中配置的物业角色项；巡查项应按预警管理中的角色显示。
- 街道、社区、区/县和市级住建局角色均出现此现象。
- `zt_action` 无评论；在 2026-12-04 18:46:50 有提出和指派操作，随后在 2026-12-04 18:49:29 和 2026-12-04 18:50:08 编辑。

## 建议修复
- 用户表示，对汛中/汛后， `v2.0/safety/flood/inspection/template?eventId=2128790155313672193&inspectionStage=3&subject=property` 应直接去掉 `subject=property` 查询参数。
- 建议修复后的目标 URL 保留 `eventId` 和 `inspectionStage`，同时省略 `subject=property`。
- 所观察会话中尚未提交修复；排查仍在进行 URL 构造与 subject 处理。

## 排查上下文
- 相关代码区域为 `src/pages/inspection/index.vue`，此处处理 subject 锁定/默认逻辑、包含 `eventId`, 的 URL 片段以及提交草稿值。
- 工作从仓库 `D:/repository/苏住房防汛C端` 的分支 `dev` 开始，2026-12-07 会话快照时 worktree 干净，HEAD 为 `3337165af6bd`。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "zentao_bug",
  "name": "zentao_bug_7294",
  "source_extraction_id": "88f5fe14d48d4261aedbdc26cbddfb4f",
  "version": 1,
  "memory_type": "entities"
}
-->
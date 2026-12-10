---
decision_id: -G/zhi2-web-admin-4eeecca3
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 4eeecca3c2e0f69273a62605934192ae58e19398
created: 2026-10-31
dedup_key: 2a2a5d68240b5a39
---

# feat(evaluation): 补齐整改通知书操作入口与区域报告发布入口



- 整改通知书列表/详情：新增「确认整改」「关闭」按钮与工具栏「督办提醒」，接上此前无调用点的 rectificationApi.confirm/close/supervise
- 整改通知书：confirm/close 请求由 body 改为 params，与后端 @RequestParam 对齐，避免 1105
- 区域评价报告列表/详情：新增「发布」入口，接上无调用点的 areaReportApi.publish(reportId, '2')，reportState=2 后隐藏
- 按钮权限并入 visible 判断，规避 zs-operate-column visible 短路 permissionType 的问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
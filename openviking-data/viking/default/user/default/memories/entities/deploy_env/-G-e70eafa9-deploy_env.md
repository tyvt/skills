---
decision_id: -G-e70eafa9-deploy_env
source_repo: 苏住房G
commit_sha: e70eafa9b389d97416b68967bd88587f5691f6b9
created: 2026-10-31
dedup_key: deploy_env:e50e7ba4922c0189
memory_type: deploy_env
---

# test(e2e): 补充整改通知书与区域报告发布 UI 用例，修正鉴权与督办权限结论



- 新增用例 09（整改通知书 确认整改/关闭/督办提醒 UI 入口）、10（区域评价报告「发布」UI 入口），10 用例全量 10 PASS / 0 FAIL
- ui.skipGuides() 预置 driver.js 引导标记并清理遮罩，解决引导层 pointer-events 拦截点击
- 文档改判：撤销 D9/CR-09「接口层无鉴权」误判（stdEvaluation 包 97 处 @RequiresPermissions、0 处 @PreAuthorize）；新增 D17/CR-13 承接权限点与角色分配缺口
- 记录 RP-09 已补齐、用例 09/10 实测过程与残留数据；补督办权限 SQL 脚本（未执行）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
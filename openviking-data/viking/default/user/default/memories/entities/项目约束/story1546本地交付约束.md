# story1546 本地交付约束
苏州市区租赁一件事H5/story1546-cend 本地修复的授权、提交边界与验收口径，2026-12-11 确认。

## 提交边界
- 2026-12-11 用户选择「授权我排查并修复后端登录链路（推荐）」，批准扩展后端排查。
- 提交方式锁定为仅本地 commit，不推送、无禅道回写。
- 助手拒绝在未确认前 commit 或伪造成功截图；修复需改共享 dev 库/后端代码，属高风险越权，超出 hop20「仅前端验证门 + 本地 commit」范围。

## 完成口径与计划文件
- 完成口径包括真实用户登录、mine 按 `applicant_user_id` 隔离、mock 删除、前端登录页与跳转补齐、`build:h5` 通过和 agent-browser 截图用户确认。
- 计划文件 `D:/plan/苏州市区租赁一件事H5/session-3acf7018-dcb4-4b75-b0db-16192b2f3e06.md` 已 approved，`status: approved`、`human_confirmed: true`、`approved_sha256=cbc797514fe8e305d759a1cd8ca8b4b8492250d71b8e9597f35afd833dd017b7`；勿重审、勿改 frontmatter。

<!-- MEMORY_FIELDS
{
  "category": "项目约束",
  "name": "story1546本地交付约束",
  "source_extraction_id": "54a28df107a74a93863145a41f497b31",
  "version": 1,
  "memory_type": "entities"
}
-->
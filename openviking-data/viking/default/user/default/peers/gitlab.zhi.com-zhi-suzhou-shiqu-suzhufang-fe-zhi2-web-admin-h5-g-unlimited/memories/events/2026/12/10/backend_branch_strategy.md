# Summary
The user specified committing backend changes on develop/v2.6.2-suzhufang-dev and then cherry-picking them to develop/v2.6.2-suzhufang; frontend changes stay on develop/v2.6.2-suzhufang.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: ...29: - P0 前端验证门：无截图证据 + 用户未确认前，禁止提交/推送。
  30: - 后端分支策略（用户明确）：在 develop/v2.6.2-suzhufang-dev 提交，再 cherry-pick 到 develop/v2.6.2-suzhufang；前端在 develop/v2.6.2-suzhufang。
  31: - 后端仓库开工 dirty=11、common-framework 子模块 DETACHED@db6bfc34 且 dirty=2（改动文件 SysMsgListVo....

<!-- MEMORY_FIELDS
{
  "event_name": "backend_branch_strategy",
  "goal": "Set commit flow",
  "summary": "The user specified committing backend changes on develop/v2.6.2-suzhufang-dev and then cherry-picking them to develop/v2.6.2-suzhufang; frontend changes stay on develop/v2.6.2-suzhufang.",
  "ranges": "5-6",
  "source_extraction_id": "45df54fe1aac4f7b84112f40d9e1638c",
  "version": 1,
  "memory_type": "events"
}
-->
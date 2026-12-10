# Summary
The user required that frontend changes must not be committed or pushed without screenshot evidence and explicit user confirmation of the menu-permission search behavior.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: ...29: - P0 前端验证门：无截图证据 + 用户未确认前，禁止提交/推送。
  30: - 后端分支策略（用户明确）：在 develop/v2.6.2-suzhufang-dev 提交，再 cherry-pick 到 develop/v2.6.2-suzhufang；...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: ...62: 3. 打开菜单管理页 → 确认「权限字符」搜索框 → 输入字符搜索 → 全页截图落 `%TEMP%` 带时间戳 → read_image 自检 → present + 行内嵌图发会话 → ask_user_question 确认 → 确认后按第 5 节分支策略提交两仓（submodule-commit skill）。若再次触顶，继续按 session-handoff 排 hop=2。

<!-- MEMORY_FIELDS
{
  "event_name": "frontend_verification_gate",
  "goal": "Gate frontend commits",
  "summary": "The user required that frontend changes must not be committed or pushed without screenshot evidence and explicit user confirmation of the menu-permission search behavior.",
  "ranges": "5,31",
  "source_extraction_id": "45df54fe1aac4f7b84112f40d9e1638c",
  "version": 1,
  "memory_type": "events"
}
-->
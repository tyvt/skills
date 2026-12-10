
- UI 改动要求用 `agent-browser` 做真机浏览器验证，在 present 步骤嵌入整页验证截图，并在提交或推送前用 `ask_user_question` 显式确认。
- 没有该确认就不要提交 UI 改动。
- 当没有任务追踪链接时，显式确认即授权提交并推送，无需二次询问。
- 直接验证 hover 效果；源码中存在或原生 `title` 属性都不足以作为证据。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "user": "user",
  "topic": "ui_change_workflow",
  "source_extraction_id": "620985e91c96493da70874475b933199",
  "version": 1,
  "memory_type": "preferences"
}
-->
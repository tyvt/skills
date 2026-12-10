
- 对浏览器可复现的 bug 类工单，在写修复计划前用 agent-browser 复现并收集证据；失败不阻塞计划。
- 任何需要地址、账号或密码的 bug 复现，先用 `query_env.py <project> <env>` 或看板 `/api/state`, 并取用 `frontend_url`, `backend_gateway`, `login_user`, `login_selector`, and `secret_ref_path`。
- 若看板查询以退出码 1 或 `{"error":...}` 结果失败，用 `ask_user_question` 询问用户；拿到值后用 `agent-browser` 验证地址可达且账号可登录。
- 绝不使用占位值充当真实密码，也不要猜测端口/网关。
- 先加载 agent-browser 技能的 get core，再按禅道步骤用 a11y 快照和 @eN 引用定位页面、组件和接口。
- 将截图或录屏保存到 $env:TEMP\zentao-<id>\（项目之外），之后按 AGENTS.md 过程产物清理规则删除；对前端验证证据（bug、UI 修复、部署检查），截取 agent-browser 整页截图而非仅视口截图。
- 把复现结论记录在计划的 "current status and evidence" 节，包含现象、页面、组件、接口和证据路径；受阻时注明站点不可达、登录失败、浏览器不可用或非浏览器可复现。
- 只读复现不替代修复后写回硬门或 AGENTS 前端验证门。


<!-- MEMORY_FIELDS
{
  "user": "Owner",
  "topic": "bug_reproduction",
  "source_extraction_id": "4d8aa8ee0e8343f7b01c92abb7a2732b",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 2,
  "memory_type": "preferences"
}
-->
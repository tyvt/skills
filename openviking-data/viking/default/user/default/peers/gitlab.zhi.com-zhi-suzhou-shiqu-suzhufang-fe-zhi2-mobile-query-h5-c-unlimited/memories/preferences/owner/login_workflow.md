
- 登录前从部署注册表取 `frontend_url`（登录入口）、`backend_gateway` 和 `login_user`。
- 把 `secret_ref_path`（`deploy_env/<project>/<env>/password`）交给 OpenViking/ov_privacy 解析密码；若未记录密钥，就停下并要求用户添加，绝不要尝试占位密码。
- 用 `agent-browser` 打开 `frontend_url`，按 JSON `login_selector`（用户名、密码、提交按钮）填入 `login_user` 和解析出的密码，提交并校验登录跳转到后端页面。
- 切换环境意味着用新的 `frontend_url` 端口重新打开浏览器；不要改代码或重启 nginx。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "Owner",
  "topic": "login_workflow",
  "source_extraction_id": "4d8aa8ee0e8343f7b01c92abb7a2732b",
  "version": 1,
  "memory_type": "preferences"
}
-->
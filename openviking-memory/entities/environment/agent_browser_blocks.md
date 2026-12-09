# Agent Browser Environment Blocks
Site-specific access and login blockers encountered during agent-browser verification of maintenance-fund systems.

## Gateway And Network Blocks
- 2026-12-03 Gusu maintenance-fund gateway in agent-browser returned `net::ERR_BLOCKED_BY_CLIENT` from local extension/policy; changing ports and whitelists did not help. curl could reach it, but the login API required a captcha and returned `{"code":500,"msg":"验证码不能为空"}`, so no token was obtainable.
- DBX connection `苏住房测试` could not find site id=64 in `T_MF_OPENACC`, so real tree-node fields could not be verified.

## Login Pages
- 2026-12-07: ST maintenance-fund site (ST维修资金-苏住房智慧物业ST) login at `http://localhost:8167/#/login?redirect=%2Findex` has 用户登录/机构登录 tabs and username/password/captcha fields.
- 2026-12-07: The local page at `http://127.0.0.1:8162/#/` showed a login page with 用户登录/机构登录 tabs, username/password/captcha textboxes, a refresh captcha button, and a login button.

<!-- MEMORY_FIELDS
{
  "category": "environment",
  "name": "agent_browser_blocks",
  "source_extraction_id": "58446094f7184bb9820a2fabfd719d34",
  "version": 1,
  "memory_type": "entities"
}
-->
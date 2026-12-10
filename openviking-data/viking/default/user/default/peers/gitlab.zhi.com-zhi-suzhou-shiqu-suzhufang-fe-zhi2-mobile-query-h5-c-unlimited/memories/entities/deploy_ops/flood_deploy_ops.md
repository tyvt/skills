# Flood H5 Deploy And Debug Ops（记录）
Operational and debugging facts for the 苏住房防汛C端 test H5 established on 2026-12-08.

## Deploy Panel Lookup
- The correct deploy panel project key and display name are both `防汛C端`; on 2026-12-08 keys `fangxun`, `fangxun-c`, `fdc-flood`, `sufang-flood`, `flood-c`, and `苏住房防汛C端` all returned "未找到 project=... env='test' 的环境记录" (no env='test' record found).
- Find the key by reverse-looking-up the project name in the panel instead of guessing English keys.
- The panel registry showed local env at port 8150 (`http://localhost:8150/`, host `unlimited.c.h5-zhishu.shimin.mobile.v2.suzhufang.shiqu.suzhou.dev.zhi.com`) and test env at port 8152 (`http://localhost:8152`, host `unlimited.c.h5-zhishu.shimin.mobile.v2.suzhufang.shiqu.suzhou.test.zhi.com/`), with dist root `D:/repository/苏住房防汛C端/dist`, port_base 8150, status enabled.
- The test record has no usable login account: `login_user` empty, `password` null, `password_resolved` false, `secret_ref` unresolved ("secret_ref 格式非法，未解析").

## Browser And Session Ops
- Drive agent-browser through its CLI: obtain a stable session with `agent-browser session id --scope worktree --prefix task` and pass `--session <name>` on every command; never use the shared default unnamed session, which is shared across agents and conversations.
- `agent-browser open <url>` can hang past 120000 ms and move to a background job (a known old issue), yet the page may still have loaded; inspect it directly with `agent-browser snapshot`.
- Browser session id `bug7333-4382d7d38d88` matches a handoff document marked "已挂起、勿复用" (suspended, do not reuse); use a fresh prefix. On 2026-12-08 active sessions included `bug7335-6dc9db39ac91`, `default`, and `verify7334d`.

## Loading Issue
- On 2026-12-08 the test site at `http://localhost:8152` was being debugged for a "正在加载系统资源" (loading system resources) stuck state; the next step was to identify which API/auth the loading screen waits on.
- `src/utils/request.ts` `handleUnauthorized` clears the token and reLaunches to `/pages/login/index` on HTTP or business code 401 (except on `/v2.0/security/auth/userLogin` and `/v2.0/security/auth/companyLogin`), and requests inject `zhi-project-id` plus `Bearer` `Authorization` headers.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "deploy_ops",
  "name": "flood_deploy_ops",
  "source_extraction_id": "995c2c6f7485478f8fc1b0ff4c619a03",
  "version": 1,
  "memory_type": "entities"
}
-->
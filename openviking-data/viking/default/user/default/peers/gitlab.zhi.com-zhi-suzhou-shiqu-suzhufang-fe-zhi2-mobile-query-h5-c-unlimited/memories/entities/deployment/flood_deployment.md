# Flood C-End 部署 Environment
This card records worktrees, local sites, deployment keys, commands, and verification helpers for the Suzhou flood-control H5 project.

## Worktrees and Paths
- The main path `D:\repository\苏住房防汛C端` was under a no-direct-modification rule; the unique writable worktree was `D:\repository\苏住房防汛C端-wt-login-align` on branch `fix/login-design-align`.
- Historical worktrees included `D:\repository\苏住房防汛C端-wt-shuzhi`; a 2026-11-16 record noted direct changes in the dev main worktree when only `.task-state/` was untracked.
- Task logs included `.task-state/typecheck-after-fix.log` and `.task-state/deps-install.log`.

## Local Sites
- Local deployments used `http://127.0.0.1:8095/` for a worktree dist and, on 2026-11-27, `http://localhost:8150/` for a rebuilt dist.
- nginx `D:/nginx/conf/env-sites/防汛C端-local.conf` listened on 8150 and `防汛C端-test.conf` served `D:/repository/苏住房防汛C端/dist`.
- nginx served dist directly, so rebuilds needed a reload; generated local nginx config should not be edited by hand.

## Deploy Panel
- Earlier deploy-panel records listed dev=8161 and test=8162.
- On 2026-12-10, `苏住房` and `suzhufang` were not found; `防汛C端` was the correct key, with local `http://localhost:8150/` without login and test `http://localhost:8152/`.
- 2026-12-11 部署看板 `防汛C端` local 条目：env=local，port=port_base=8150，dist_root `D:/repository/苏住房防汛C端/dist`，frontend_url `http://localhost:8150/`，backend_gateway `http://unlimited.c.h5-zhishu.shimin.mobile.v2.suzhufang.shiqu.suzhou.dev.zhi.com`；status=enabled，login_user 为空，password_resolved=false，resolve_note「secret_ref 格式非法，未解析」。

## Commands and Verification Helpers
- Recorded commands were `bun run build`, `npm run build:h5`, and E2E `npm run test:e2e:shuzhi`.
- The reference site `http://localhost:8443/` was Figma Make React; the shuzhi path was login → 物业手持端 → bottom 数智.
- The Chromium path was `C:\Users\Administrator\AppData\Local\ms-playwright\chromium-1243\chrome-win64\chrome.exe`.
- Watchdog `D:/repository/skills/dsh/scripts/task-watchdog.ps1` took Name, Command, LogPath, StatePath and had to start from the project root.

<!-- MEMORY_FIELDS
{
  "category": "deployment",
  "name": "flood_deployment",
  "source_extraction_id": "c2e4a898f22349d9adfd3ac21bcbbd45",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->
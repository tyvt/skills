# Su Housing Flood-Control C-End H5 Test Server（记录）


# Su Housing Flood-Control C-End H5 Test Server
The Su Housing Flood-Control C-end mobile query H5 test site is used by the user (Lead) to inspect deployed behavior online.

## Addresses And Build Source
- Access URL: `http://unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.test.zhi.com/`; it is built by the GitLab repository rather than local `dist`, so local fixes require a remote branch push and rebuild.
- Stale test-server behavior means the remote branch lacks the corresponding commit, for example `97c9460`.
- On 2026-11-14 commit `e925eec6ebd0b59fdf9cf47e0d763d35e8be3d7d` was pushed to origin/dev with matching local remote hash, but it was not deployed to the site until rebuild/deployment.
- Local deployment used nginx 8095 (`http://127.0.0.1:8095/`) reading local `dist` with hash routing; on 2026-11-24 the effective online config was `D:\nginx\conf\sites-enabled\防汛C端.conf`, while `防汛C端-local.conf` was inactive, the site served build output, `dist` timestamp 14:59:35 was later than source 14:59:16, and build exit 0.
- On 2026-11-25 the local site was served by `防汛C端-test.conf`, with the effective copy at `D:\nginx\conf\env-sites\防汛C端-test.conf`; it served `dist`, with new code in `pages-home-index.DhnvhcDL.js`.

## Login And Validation
- On 2026-11-24 login required username, password, and graphics captcha; project `.env` auto-login notes named account `{{ov_privacy:default:viking://~/privacy/credential/deploy_env-huishan-g-dev#/values/username}}`, and no other saved credentials were found in deploy-env or memory.
- On 2026-11-24 login with that account succeeded, captcha was recognized as `3`, and the home page showed street-level checks, district-level checks, and city-level checks.
- On 2026-11-25 the Su Housing G administrator account (`deploy_env-huishan-g-dev`) logged into this C-end test environment successfully and obtained a G-end administrator token.
- After injecting `flood-token-v1`/`flood-login-user-v1`, authenticated APIs `getInfo/treeInPermission/getKeyData/getBenefitData` all returned 500, login-free `region/list` returned 200, real values could not display, and the frontend showed "—".

## Nginx Switching And Recovery
- Screenshot verification requires temporary local nginx changes: back up the config, verify, then restore; on 2026-11-14 this was done via nginx UI with the temporary config ready and the old site untouched; the nginx UI panel at 127.0.0.1:9000 manages the same `D:\nginx` configuration set.
- On 2026-11-14 the first screenshot script stopped before writing a file because page initialization did not expose uni storage API and the temporary token was not written; during that period local nginx pointed only to the isolated build.
- On 2026-11-14 cleanup restored temporary nginx to the original `dist` root, home and `/api/v2.0/code` both returned HTTP 200, the port 18927 Chromium process exited, and only the session source was committed through the branch flow.
- On 2026-11-24 switching pointed `/api/v2.0/evaluation/` to local backend `localhost:9608` while other `/api/` routes stayed on the remote gateway to preserve login; the original config had to be restored and nginx reloaded after verification.

## Current Deployment Notes
- On 2026-12-07 inspection showed `防汛C端-test.conf` listening on 8162 with root `D:/repository/苏住房防汛C端/dist`.
- On 2026-12-07 backup `防汛C端.conf.bak-evalmock` showed listen 8161 with the same root; comments described the old 8103/default_server conflict with `昆山物管.conf` and a move away from port 8103 toward port 8095.

<!-- MEMORY_FIELDS
{
  "category": "deployment_environment",
  "name": "test_server_unlimited",
  "source_extraction_id": "64924b1d6520442eb69562805882b2b7",
  "version": 11,
  "memory_type": "entities"
}
-->
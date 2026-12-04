# 惠山二期G zhi2-web-admin
Wuxi Huishan Phase 2G (Product 2.0) is a property-service platform admin frontend whose defects are tracked and written back in Zentao.

## Repository and Environment
- GitLab project is `gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited`, local path is `D:\repository\惠山二期G\zhi2-web-admin`, branch is `develop/v2.6.2-huishan`; validation on 2026-11-29T18:43:07+08:00 confirmed the repository and branch reference were consistent.
- Local nginx site `惠山二期G.conf` originally listened on `http://localhost:8119`, changed on 2026-11-24 to 8120 with reload returning HTTP 200, backend pointing to the company dev gateway and serving `dist`; login has a graphic arithmetic captcha (2026-11-24 `4*5=20`, 2026-11-25 `9/9=1`); homepage shows "Huishan District" and "Todo Items".
- Port ownership: 8120 serves Huishan Phase 2G from `D:/repository/惠山二期G/dist`; 8167 belongs to Suzhufang G (suzhufang-g / test), not Huishan Phase 2G.
- Production site `http://www.hsqhoafunds.cn:5777/` returned HTTP 200; HTTPS on 5777 failed with an SSL protocol error, so only HTTP was usable; login uses admin plus a graphic captcha, and OCR reading "0" was unreliable, so the image should be viewed directly.
- Deploy panel port is 18098; before 2026-11-24 the environment was unregistered and generic registry admin credentials were used; prod (5777, port_base 5773) and local (8119) were registered, then migrated to the unique dev slot 8120; the username privacy reference is `{{ov_privacy:default:viking://~/privacy/credential/deploy_env-huishan-g-dev#/values/username}}`; credential privacy reference `deploy_env-huishan-g-dev` was injected and reveal succeeded, but the panel still showed `listen_ports:[8119]` and health=down due to stale port cache; `gen_nginx_sites.ps1` would overwrite all projects and was not used; sync script null-index bug is recorded in "Deploy Panel"; plans/handoffs are in `D:\plan\惠山二期G`, including `.plan/` such as `task2393.md`.

## Routes and Code
- Menu routes are dynamically generated: only 18 static routes and no parking; dynamic routes are in Vuex `state.permission.originalRoutes`; clicking "More Functions" showed no dialog, and collapsing the sidebar did not reveal business menus.
- Parking-space list component is `benefit/parkingSpace/index`, real path `/ShFund/xqgll/business/parking/parkingSpace`; `router.push` was bounced to `#/index` by the route guard, while opening the real hash path worked; the earlier `#/benefit/parkingSpace` path was wrong.
- Fund allot list path is `/benefit/pubAllotNotice`, detail path is `/{id}?formMode=view`; direct detail entry was bounced to `#/index`; dev `getRouters` returned 500, so dist static routes were used; dev had state=0008/9999 revocable documents such as `2077233286180032514`; the list API needed a token and the dev-slot account worked.
- Root-level repository grep was blocked, so grep had to be scoped to the submodule directory; ESLint ran from the `zhi2-web-admin` cwd using the parent repo's local ESLint because the parent cwd produced 16 alias false positives; commit lint-staged still reported existing `@/` alias-resolution errors; when Huishan and Suzhufang baselines differed slightly, `git merge-file` was used, and whole-file conflicts were often CRLF/LF differences resolved by normalizing line endings.

## Build and Work Items
- Confirm build baseline before every change; `npm run build` exceeded the orchestrator 180-second limit and needed background execution with logged polling; the 2026-11-24 baseline exited 0 and post-change verify-build exited 0.
- After defect fixes, write back to Zentao; handled items include bug 6939 (hide the "Approval" button in the parking toolbar), task 2768 (maintenance vote URL), and bug 6972 (required bank-branch validation, fixed/verified/committed on 2026-11-25).
- Detailed work for bug 6950 is in entity `bug_6950_cancel_request_method`; bug 6677 is in `bug_6677_position`; task 2908 is in `zentao_2908_account_unfreeze`.


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "惠山二期G zhi2-web-admin",
  "source_extraction_id": "dc5d88a2ebaf46af9a178aaadf6bdbae",
  "version": 14,
  "memory_type": "entities"
}
-->